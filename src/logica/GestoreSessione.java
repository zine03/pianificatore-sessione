package logica;

import database.EsameDAO;
import database.GiornoSaltatoDAO;
import database.MaterialeDAO;
import database.UtenteDAO;
import modello.Esame;
import modello.GiornoSaltato;
import modello.Materiale;
import modello.Utente;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class GestoreSessione {

    private final UtenteDAO utenteDAO;
    private final EsameDAO esameDAO;
    private final GiornoSaltatoDAO giornoSaltatoDAO;
    private final MaterialeDAO materialeDAO;
    private final Pianificatore pianificatore;
    private Utente utenteCorrente;

    public GestoreSessione() {
        this.utenteDAO = new UtenteDAO();
        this.esameDAO = new EsameDAO();
        this.giornoSaltatoDAO = new GiornoSaltatoDAO();
        this.materialeDAO = new MaterialeDAO();
        this.pianificatore = new Pianificatore();
    }

    public boolean registraUtente(String matricola, String nome, String cognome, String password) throws SQLException {
        Utente nuovo = new Utente(matricola, nome, cognome, password);
        return utenteDAO.registra(nuovo);
    }

    public boolean login(String matricola, String password) throws SQLException {
        Utente u = utenteDAO.login(matricola, password);
        if (u != null) {
            this.utenteCorrente = u;
            return true;
        }
        return false;
    }

    public void logout() {
        this.utenteCorrente = null;
    }

    public Utente getUtenteCorrente() {
        return utenteCorrente;
    }

    public boolean aggiornaPasso(double nuovoPasso) throws SQLException {
        if (utenteCorrente == null || nuovoPasso <= 0) {
            return false;
        }
        if (utenteDAO.aggiornaPasso(utenteCorrente.getId(), nuovoPasso)) {
            utenteCorrente.setPasso(nuovoPasso);
            return true;
        }
        return false;
    }

    public boolean aggiungiEsame(String nomeCorso, int cfu, int difficolta, LocalDate dataAppello, int giorniRipasso) throws SQLException {
        Esame e = new Esame(utenteCorrente.getId(), nomeCorso, cfu, difficolta, dataAppello, giorniRipasso);
        return esameDAO.inserisci(e);
    }

    public List<Esame> getEsamiUtente() throws SQLException {
        return esameDAO.trovaPerStudente(utenteCorrente.getId());
    }

    public boolean segnaEsameSuperato(int esameId) throws SQLException {
        return esameDAO.aggiornaStato(esameId, "SUPERATO");
    }

    public boolean eliminaEsame(int esameId) throws SQLException {
        return esameDAO.elimina(esameId);
    }

    public boolean registraGiornoSaltato(LocalDate data, String tipo, String note) throws SQLException {
        GiornoSaltato g = new GiornoSaltato(utenteCorrente.getId(), data, tipo, note);
        return giornoSaltatoDAO.inserisci(g);
    }

    public List<GiornoSaltato> getGiorniSaltati() throws SQLException {
        return giornoSaltatoDAO.trovaPerStudente(utenteCorrente.getId());
    }

    public boolean caricaMateriale(int esameId, String titolo, String percorsoSorgente, boolean condiviso) throws IOException, SQLException {
        File sorgente = new File(percorsoSorgente);
        if (!sorgente.exists() || !sorgente.isFile()) {
            return false;
        }

        Path cartellaDestinazione = Paths.get("file_caricati");
        if (!Files.exists(cartellaDestinazione)) {
            Files.createDirectories(cartellaDestinazione);
        }

        String nomeFile = System.currentTimeMillis() + "_" + sorgente.getName();
        Path destinazione = cartellaDestinazione.resolve(nomeFile);
        Files.copy(sorgente.toPath(), destinazione, StandardCopyOption.REPLACE_EXISTING);

        Materiale m = new Materiale(esameId, utenteCorrente.getId(), titolo, destinazione.toString(), condiviso);
        return materialeDAO.inserisci(m);
    }

    public List<Materiale> getMaterialiEsame(int esameId) throws SQLException {
        return materialeDAO.trovaPerEsame(esameId);
    }

    public List<Materiale> getMaterialiCondivisi(String nomeCorso) throws SQLException {
        return materialeDAO.trovaCondivisiPerCorso(nomeCorso);
    }

    public void apriMateriale(Materiale m) throws IOException {
        File file = new File(m.getPath());
        if (!file.exists()) {
            throw new IOException("File non trovato: " + m.getPath());
        }
        if (Desktop.isDesktopSupported()) {
            Desktop.getDesktop().open(file);
        }
    }

    public List<GiornoPiano> calcolaPianoStudio() throws SQLException {
        List<Esame> esami = esameDAO.trovaDaDarePerStudente(utenteCorrente.getId());
        List<GiornoSaltato> saltati = giornoSaltatoDAO.trovaPerStudente(utenteCorrente.getId());
        return pianificatore.generaPiano(utenteCorrente, esami, saltati);
    }
}