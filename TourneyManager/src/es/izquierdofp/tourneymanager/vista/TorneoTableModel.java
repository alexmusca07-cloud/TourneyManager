/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

/**
 *
 * @author adria
 */
import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;

public class TorneoTableModel extends AbstractTableModel {

    private String[] columnas = {"ID", "Nombre", "Juego", "Fecha", "Premio", "Online"};
    private ArrayList<Torneo> torneos = new ArrayList<>();
    private Map<Integer, String> nombresJuegos = new HashMap<>();

    @Override
    public int getRowCount() {
        return torneos.size();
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
        if (columna == 5) {
            return Boolean.class;
        }
        return String.class;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Torneo torneo = torneos.get(fila);

        switch (columna) {
            case 0:
                return torneo.getId();
            case 1:
                return torneo.getNombre();
            case 2:
                return nombresJuegos.getOrDefault(torneo.getJuegoId(), String.valueOf(torneo.getJuegoId()));
            case 3:
                return torneo.getFecha();
            case 4:
                return torneo.getPremio();
            case 5:
                return torneo.isOnline();
            default:
                return null;
        }
    }

    public void setNombresJuegos(Map<Integer, String> nombresJuegos) {
        this.nombresJuegos = nombresJuegos;
    }

    public void setTorneos(List<Torneo> torneos) {
        this.torneos = new ArrayList<>(torneos);
        fireTableDataChanged();
    }

    public Torneo getTorneoAt(int fila) {
        return torneos.get(fila);
    }
}
