package es.izquierdofp.tourneymanager.vista;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class InscripcionRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable tabla, Object valor,
            boolean seleccionado, boolean tieneFoco, int fila, int columna) {
        super.getTableCellRendererComponent(tabla, valor, seleccionado, tieneFoco, fila, columna);

        if (!seleccionado) {
            Object dato = tabla.getModel().getValueAt(tabla.convertRowIndexToModel(fila), 3);
            boolean oscuro = tabla.getBackground().getRed()
                    + tabla.getBackground().getGreen()
                    + tabla.getBackground().getBlue() < 384;

            if (dato instanceof Number posicion) {
                switch (posicion.intValue()) {
                    case 1 -> setBackground(oscuro ? new Color(110, 85, 20) : new Color(255, 235, 160));
                    case 2 -> setBackground(oscuro ? new Color(80, 90, 100) : new Color(220, 225, 230));
                    case 3 -> setBackground(oscuro ? new Color(110, 70, 45) : new Color(230, 195, 160));
                    default -> setBackground(tabla.getBackground());
                }
                if (posicion.intValue() >= 1 && posicion.intValue() <= 3) {
                    setForeground(oscuro ? Color.WHITE : new Color(35, 35, 35));
                }
            } else {
                setBackground(tabla.getBackground());
            }
        }
        return this;
    }
}
