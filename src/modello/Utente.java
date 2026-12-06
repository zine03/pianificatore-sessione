package modello;

import java.time.LocalTime;

public class Utente {
    private int id;
    private String matricola;
    private String nome;
    private String cognome;
    private String password;
    private double passo;
    private LocalTime sveglia;
    private LocalTime sonno;

    public Utente(int id, String matricola, String nome, String cognome, String password,
                  double passo, LocalTime sveglia, LocalTime sonno) {
        this.id = id;
        this.matricola = matricola;
        this.nome = nome;
        this.cognome = cognome;
        this.password = password;
        this.passo = passo;
        this.sveglia = sveglia != null ? sveglia : LocalTime.of(8, 30);
        this.sonno = sonno != null ? sonno : LocalTime.of(22, 30);
    }

    public Utente(String matricola, String nome, String cognome, String password) {
        this(0, matricola, nome, cognome, password, 1.0, LocalTime.of(8, 30), LocalTime.of(22, 30));
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMatricola() { return matricola; }
    public void setMatricola(String matricola) { this.matricola = matricola; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public double getPasso() { return passo; }
    public void setPasso(double passo) { this.passo = passo; }

    public LocalTime getSveglia() { return sveglia; }
    public void setSveglia(LocalTime sveglia) { this.sveglia = sveglia; }

    public LocalTime getSonno() { return sonno; }
    public void setSonno(LocalTime sonno) { this.sonno = sonno; }
}