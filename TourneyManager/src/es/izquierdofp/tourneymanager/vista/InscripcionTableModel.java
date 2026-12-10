/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

/**
 *
 * @author adria
 */
import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.table.AbstractTableModel;

public class InscripcionTableModel extends AbstractTableModel {

    private String[] columnas = {"ID", "Equipo", "Torneo", "Posición"};
    private ArrayList<Inscripcion> inscripciones = new ArrayList<>();
    private Map<Integer, String> nombresEquipos = new HashMap<>();
    private Map<Integer, String> nombresTorneos = new HashMap<>();

    @Override
    public int getRowCount() {
        return inscripciones.size();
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
        Inscripcion inscripcion = inscripciones.get(fila);

        switch (columna) {
            case 0:
                return inscripcion.getId();
            case 1:
                return nombresEquipos.getOrDefault(inscripcion.getEquipoId(), String.valueOf(inscripcion.getEquipoId()));
            case 2:
                return nombresTorneos.getOrDefault(inscripcion.getTorneoId(), String.valueOf(inscripcion.getTorneoId()));
            case 3:
                return inscripcion.getPosicion();
            default:
                return null;
        }
    }

    public void setNombres(Map<Integer, String> nombresEquipos, Map<Integer, String> nombresTorneos) {
        this.nombresEquipos = nombresEquipos;
        this.nombresTorneos = nombresTorneos;
    }

    public void setInscripciones(List<Inscripcion> inscripciones) {
        this.inscripciones = new ArrayList<>(inscripciones);
        fireTableDataChanged();
    }

    public Inscripcion getInscripcionAt(int fila) {
        return inscripciones.get(fila);
    }
}