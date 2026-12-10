package es.izquierdofp.tourneymanager.vista;

import java.awt.Color;
import java.awt.Component;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class TorneoRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable tabla, Object valor,
            boolean seleccionado, boolean tieneFoco, int fila, int columna) {
        super.getTableCellRendererComponent(tabla, valor, seleccionado, tieneFoco, fila, columna);

        if (!seleccionado) {
            Object dato = tabla.getModel().getValueAt(tabla.convertRowIndexToModel(fila), 3);
            try {
                LocalDate fecha = LocalDate.parse((String) dato);
                LocalDate hoy = LocalDate.now();
                boolean oscuro = tabla.getBackground().getRed()
                        + tabla.getBackground().getGreen()
                        + tabla.getBackground().getBlue() < 384;

                if (fecha.isBefore(hoy)) {
                    setForeground(oscuro ? new Color(170, 170, 170) : new Color(110, 110, 110));
                } else if (!fecha.isAfter(hoy.plusDays(7))) {
                    setForeground(oscuro ? new Color(255, 175, 85) : new Color(170, 90, 0));
                } else {
                    setForeground(oscuro ? new Color(130, 215, 145) : new Color(35, 125, 55));
                }
            } catch (DateTimeParseException | ClassCastException | NullPointerException e) {
                setForeground(tabla.getForeground());
            }
        }
        return this;
    }
}
