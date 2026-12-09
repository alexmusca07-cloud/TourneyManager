/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.datos;

/**
 *
 * @author AlexG
 */
import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TorneoDAO {

    public List<Torneo> listar() {
        List<Torneo> torneos = new ArrayList<>();
        String sql = "SELECT * FROM torneo ORDER BY fecha, id";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                torneos.add(leerTorneo(rs));
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al listar torneos: " + e.getMessage());
        }

        return torneos;
    }

    public List<Torneo> buscar(String texto) {
        List<Torneo> resultado = new ArrayList<>();
        String filtro = texto == null
                ? ""
                : texto.toLowerCase(Locale.ROOT);

        for (Torneo torneo : listar()) {
            if (torneo.getNombre()
                    .toLowerCase(Locale.ROOT)
                    .contains(filtro)) {
                resultado.add(torneo);
            }
        }

        return resultado;
    }

    public Torneo obtener(int id) {
        String sql = "SELECT * FROM torneo WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return leerTorneo(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al obtener torneo: " + e.getMessage());
        }

        return null;
    }

    public int insertar(Torneo torneo) {
        if (!esValido(torneo)) {
            return -1;
        }

        String sql = "INSERT INTO torneo "
                + "(nombre, juego_id, fecha, premio, online) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, torneo.getNombre());
            ps.setInt(2, torneo.getJuegoId());
            ps.setString(3, torneo.getFecha());
            ps.setDouble(4, torneo.getPremio());
            ps.setBoolean(5, torneo.isOnline());

            if (ps.executeUpdate() != 1) {
                return -1;
            }

            try (PreparedStatement consultaId = conexion.prepareStatement(
                    "SELECT last_insert_rowid()"); ResultSet rs = consultaId.executeQuery()) {

                if (rs.next()) {
                    int id = rs.getInt(1);
                    torneo.setId(id);
                    return id;
                }
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al insertar torneo: " + e.getMessage());
        }

        return -1;
    }

    public boolean actualizar(Torneo torneo) {
        if (!esValido(torneo)) {
            return false;
        }

        String sql = "UPDATE torneo SET nombre = ?, juego_id = ?, "
                + "fecha = ?, premio = ?, online = ? WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, torneo.getNombre());
            ps.setInt(2, torneo.getJuegoId());
            ps.setString(3, torneo.getFecha());
            ps.setDouble(4, torneo.getPremio());
            ps.setBoolean(5, torneo.isOnline());
            ps.setInt(6, torneo.getId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println(
                    "Error al actualizar torneo: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM torneo WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println(
                    "Error al eliminar torneo: " + e.getMessage());
            return false;
        }
    }

    public int contar() {
        String sql = "SELECT COUNT(*) FROM torneo";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al contar torneos: " + e.getMessage());
        }

        return 0;
    }

    private Torneo leerTorneo(ResultSet rs) throws SQLException {
        Torneo torneo = new Torneo();
        torneo.setId(rs.getInt("id"));
        torneo.setNombre(rs.getString("nombre"));
        torneo.setJuegoId(rs.getInt("juego_id"));
        torneo.setFecha(rs.getString("fecha"));
        torneo.setPremio(rs.getDouble("premio"));
        torneo.setOnline(rs.getBoolean("online"));
        return torneo;
    }

    private boolean esValido(Torneo torneo) {
        if (torneo == null
                || torneo.getNombre() == null
                || torneo.getNombre().isBlank()
                || torneo.getJuegoId() <= 0
                || torneo.getFecha() == null
                || !torneo.getFecha().matches(
                        "[0-9]{4}-[0-9]{2}-[0-9]{2}")
                || !Double.isFinite(torneo.getPremio())
                || torneo.getPremio() < 0) {
            return false;
        }

        try {
            LocalDate.parse(torneo.getFecha());
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
