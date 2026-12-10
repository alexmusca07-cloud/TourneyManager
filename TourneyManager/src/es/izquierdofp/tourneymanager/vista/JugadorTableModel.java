/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

/**
 *
 * @author adria
 */
import es.izquierdofp.tourneymanager.modelo.Jugador;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;

public class JugadorTableModel extends AbstractTableModel {

    private String[] columnas = {"ID", "Nick", "Nombre", "Edad", "Equipo", "Rol"};
    private ArrayList<Jugador> jugadores = new ArrayList<>();
    private Map<Integer, String> nombresEquipos = new HashMap<>();
    private Map<Integer, String> nombresRoles = new HashMap<>();

    @Override
    public int getRowCount() {
        return jugadores.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int columna) {
        return columnas[columna];
    }

    @Override
    public Class<?> getColumnClass(int columna) {
        return String.class;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Jugador jugador = jugadores.get(fila);

        switch (columna) {
            case 0:
                return jugador.getId();
            case 1:
                return jugador.getNick();
            case 2:
                return jugador.getNombre();
            case 3:
                return jugador.getEdad();
            case 4:
                return nombresEquipos.getOrDefault(jugador.getEquipoId(), String.valueOf(jugador.getEquipoId()));
            case 5:
                return nombresRoles.getOrDefault(jugador.getRolId(), String.valueOf(jugador.getRolId()));
            default:
                return null;
        }
    }

    public void setNombres(Map<Integer, String> nombresEquipos, Map<Integer, String> nombresRoles) {
        this.nombresEquipos = nombresEquipos;
        this.nombresRoles = nombresRoles;
    }

    public void setJugadores(List<Jugador> jugadores) {
        this.jugadores = new ArrayList<>(jugadores);
        fireTableDataChanged();
    }

    public Jugador getJugadorAt(int fila) {
        return jugadores.get(fila);
    }
}