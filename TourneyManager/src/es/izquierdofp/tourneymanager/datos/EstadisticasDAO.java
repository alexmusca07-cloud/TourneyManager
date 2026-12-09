/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.datos;

/**
 *
 * @author AlexG
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public class EstadisticasDAO {

    public int equiposInscritos(int torneoId) {
        String sql = "SELECT COUNT(*) FROM inscripcion WHERE torneo_id = ?";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, torneoId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al contar equipos inscritos: " + e.getMessage());
        }

        return 0;
    }

    public double premioTotal() {
        String sql = "SELECT SUM(premio) FROM torneo";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al calcular el premio total: " + e.getMessage());
        }

        return 0;
    }

    public Map<String, Integer> ranking() {
        Map<String, Integer> ranking = new LinkedHashMap<>();

        String sql = "SELECT e.nombre, SUM(CASE "
                + "WHEN i.posicion = 1 THEN 10 "
                + "WHEN i.posicion = 2 THEN 6 "
                + "WHEN i.posicion = 3 THEN 4 "
                + "WHEN i.posicion IS NOT NULL THEN 1 "
                + "ELSE 0 END) AS puntos "
                + "FROM equipo e "
                + "LEFT JOIN inscripcion i ON i.equipo_id = e.id "
                + "GROUP BY e.id, e.nombre "
                + "ORDER BY puntos DESC, e.nombre";

        try (Connection conexion = DatabaseManager.getConnection(); PreparedStatement ps = conexion.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ranking.put(rs.getString("nombre"), rs.getInt("puntos"));
            }

        } catch (SQLException e) {
            System.err.println(
                    "Error al calcular el ranking: " + e.getMessage());
        }

        return ranking;
    }
}
