package modello;

import java.time.LocalDate;

public class StudioFatto {
    private int id;
    private int studenteId;
    private int esameId;
    private LocalDate data;
    private double ore;

    public StudioFatto(int id, int studenteId, int esameId, LocalDate data, double ore) {
        this.id = id;
        this.studenteId = studenteId;
        this.esameId = esameId;
        this.data = data;
        this.ore = ore;
    }

    public StudioFatto(int studenteId, int esameId, LocalDate data, double ore) {
        this(0, studenteId, esameId, data, ore);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudenteId() { return studenteId; }
    public void setStudenteId(int studenteId) { this.studenteId = studenteId; }

    public int getEsameId() { return esameId; }
    public void setEsameId(int esameId) { this.esameId = esameId; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public double getOre() { return ore; }
    public void setOre(double ore) { this.ore = ore; }
}