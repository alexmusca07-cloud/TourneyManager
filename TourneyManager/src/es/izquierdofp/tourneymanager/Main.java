/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package es.izquierdofp.tourneymanager;
import com.formdev.flatlaf.FlatLightLaf;
import es.izquierdofp.tourneymanager.datos.DatabaseManager;
import javax.swing.SwingUtilities;
import es.izquierdofp.tourneymanager.vista.VentanaPrincipal;
/**
 *
 * @author AlexG
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        FlatLightLaf.setup();
        DatabaseManager.inicializar();
        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipal().setVisible(true);
        });
    }
    
}
