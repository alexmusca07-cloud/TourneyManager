/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.modelo.Equipo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author AlexG
 */
public class EquipoDAO {

    private JugadorDAO jugadorDAO = new JugadorDAO();

    public List<Equipo> listar() {
        ArrayList<Equipo> equipos = new ArrayList<>();

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement("SELECT * FROM equipo ORDER BY nombre"); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Equipo equipo = new Equipo();
                equipo.setId(rs.getInt("id"));
                equipo.setNombre(rs.getString("nombre"));
                equipo.setCiudad(rs.getString("ciudad"));
                equipo.setFundacion(rs.getInt("fundacion"));
                equipo.setLogo(rs.getString("logo"));
                equipos.add(equipo);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar equipos: " + e.getMessage());
        }

        return equipos;
    }

    public List<Equipo> buscar(String texto) {
        ArrayList<Equipo> equipos = new ArrayList<>();

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement("SELECT * FROM equipo WHERE nombre LIKE ? OR ciudad LIKE ? ORDER BY nombre")) {

            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Equipo equipo = new Equipo();
                    equipo.setId(rs.getInt("id"));
                    equipo.setNombre(rs.getString("nombre"));
                    equipo.setCiudad(rs.getString("ciudad"));
                    equipo.setFundacion(rs.getInt("fundacion"));
                    equipo.setLogo(rs.getString("logo"));
                    equipos.add(equipo);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar equipos: " + e.getMessage());
        }

        return equipos;
    }

    public Equipo obtener(int id) {
        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement("SELECT * FROM equipo WHERE id = ?")) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Equipo equipo = new Equipo();
                    equipo.setId(rs.getInt("id"));
                    equipo.setNombre(rs.getString("nombre"));
                    equipo.setCiudad(rs.getString("ciudad"));
                    equipo.setFundacion(rs.getInt("fundacion"));
                    equipo.setLogo(rs.getString("logo"));
                    return equipo;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener equipo: " + e.getMessage());
        }

        return null;
    }

    public int insertar(Equipo equipo) {
        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement("INSERT INTO equipo (nombre, ciudad, fundacion, logo) VALUES (?, ?, ?, ?)")) {

            ps.setString(1, equipo.getNombre());
            ps.setString(2, equipo.getCiudad());
            ps.setInt(3, equipo.getFundacion());
            ps.setString(4, equipo.getLogo());
            ps.executeUpdate();

            try (PreparedStatement ps2 = conexion.prepareStatement("SELECT last_insert_rowid()"); ResultSet rs = ps2.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    equipo.setId(id);
                    return id;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar equipo: " + e.getMessage());
        }

        return -1;
    }

    public boolean actualizar(Equipo equipo) {
        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement("UPDATE equipo SET nombre = ?, ciudad = ?, fundacion = ?, logo = ? WHERE id = ?")) {

            ps.setString(1, equipo.getNombre());
            ps.setString(2, equipo.getCiudad());
            ps.setInt(3, equipo.getFundacion());
            ps.setString(4, equipo.getLogo());
            ps.setInt(5, equipo.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar equipo: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement("DELETE FROM equipo WHERE id = ?")) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar equipo: " + e.getMessage());
            return false;
        }
    }

    public int contar() {
        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement("SELECT COUNT(*) FROM equipo"); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Error al contar equipos: " + e.getMessage());
        }

        return 0;
    }
}
