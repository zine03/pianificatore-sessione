package database;

import modello.Utente;
import java.sql.*;

public class UtenteDAO {

    public boolean registra(Utente u) throws SQLException {
        String sql = "INSERT INTO studente (matricola, nome, cognome, password, passo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getMatricola());
            ps.setString(2, u.getNome());
            ps.setString(3, u.getCognome());
            ps.setString(4, u.getPassword());
            ps.setDouble(5, u.getPasso());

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
        String sql = "SELECT * FROM studente WHERE matricola = ? AND password = ?";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, matricola);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Utente(
                        rs.getInt("id"),
                        rs.getString("matricola"),
                        rs.getString("nome"),
                        rs.getString("cognome"),
                        rs.getString("password"),
                        rs.getDouble("passo")
                    );
                }
            }
        }
        return null;
    }

    public void aggiornaPasso(int idUtente, double nuovoPasso) throws SQLException {
        String sql = "UPDATE studente SET passo = ? WHERE id = ?";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, nuovoPasso);
            ps.setInt(2, idUtente);
            ps.executeUpdate();
        }
    }
}