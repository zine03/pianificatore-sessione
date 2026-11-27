package modello;

import java.time.LocalDate;

public class GiornoSaltato {
    private int id;
    private int idUtente;
    private LocalDate data;
    private String tipo;
    private String note;

    public GiornoSaltato(int id, int idUtente, LocalDate data, String tipo, String note) {
        this.id = id;
        this.idUtente = idUtente;
        this.data = data;
        this.tipo = tipo;
        this.note = note;
    }

    public GiornoSaltato(int idUtente, LocalDate data, String tipo, String note) {
        this(0, idUtente, data, tipo, note);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdUtente() { return idUtente; }
    public void setIdUtente(int idUtente) { this.idUtente = idUtente; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}