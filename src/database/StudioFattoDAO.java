package database;

import modello.StudioFatto;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class StudioFattoDAO {

    public boolean inserisci(StudioFatto s) throws SQLException {
        String sql = "INSERT INTO studio_fatto (studente_id, esame_id, data, ore) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, s.getStudenteId());
            ps.setInt(2, s.getEsameId());
            ps.setDate(3, Date.valueOf(s.getData()));
            ps.setDouble(4, s.getOre());

            int righe = ps.executeUpdate();
            if (righe > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        s.setId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    public Map<Integer, Double> orePerEsame(int studenteId) throws SQLException {
        Map<Integer, Double> mappa = new HashMap<>();
        String sql = "SELECT esame_id, SUM(ore) AS tot FROM studio_fatto WHERE studente_id = ? GROUP BY esame_id";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studenteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    mappa.put(rs.getInt("esame_id"), rs.getDouble("tot"));
                }
            }
        }
        return mappa;
    }
}