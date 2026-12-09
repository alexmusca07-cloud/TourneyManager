/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.datos;

/**
 *
 * @author AlexG
 */
import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class InscripcionDAO {

    public List<Inscripcion> listar() {
        String sql = "SELECT * FROM inscripcion "
                + "ORDER BY torneo_id, posicion IS NULL, posicion, id";
        return consultar(sql, null);
    }

    public List<Inscripcion> listarPorEquipo(int equipoId) {
        String sql = "SELECT * FROM inscripcion WHERE equipo_id = ? "
                + "ORDER BY torneo_id, posicion IS NULL, posicion, id";
        return consultar(sql, equipoId);
    }

    public List<Inscripcion> listarPorTorneo(int torneoId) {
        String sql = "SELECT * FROM inscripcion WHERE torneo_id = ? "
                + "ORDER BY posicion IS NULL, posicion, id";
        return consultar(sql, torneoId);
    }

    public Inscripcion obtener(int id) {
        List<Inscripcion> resultado = consultar(
                "SELECT * FROM inscripcion WHERE id = ?", id);

        return resultado.isEmpty() ? null : resultado.get(0);
    }

    public int insertar(Inscripcion inscripcion) {
        if (!esValida(inscripcion)) {
            return -1;
        }

        String sql = "INSERT INTO inscripcion "
                + "(equipo_id, torneo_id, posicion) "
                + "SELECT ?, ?, ? "
                + "WHERE (SELECT COUNT(*) FROM inscripcion "
                + "WHERE torneo_id = ?) < 16 "
                + "AND NOT EXISTS (SELECT 1 FROM inscripcion "
                + "WHERE torneo_id = ? AND posicion = ?)";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, inscripcion.getEquipoId());
            ps.setInt(2, inscripcion.getTorneoId());
            asignarPosicion(ps, 3, inscripcion.getPosicion());
            ps.setInt(4, inscripcion.getTorneoId());
            ps.setInt(5, inscripcion.getTorneoId());
            asignarPosicion(ps, 6, inscripcion.getPosicion());

            if (ps.executeUpdate() != 1) {
                return -1;
            }

            try (PreparedStatement consultaId = conexion.prepareStatement(
                    "SELECT last_insert_rowid()"); ResultSet rs = consultaId.executeQuery()) {

                if (rs.next()) {
                    int id = rs.getInt(1);
                    inscripcion.setId(id);
                    return id;
                }
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al insertar inscripción: " + e.getMessage());
        }

        return -1;
    }

    public boolean actualizar(Inscripcion inscripcion) {
        if (!esValida(inscripcion)) {
            return false;
        }

        String sql = "UPDATE inscripcion "
                + "SET equipo_id = ?, torneo_id = ?, posicion = ? "
                + "WHERE id = ? "
                + "AND (SELECT COUNT(*) FROM inscripcion "
                + "WHERE torneo_id = ? AND id <> ?) < 16 "
                + "AND NOT EXISTS (SELECT 1 FROM inscripcion "
                + "WHERE torneo_id = ? AND posicion = ? AND id <> ?)";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, inscripcion.getEquipoId());
            ps.setInt(2, inscripcion.getTorneoId());
            asignarPosicion(ps, 3, inscripcion.getPosicion());
            ps.setInt(4, inscripcion.getId());
            ps.setInt(5, inscripcion.getTorneoId());
            ps.setInt(6, inscripcion.getId());
            ps.setInt(7, inscripcion.getTorneoId());
            asignarPosicion(ps, 8, inscripcion.getPosicion());
            ps.setInt(9, inscripcion.getId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println(
                    "Error al actualizar inscripción: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM inscripcion WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println(
                    "Error al eliminar inscripción: " + e.getMessage());
            return false;
        }
    }

    public int contar() {
        String sql = "SELECT COUNT(*) FROM inscripcion";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al contar inscripciones: " + e.getMessage());
        }

        return 0;
    }

    private List<Inscripcion> consultar(String sql, Integer id) {
        List<Inscripcion> inscripciones = new ArrayList<>();

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            if (id != null) {
                ps.setInt(1, id);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    inscripciones.add(leerInscripcion(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al consultar inscripciones: " + e.getMessage());
        }

        return inscripciones;
    }

    private Inscripcion leerInscripcion(ResultSet rs) throws SQLException {
        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setId(rs.getInt("id"));
        inscripcion.setEquipoId(rs.getInt("equipo_id"));
        inscripcion.setTorneoId(rs.getInt("torneo_id"));

        int posicion = rs.getInt("posicion");
        inscripcion.setPosicion(rs.wasNull() ? null : posicion);

        return inscripcion;
    }

    private void asignarPosicion(
            PreparedStatement ps, int indice, Integer posicion)
            throws SQLException {

        if (posicion == null) {
            ps.setNull(indice, Types.INTEGER);
        } else {
            ps.setInt(indice, posicion);
        }
    }

    private boolean esValida(Inscripcion inscripcion) {
        return inscripcion != null
                && inscripcion.getEquipoId() > 0
                && inscripcion.getTorneoId() > 0
                && (inscripcion.getPosicion() == null
                || inscripcion.getPosicion() >= 1);
    }
}
