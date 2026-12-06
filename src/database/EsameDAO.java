package database;

import modello.Esame;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EsameDAO {

    public boolean inserisci(Esame e) throws SQLException {
        String sql = "INSERT INTO esame (studente_id, nome_corso, cfu, difficolta, data_appello, giorni_ripasso, stato) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, e.getStudenteId());
            ps.setString(2, e.getNomeCorso());
            ps.setInt(3, e.getCfu());
            ps.setInt(4, e.getDifficolta());
            ps.setDate(5, Date.valueOf(e.getDataAppello()));
            ps.setInt(6, e.getGiorniRipasso());
            ps.setString(7, e.getStato());

            int righe = ps.executeUpdate();
            if (righe > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        e.setId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    public List<Esame> trovaPerStudente(int studenteId) throws SQLException {
        List<Esame> lista = new ArrayList<>();
        String sql = "SELECT * FROM esame WHERE studente_id = ? ORDER BY data_appello ASC";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studenteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mappaEsame(rs));
                }
            }
        }
        return lista;
    }

    public List<Esame> trovaDaDarePerStudente(int studenteId) throws SQLException {
        List<Esame> lista = new ArrayList<>();
        String sql = "SELECT * FROM esame WHERE studente_id = ? AND stato = 'DA_DARE' ORDER BY data_appello ASC";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studenteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mappaEsame(rs));
                }
            }
        }
        return lista;
    }

    public boolean aggiornaStato(int esameId, String nuovoStato) throws SQLException {
        String sql = "UPDATE esame SET stato = ? WHERE id = ?";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuovoStato);
            ps.setInt(2, esameId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean elimina(int esameId) throws SQLException {
        String sql = "DELETE FROM esame WHERE id = ?";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, esameId);
            return ps.executeUpdate() > 0;
        }
    }

    private Esame mappaEsame(ResultSet rs) throws SQLException {
        return new Esame(
            rs.getInt("id"),
            rs.getInt("studente_id"),
            rs.getString("nome_corso"),
            rs.getInt("cfu"),
            rs.getInt("difficolta"),
            rs.getDate("data_appello").toLocalDate(),
            rs.getInt("giorni_ripasso"),
            rs.getString("stato")
        );
    }
}