package database;

import modello.Impegno;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ImpegnoDAO {

    public boolean inserisci(Impegno imp) throws SQLException {
        String sql = "INSERT INTO impegno (studente_id, giorno, inizio, fine, titolo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, imp.getStudenteId());
            ps.setInt(2, imp.getGiorno());
            ps.setTime(3, Time.valueOf(imp.getInizio()));
            ps.setTime(4, Time.valueOf(imp.getFine()));
            ps.setString(5, imp.getTitolo());

            int righe = ps.executeUpdate();
            if (righe > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        imp.setId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    public List<Impegno> trovaPerStudente(int studenteId) throws SQLException {
        List<Impegno> lista = new ArrayList<>();
        String sql = "SELECT * FROM impegno WHERE studente_id = ? ORDER BY giorno ASC, inizio ASC";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studenteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Impegno(
                        rs.getInt("id"),
                        rs.getInt("studente_id"),
                        rs.getInt("giorno"),
                        rs.getTime("inizio").toLocalTime(),
                        rs.getTime("fine").toLocalTime(),
                        rs.getString("titolo")
                    ));
                }
            }
        }
        return lista;
    }

    public boolean elimina(int id) throws SQLException {
        String sql = "DELETE FROM impegno WHERE id = ?";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}