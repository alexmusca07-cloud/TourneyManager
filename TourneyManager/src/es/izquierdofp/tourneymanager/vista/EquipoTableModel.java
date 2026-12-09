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
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.table.AbstractTableModel;
import java.awt.Image;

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
            return ImageIcon.class;
        }
        return Object.class;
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
                if (equipo.getLogo() != null && !equipo.getLogo().isEmpty()) {
                    ImageIcon imagen = new ImageIcon(equipo.getLogo());
                    Image escalada = imagen.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
                    return new ImageIcon(escalada);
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