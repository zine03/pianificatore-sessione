package database;

import modello.Utente;
import java.sql.*;
import java.time.LocalTime;

public class UtenteDAO {

    public boolean registra(Utente u) throws SQLException {
        String sql = "INSERT INTO utente (matricola, nome, cognome, password, passo, sveglia, sonno) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getMatricola());
            ps.setString(2, u.getNome());
            ps.setString(3, u.getCognome());
            ps.setString(4, u.getPassword());
            ps.setDouble(5, u.getPasso());
            ps.setTime(6, Time.valueOf(u.getSveglia()));
            ps.setTime(7, Time.valueOf(u.getSonno()));

            int righe = ps.executeUpdate();
            if (righe > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        u.setId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    public Utente login(String matricola, String password) throws SQLException {
        String sql = "SELECT * FROM utente WHERE matricola = ? AND password = ?";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, matricola);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Time s1 = rs.getTime("sveglia");
                    Time s2 = rs.getTime("sonno");
                    return new Utente(
                        rs.getInt("id"),
                        rs.getString("matricola"),
                        rs.getString("nome"),
                        rs.getString("cognome"),
                        rs.getString("password"),
                        rs.getDouble("passo"),
                        s1 != null ? s1.toLocalTime() : LocalTime.of(8, 30),
                        s2 != null ? s2.toLocalTime() : LocalTime.of(22, 30)
                    );
                }
            }
        }
        return null;
    }

    public boolean aggiornaPasso(int idUtente, double nuovoPasso) throws SQLException {
        String sql = "UPDATE utente SET passo = ? WHERE id = ?";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, nuovoPasso);
            ps.setInt(2, idUtente);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean aggiornaOrari(int idUtente, LocalTime sveglia, LocalTime sonno) throws SQLException {
        String sql = "UPDATE utente SET sveglia = ?, sonno = ? WHERE id = ?";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setTime(1, Time.valueOf(sveglia));
            ps.setTime(2, Time.valueOf(sonno));
            ps.setInt(3, idUtente);
            return ps.executeUpdate() > 0;
        }
    }
}