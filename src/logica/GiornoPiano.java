package logica;

import java.time.LocalDate;

public class GiornoPiano {
    private LocalDate data;
    private String nomeCorso;
    private double oreStudio;
    private String attivita;

    public GiornoPiano(LocalDate data, String nomeCorso, double oreStudio, String attivita) {
        this.data = data;
        this.nomeCorso = nomeCorso;
        this.oreStudio = oreStudio;
        this.attivita = attivita;
    }

    public LocalDate getData() { return data; }
    public String getNomeCorso() { return nomeCorso; }
    public double getOreStudio() { return oreStudio; }
    public String getAttivita() { return attivita; }

    @Override
    public String toString() {
        if (oreStudio <= 0) {
            return data + " | " + attivita;
        }
        return String.format("%s | %-25s | %.1f ore | %s", data, nomeCorso, oreStudio, attivita);
    }
}