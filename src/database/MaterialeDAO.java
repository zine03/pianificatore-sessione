package database;

import modello.Materiale;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaterialeDAO {

    public boolean inserisci(Materiale m) throws SQLException {
        String sql = "INSERT INTO materiale (esame_id, autore_id, titolo, percorso_file, condiviso) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, m.getIdEsame());
            ps.setInt(2, m.getIdAutore());
            ps.setString(3, m.getTitolo());
            ps.setString(4, m.getPath());
            ps.setBoolean(5, m.isCondiviso());

            int righe = ps.executeUpdate();
            if (righe > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        m.setId(rs.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }

    public List<Materiale> trovaPerEsame(int esameId) throws SQLException {
        List<Materiale> lista = new ArrayList<>();
        String sql = "SELECT * FROM materiale WHERE esame_id = ? ORDER BY id ASC";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, esameId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mappaMateriale(rs));
                }
            }
        }
        return lista;
    }

    public List<Materiale> trovaCondivisiPerCorso(String nomeCorso) throws SQLException {
        List<Materiale> lista = new ArrayList<>();
        String sql = "SELECT m.* FROM materiale m JOIN esame e ON m.esame_id = e.id " +
                     "WHERE LOWER(e.nome_corso) = LOWER(?) AND m.condiviso = TRUE ORDER BY m.id ASC";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nomeCorso);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mappaMateriale(rs));
                }
            }
        }
        return lista;
    }

    public boolean elimina(int materialeId) throws SQLException {
        String sql = "DELETE FROM materiale WHERE id = ?";
        try (Connection conn = ConnessioneDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, materialeId);
            return ps.executeUpdate() > 0;
        }
    }

    private Materiale mappaMateriale(ResultSet rs) throws SQLException {
        return new Materiale(
            rs.getInt("id"),
            rs.getInt("esame_id"),
            rs.getInt("autore_id"),
            rs.getString("titolo"),
            rs.getString("percorso_file"),
            rs.getBoolean("condiviso")
        );
    }
}