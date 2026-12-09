/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.datos;

/**
 *
 * @author AlexG
 */
import es.izquierdofp.tourneymanager.modelo.Juego;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JuegoDAO {

    public List<Juego> listar() {
        List<Juego> juegos = new ArrayList<>();
        String sql = "SELECT id, nombre FROM juego ORDER BY id";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                juegos.add(leerJuego(rs));
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al listar juegos: " + e.getMessage());
        }

        return juegos;
    }

    public Juego obtener(int id) {
        String sql = "SELECT id, nombre FROM juego WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return leerJuego(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al obtener juego: " + e.getMessage());
        }

        return null;
    }

    public int insertar(Juego juego) {
        if (!esValido(juego)) {
            return -1;
        }

        String sql = "INSERT INTO juego (nombre) VALUES (?)";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, juego.getNombre());

            if (ps.executeUpdate() != 1) {
                return -1;
            }

            try (PreparedStatement consultaId = conexion.prepareStatement(
                    "SELECT last_insert_rowid()"); ResultSet rs = consultaId.executeQuery()) {

                if (rs.next()) {
                    int id = rs.getInt(1);
                    juego.setId(id);
                    return id;
                }
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al insertar juego: " + e.getMessage());
        }

        return -1;
    }

    public boolean actualizar(Juego juego) {
        if (!esValido(juego)) {
            return false;
        }

        String sql = "UPDATE juego SET nombre = ? WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, juego.getNombre());
            ps.setInt(2, juego.getId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println(
                    "Error al actualizar juego: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM juego WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println(
                    "Error al eliminar juego: " + e.getMessage());
            return false;
        }
    }

    public int contar() {
        String sql = "SELECT COUNT(*) FROM juego";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al contar juegos: " + e.getMessage());
        }

        return 0;
    }

    private Juego leerJuego(ResultSet rs) throws SQLException {
        Juego juego = new Juego();
        juego.setId(rs.getInt("id"));
        juego.setNombre(rs.getString("nombre"));
        return juego;
    }

    private boolean esValido(Juego juego) {
        return juego != null
                && juego.getNombre() != null
                && !juego.getNombre().isBlank();
    }
}
