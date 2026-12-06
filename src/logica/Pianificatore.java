package logica;

import modello.Esame;
import modello.GiornoSaltato;
import modello.Utente;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Pianificatore {

    private static final double ORE_PER_CFU = 18.0;

    public List<GiornoPiano> generaPiano(Utente utente, List<Esame> esami, List<GiornoSaltato> giorniSaltati) {
        List<GiornoPiano> piano = new ArrayList<>();
        LocalDate oggi = LocalDate.now();

        List<Esame> attivi = new ArrayList<>();
        LocalDate ultimoAppello = oggi;
        for (Esame e : esami) {
            if ("DA_DARE".equals(e.getStato()) && !e.getDataAppello().isBefore(oggi)) {
                attivi.add(e);
                if (e.getDataAppello().isAfter(ultimoAppello)) {
                    ultimoAppello = e.getDataAppello();
                }
            }
        }

        if (attivi.isEmpty()) {
            return piano;
        }

        Map<LocalDate, GiornoSaltato> mappaSaltati = new HashMap<>();
        for (GiornoSaltato g : giorniSaltati) {
            mappaSaltati.put(g.getData(), g);
        }

        Map<Integer, Double> oreRimanenti = new HashMap<>();
        for (Esame e : attivi) {
            double fattoreDifficolta = 0.8 + (e.getDifficolta() * 0.1);
            double passo = utente.getPasso() > 0 ? utente.getPasso() : 1.0;
            double totaleOre = (e.getCfu() * ORE_PER_CFU * fattoreDifficolta) / passo;
            oreRimanenti.put(e.getId(), totaleOre);
        }

        LocalDate dataCorrente = oggi;
        while (!dataCorrente.isAfter(ultimoAppello)) {
            if (mappaSaltati.containsKey(dataCorrente)) {
                GiornoSaltato gs = mappaSaltati.get(dataCorrente);
                String motivo = gs.getNote() != null && !gs.getNote().isEmpty() ? gs.getNote() : gs.getTipo();
                piano.add(new GiornoPiano(dataCorrente, "-", 0, "GIORNO NON DISPONIBILE (" + motivo + ")"));
                dataCorrente = dataCorrente.plusDays(1);
                continue;
            }

            boolean giornoUsato = false;

            for (Esame e : attivi) {
                if (dataCorrente.equals(e.getDataAppello())) {
                    piano.add(new GiornoPiano(dataCorrente, e.getNomeCorso(), 0, "GIORNO APPELLO"));
                    giornoUsato = true;
                }
            }

            for (Esame e : attivi) {
                if (!dataCorrente.isBefore(e.getDataAppello())) {
                    continue;
                }

                long giorniMancanti = ChronoUnit.DAYS.between(dataCorrente, e.getDataAppello());
                int giorniUtili = contaGiorniUtili(dataCorrente, e.getDataAppello(), mappaSaltati);
                if (giorniUtili <= 0) {
                    giorniUtili = 1;
                }

                double residue = oreRimanenti.get(e.getId());
                if (residue <= 0.1) {
                    continue;
                }

                double oreOggi = residue / giorniUtili;
                if (oreOggi > 6.0) {
                    oreOggi = 6.0;
                }

                String fase = giorniMancanti <= e.getGiorniRipasso() ? "Ripasso generale" : "Studio programma";
                piano.add(new GiornoPiano(dataCorrente, e.getNomeCorso(), oreOggi, fase));
                oreRimanenti.put(e.getId(), residue - oreOggi);
                giornoUsato = true;
            }

            if (!giornoUsato) {
                piano.add(new GiornoPiano(dataCorrente, "-", 0, "Giorno libero"));
            }

            dataCorrente = dataCorrente.plusDays(1);
        }

        return piano;
    }

    private int contaGiorniUtili(LocalDate inizio, LocalDate fineEsclusa, Map<LocalDate, GiornoSaltato> saltati) {
        int count = 0;
        LocalDate d = inizio;
        while (d.isBefore(fineEsclusa)) {
            if (!saltati.containsKey(d)) {
                count++;
            }
            d = d.plusDays(1);
        }
        return count;
    }
}