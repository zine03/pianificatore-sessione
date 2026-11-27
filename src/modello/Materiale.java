package modello;

public class Materiale {
    private int id;
    private int idEsame;
    private int idAutore;
    private String titolo;
    private String path;
    private boolean condiviso;

    public Materiale(int id, int idEsame, int idAutore, String titolo, String path, boolean condiviso) {
        this.id = id;
        this.idEsame = idEsame;
        this.idAutore = idAutore;
        this.titolo = titolo;
        this.path = path;
        this.condiviso = condiviso;
    }

    public Materiale(int idEsame, int idAutore, String titolo, String path, boolean condiviso) {
        this(0, idEsame, idAutore, titolo, path, condiviso);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdEsame() { return idEsame; }
    public void setIdEsame(int idEsame) { this.idEsame = idEsame; }

    public int getIdAutore() { return idAutore; }
    public void setIdAutore(int idAutore) { this.idAutore = idAutore; }

    public String getTitolo() { return titolo; }
    public void setTitolo(String titolo) { this.titolo = titolo; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public boolean isCondiviso() { return condiviso; }
    public void setCondiviso(boolean condiviso) { this.condiviso = condiviso; }
}