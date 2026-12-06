package modello;

import java.time.LocalTime;

public class Impegno {
    private int id;
    private int studenteId;
    private int giorno;
    private LocalTime inizio;
    private LocalTime fine;
    private String titolo;

    public Impegno(int id, int studenteId, int giorno, LocalTime inizio, LocalTime fine, String titolo) {
        this.id = id;
        this.studenteId = studenteId;
        this.giorno = giorno;
        this.inizio = inizio;
        this.fine = fine;
        this.titolo = titolo;
    }

    public Impegno(int studenteId, int giorno, LocalTime inizio, LocalTime fine, String titolo) {
        this(0, studenteId, giorno, inizio, fine, titolo);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudenteId() { return studenteId; }
    public void setStudenteId(int studenteId) { this.studenteId = studenteId; }

    public int getGiorno() { return giorno; }
    public void setGiorno(int giorno) { this.giorno = giorno; }

    public LocalTime getInizio() { return inizio; }
    public void setInizio(LocalTime inizio) { this.inizio = inizio; }

    public LocalTime getFine() { return fine; }
    public void setFine(LocalTime fine) { this.fine = fine; }

    public String getTitolo() { return titolo; }
    public void setTitolo(String titolo) { this.titolo = titolo; }

    public static String nomeGiorno(int g) {
        String[] giorni = {"", "Lunedi", "Martedi", "Mercoledi", "Giovedi", "Venerdi", "Sabato", "Domenica"};
        return (g >= 1 && g <= 7) ? giorni[g] : "";
    }
}