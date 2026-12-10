/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

/**
 *
 * @author adria
 */
import es.izquierdofp.tourneymanager.modelo.Equipo;
import java.awt.Image;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.table.AbstractTableModel;

public class EquipoTableModel extends AbstractTableModel {

    private String[] columnas = {"ID", "Nombre", "Ciudad", "Fundación", "Logo"};
    private ArrayList<Equipo> equipos = new ArrayList<>();

    @Override
    public int getRowCount() {
        return equipos.size();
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
        if (columna == 4) {
            return Icon.class;
        }
        return String.class;
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Equipo equipo = equipos.get(fila);

        switch (columna) {
            case 0:
                return equipo.getId();
            case 1:
                return equipo.getNombre();
            case 2:
                return equipo.getCiudad();
            case 3:
                return equipo.getFundacion();
            case 4:
                String ruta = equipo.getLogo();
                if (ruta != null && !ruta.isEmpty() && new File(ruta).exists()) {
                    ImageIcon icono = new ImageIcon(ruta);
                    Image img = icono.getImage().getScaledInstance(48, 48, Image.SCALE_SMOOTH);
                    return new ImageIcon(img);
                }
                return null;
            default:
                return null;
        }
    }

    public void setEquipos(List<Equipo> equipos) {
        this.equipos = new ArrayList<>(equipos);
        fireTableDataChanged();
    }

    public Equipo getEquipoAt(int fila) {
        return equipos.get(fila);
    }
}