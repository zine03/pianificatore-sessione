package modello;

import java.time.LocalDate;

public class Esame {
    private int id;
    private int studenteId;
    private String nomeCorso;
    private int cfu;
    private int difficolta;
    private LocalDate dataAppello;
    private int giorniRipasso;
    private String stato;

    public Esame(int id, int studenteId, String nomeCorso, int cfu, int difficolta, LocalDate dataAppello, int giorniRipasso, String stato) {
        this.id = id;
        this.studenteId = studenteId;
        this.nomeCorso = nomeCorso;
        this.cfu = cfu;
        this.difficolta = difficolta;
        this.dataAppello = dataAppello;
        this.giorniRipasso = giorniRipasso;
        this.stato = stato;
    }

    public Esame(int studenteId, String nomeCorso, int cfu, int difficolta, LocalDate dataAppello, int giorniRipasso) {
        this(0, studenteId, nomeCorso, cfu, difficolta, dataAppello, giorniRipasso, "DA_DARE");
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudenteId() { return studenteId; }
    public void setStudenteId(int studenteId) { this.studenteId = studenteId; }

    public String getNomeCorso() { return nomeCorso; }
    public void setNomeCorso(String nomeCorso) { this.nomeCorso = nomeCorso; }

    public int getCfu() { return cfu; }
    public void setCfu(int cfu) { this.cfu = cfu; }

    public int getDifficolta() { return difficolta; }
    public void setDifficolta(int difficolta) { this.difficolta = difficolta; }

    public LocalDate getDataAppello() { return dataAppello; }
    public void setDataAppello(LocalDate dataAppello) { this.dataAppello = dataAppello; }

    public int getGiorniRipasso() { return giorniRipasso; }
    public void setGiorniRipasso(int giorniRipasso) { this.giorniRipasso = giorniRipasso; }

    public String getStato() { return stato; }
    public void setStato(String stato) { this.stato = stato; }

    @Override
    public String toString() {
        return nomeCorso + " (" + cfu + " CFU, diff. " + difficolta + "/5, appello: " + dataAppello + ", stato: " + stato + ")";
    }
}