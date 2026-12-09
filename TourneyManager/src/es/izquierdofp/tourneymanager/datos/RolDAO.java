/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.datos;

/**
 *
 * @author AlexG
 */
import es.izquierdofp.tourneymanager.modelo.Rol;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RolDAO {

    public List<Rol> listar() {
        List<Rol> roles = new ArrayList<>();
        String sql = "SELECT id, nombre FROM rol ORDER BY id";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                roles.add(leerRol(rs));
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al listar roles: " + e.getMessage());
        }

        return roles;
    }

    public Rol obtener(int id) {
        String sql = "SELECT id, nombre FROM rol WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return leerRol(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al obtener rol: " + e.getMessage());
        }

        return null;
    }

    public int insertar(Rol rol) {
        if (!esValido(rol)) {
            return -1;
        }

        String sql = "INSERT INTO rol (nombre) VALUES (?)";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, rol.getNombre());

            if (ps.executeUpdate() != 1) {
                return -1;
            }

            try (PreparedStatement consultaId = conexion.prepareStatement(
                    "SELECT last_insert_rowid()"); ResultSet rs = consultaId.executeQuery()) {

                if (rs.next()) {
                    int id = rs.getInt(1);
                    rol.setId(id);
                    return id;
                }
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al insertar rol: " + e.getMessage());
        }

        return -1;
    }

    public boolean actualizar(Rol rol) {
        if (!esValido(rol)) {
            return false;
        }

        String sql = "UPDATE rol SET nombre = ? WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, rol.getNombre());
            ps.setInt(2, rol.getId());

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println(
                    "Error al actualizar rol: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM rol WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            System.err.println(
                    "Error al eliminar rol: " + e.getMessage());
            return false;
        }
    }

    public int contar() {
        String sql = "SELECT COUNT(*) FROM rol";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al contar roles: " + e.getMessage());
        }

        return 0;
    }

    private Rol leerRol(ResultSet rs) throws SQLException {
        Rol rol = new Rol();
        rol.setId(rs.getInt("id"));
        rol.setNombre(rs.getString("nombre"));
        return rol;
    }

    private boolean esValido(Rol rol) {
        return rol != null
                && rol.getNombre() != null
                && !rol.getNombre().isBlank();

    }
}
