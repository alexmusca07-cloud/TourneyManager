/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.datos;

import es.izquierdofp.tourneymanager.modelo.Jugador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author AlexG
 */
public class JugadorDAO {

    public List<Jugador> listar() {
        List<Jugador> jugadores = new ArrayList<>();
        String sql = "SELECT * FROM jugador ORDER BY equipo_id, nick";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Jugador jugador = new Jugador();
                jugador.setId(rs.getInt("id"));
                jugador.setEquipoId(rs.getInt("equipo_id"));
                jugador.setRolId(rs.getInt("rol_id"));
                jugador.setNick(rs.getString("nick"));
                jugador.setNombre(rs.getString("nombre"));
                jugador.setEdad(rs.getInt("edad"));
                jugadores.add(jugador);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return jugadores;
    }

    public List<Jugador> listarPorEquipo(int equipoId) {
        List<Jugador> jugadores = new ArrayList<>();
        String sql = "SELECT * FROM jugador WHERE equipo_id = ? ORDER BY nick";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, equipoId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Jugador jugador = new Jugador();
                    jugador.setId(rs.getInt("id"));
                    jugador.setEquipoId(rs.getInt("equipo_id"));
                    jugador.setRolId(rs.getInt("rol_id"));
                    jugador.setNick(rs.getString("nick"));
                    jugador.setNombre(rs.getString("nombre"));
                    jugador.setEdad(rs.getInt("edad"));
                    jugadores.add(jugador);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return jugadores;
    }

    public List<Jugador> buscar(String texto) {
        String filtro = texto.toLowerCase(java.util.Locale.ROOT);
        return listar().stream().filter(jugador ->
                jugador.getNick().toLowerCase(java.util.Locale.ROOT).contains(filtro)
                || jugador.getNombre().toLowerCase(java.util.Locale.ROOT).contains(filtro)).toList();
    }

    public Jugador obtener(int id) {
        return listar().stream().filter(jugador -> jugador.getId() == id).findFirst().orElse(null);
    }

    public int insertar(Jugador jugador) {
        String sql = "INSERT INTO jugador (equipo_id, rol_id, nick, nombre, edad) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            if (listarPorEquipo(jugador.getEquipoId()).size() >= 7) {
                return -1;
            }

            ps.setInt(1, jugador.getEquipoId());
            ps.setInt(2, jugador.getRolId());
            ps.setString(3, jugador.getNick());
            ps.setString(4, jugador.getNombre());
            ps.setInt(5, jugador.getEdad());

            if (ps.executeUpdate() != 1) {
                return -1;
            }

            try (PreparedStatement consultaId = conexion.prepareStatement("SELECT last_insert_rowid()"); ResultSet rs = consultaId.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    jugador.setId(id);
                    return id;
                }
            }

        } catch (Exception e) {
            return -1;
        }
        return -1;
    }

    public boolean actualizar(Jugador jugador) {
        String sql = "UPDATE jugador SET equipo_id = ?, rol_id = ?, nick = ?, nombre = ?, edad = ? WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            Jugador anterior = obtener(jugador.getId());
            if (anterior != null && anterior.getEquipoId() != jugador.getEquipoId()
                    && listarPorEquipo(jugador.getEquipoId()).size() >= 7) {
                return false;
            }

            ps.setInt(1, jugador.getEquipoId());
            ps.setInt(2, jugador.getRolId());
            ps.setString(3, jugador.getNick());
            ps.setString(4, jugador.getNombre());
            ps.setInt(5, jugador.getEdad());
            ps.setInt(6, jugador.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM jugador WHERE id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            return false;
        }
    }

    public int contar() {
        String sql = "SELECT COUNT(*) FROM jugador";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}
