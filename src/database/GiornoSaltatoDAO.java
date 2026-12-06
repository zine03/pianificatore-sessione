package database;

import modello.GiornoSaltato;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GiornoSaltatoDAO {

    public boolean inserisci(GiornoSaltato g) throws SQLException {
        String sql = "INSERT INTO giorno_saltato (studente_id, data, tipo, note) VALUES (?, ?, ?, ?) " +
                     "ON CONFLICT (studente_id, data) DO UPDATE SET tipo = EXCLUDED.tipo, note = EXCLUDED.note";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, g.getIdUtente());
            ps.setDate(2, Date.valueOf(g.getData()));
            ps.setString(3, g.getTipo());
            ps.setString(4, g.getNote());

            int righe = ps.executeUpdate();
            if (righe > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        g.setId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    public List<GiornoSaltato> trovaPerStudente(int studenteId) throws SQLException {
        List<GiornoSaltato> lista = new ArrayList<>();
        String sql = "SELECT * FROM giorno_saltato WHERE studente_id = ? ORDER BY data ASC";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studenteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new GiornoSaltato(
                        rs.getInt("id"),
                        rs.getInt("studente_id"),
                        rs.getDate("data").toLocalDate(),
                        rs.getString("tipo"),
                        rs.getString("note")
                    ));
                }
            }
        }
        return lista;
    }

    public boolean elimina(int studenteId, LocalDate data) throws SQLException {
        String sql = "DELETE FROM giorno_saltato WHERE studente_id = ? AND data = ?";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studenteId);
            ps.setDate(2, Date.valueOf(data));
            return ps.executeUpdate() > 0;
        }
    }
}