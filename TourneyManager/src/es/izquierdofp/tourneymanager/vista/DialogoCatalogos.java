/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.JuegoDAO;
import es.izquierdofp.tourneymanager.datos.JugadorDAO;
import es.izquierdofp.tourneymanager.datos.RolDAO;
import es.izquierdofp.tourneymanager.datos.TorneoDAO;
import es.izquierdofp.tourneymanager.modelo.Juego;
import es.izquierdofp.tourneymanager.modelo.Jugador;
import es.izquierdofp.tourneymanager.modelo.Rol;
import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

/**
 *
 * @author AlexG
 */
public class DialogoCatalogos extends javax.swing.JDialog {

    private List<Juego> juegos;
    private List<Rol> roles;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogoCatalogos.class.getName());

    /**
     * Creates new form DialogoCatalogos
     */
    public DialogoCatalogos(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        cargarJuegos();
        cargarRoles();
        btnAnadirJuego.addActionListener(e -> anadirJuego());
        btnRenombrarJuego.addActionListener(e -> renombrarJuego());
        btnAnadirRol.addActionListener(e -> anadirRol());
        btnRenombrarRol.addActionListener(e -> renombrarRol());
        btnEliminarJuego.addActionListener(e -> eliminarJuego());
        btnEliminarRol.addActionListener(e -> eliminarRol());
        btnCerrar.addActionListener(e -> dispose());
    }

    private void cargarJuegos() {
        juegos = new JuegoDAO().listar();
        DefaultListModel<String> modelo = new DefaultListModel<>();
        for (Juego juego : juegos) {
            modelo.addElement(juego.getNombre());
        }
        listaJuegos.setModel(modelo);
    }

    private void cargarRoles() {
        roles = new RolDAO().listar();
        DefaultListModel<String> modelo = new DefaultListModel<>();
        for (Rol rol : roles) {
            modelo.addElement(rol.getNombre());
        }
        listaRoles.setModel(modelo);
    }

    private String pedirNombre(String mensaje, String valorInicial) {
        String nombre = (String) JOptionPane.showInputDialog(this, mensaje,
                "Catálogos", JOptionPane.QUESTION_MESSAGE, null, null, valorInicial);
        if (nombre == null) {
            return null;
        }
        nombre = nombre.trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío.",
                    "Nombre obligatorio", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return nombre;
    }

    private void anadirJuego() {
        String nombre = pedirNombre("Nombre del videojuego:", "");
        if (nombre == null) {
            return;
        }
        Juego juego = new Juego();
        juego.setNombre(nombre);
        if (new JuegoDAO().insertar(juego) <= 0) {
            JOptionPane.showMessageDialog(this, "No se ha podido añadir el videojuego. Comprueba que el nombre no esté repetido.",
                    "Error al añadir", JOptionPane.ERROR_MESSAGE);
            return;
        }
        cargarJuegos();
    }

    private void renombrarJuego() {
        int indice = listaJuegos.getSelectedIndex();
        if (indice < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un videojuego.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Juego seleccionado = juegos.get(indice);
        String nombre = pedirNombre("Nuevo nombre del videojuego:", seleccionado.getNombre());
        if (nombre == null || nombre.equals(seleccionado.getNombre())) {
            return;
        }
        Juego juego = new Juego();
        juego.setId(seleccionado.getId());
        juego.setNombre(nombre);
        if (!new JuegoDAO().actualizar(juego)) {
            JOptionPane.showMessageDialog(this, "No se ha podido renombrar el videojuego. Comprueba que el nombre no esté repetido.",
                    "Error al renombrar", JOptionPane.ERROR_MESSAGE);
            return;
        }
        cargarJuegos();
    }

    private void anadirRol() {
        String nombre = pedirNombre("Nombre del rol:", "");
        if (nombre == null) {
            return;
        }
        Rol rol = new Rol();
        rol.setNombre(nombre);
        if (new RolDAO().insertar(rol) <= 0) {
            JOptionPane.showMessageDialog(this, "No se ha podido añadir el rol. Comprueba que el nombre no esté repetido.",
                    "Error al añadir", JOptionPane.ERROR_MESSAGE);
            return;
        }
        cargarRoles();
    }

    private void renombrarRol() {
        int indice = listaRoles.getSelectedIndex();
        if (indice < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un rol.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Rol seleccionado = roles.get(indice);
        String nombre = pedirNombre("Nuevo nombre del rol:", seleccionado.getNombre());
        if (nombre == null || nombre.equals(seleccionado.getNombre())) {
            return;
        }
        Rol rol = new Rol();
        rol.setId(seleccionado.getId());
        rol.setNombre(nombre);
        if (!new RolDAO().actualizar(rol)) {
            JOptionPane.showMessageDialog(this, "No se ha podido renombrar el rol. Comprueba que el nombre no esté repetido.",
                    "Error al renombrar", JOptionPane.ERROR_MESSAGE);
            return;
        }
        cargarRoles();
    }

    private void eliminarJuego() {
        int indice = listaJuegos.getSelectedIndex();
        if (indice < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un videojuego.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Juego juego = juegos.get(indice);
        for (Torneo torneo : new TorneoDAO().listar()) {
            if (torneo.getJuegoId() == juego.getId()) {
                JOptionPane.showMessageDialog(this, "No se puede eliminar: hay torneos que utilizan este videojuego.",
                        "Videojuego en uso", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Eliminar el videojuego " + juego.getNombre() + "?", "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        if (!new JuegoDAO().eliminar(juego.getId())) {
            JOptionPane.showMessageDialog(this, "No se ha podido eliminar el videojuego. Puede estar en uso.",
                    "Error al eliminar", JOptionPane.ERROR_MESSAGE);
            return;
        }
        cargarJuegos();
    }

    private void eliminarRol() {
        int indice = listaRoles.getSelectedIndex();
        if (indice < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un rol.",
                    "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Rol rol = roles.get(indice);
        for (Jugador jugador : new JugadorDAO().listar()) {
            if (jugador.getRolId() == rol.getId()) {
                JOptionPane.showMessageDialog(this, "No se puede eliminar: hay jugadores que utilizan este rol.",
                        "Rol en uso", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Eliminar el rol " + rol.getNombre() + "?", "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        if (!new RolDAO().eliminar(rol.getId())) {
            JOptionPane.showMessageDialog(this, "No se ha podido eliminar el rol. Puede estar en uso.",
                    "Error al eliminar", JOptionPane.ERROR_MESSAGE);
            return;
        }
        cargarRoles();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pestanasCatalogos = new javax.swing.JTabbedPane();
        panelJuegos = new javax.swing.JPanel();
        scrollJuegos = new javax.swing.JScrollPane();
        listaJuegos = new javax.swing.JList<>();
        accionesJuegos = new javax.swing.JPanel();
        btnAnadirJuego = new javax.swing.JButton();
        btnRenombrarJuego = new javax.swing.JButton();
        btnEliminarJuego = new javax.swing.JButton();
        panelRoles = new javax.swing.JPanel();
        scrollRoles = new javax.swing.JScrollPane();
        listaRoles = new javax.swing.JList<>();
        accionesRoles = new javax.swing.JPanel();
        btnAnadirRol = new javax.swing.JButton();
        btnRenombrarRol = new javax.swing.JButton();
        btnEliminarRol = new javax.swing.JButton();
        panelCerrar = new javax.swing.JPanel();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Catálogos");
        setModal(true);
        getContentPane().setLayout(new java.awt.BorderLayout(12, 12));

        panelJuegos.setLayout(new java.awt.BorderLayout(12, 12));
        scrollJuegos.setViewportView(listaJuegos);
        panelJuegos.add(scrollJuegos, java.awt.BorderLayout.CENTER);
        accionesJuegos.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        btnAnadirJuego.setText("Añadir");
        accionesJuegos.add(btnAnadirJuego);
        btnRenombrarJuego.setText("Renombrar");
        accionesJuegos.add(btnRenombrarJuego);
        btnEliminarJuego.setText("Eliminar");
        accionesJuegos.add(btnEliminarJuego);
        panelJuegos.add(accionesJuegos, java.awt.BorderLayout.SOUTH);
        pestanasCatalogos.addTab("Videojuegos", panelJuegos);

        panelRoles.setLayout(new java.awt.BorderLayout(12, 12));
        scrollRoles.setViewportView(listaRoles);
        panelRoles.add(scrollRoles, java.awt.BorderLayout.CENTER);
        accionesRoles.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        btnAnadirRol.setText("Añadir");
        accionesRoles.add(btnAnadirRol);
        btnRenombrarRol.setText("Renombrar");
        accionesRoles.add(btnRenombrarRol);
        btnEliminarRol.setText("Eliminar");
        accionesRoles.add(btnEliminarRol);
        panelRoles.add(accionesRoles, java.awt.BorderLayout.SOUTH);
        pestanasCatalogos.addTab("Roles", panelRoles);

        getContentPane().add(pestanasCatalogos, java.awt.BorderLayout.CENTER);

        panelCerrar.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        btnCerrar.setText("Cerrar");
        panelCerrar.add(btnCerrar);
        getContentPane().add(panelCerrar, java.awt.BorderLayout.SOUTH);

        setSize(new java.awt.Dimension(520, 400));
        setLocationRelativeTo(getParent());
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                DialogoCatalogos dialog = new DialogoCatalogos(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel accionesJuegos;
    private javax.swing.JPanel accionesRoles;
    private javax.swing.JButton btnAnadirJuego;
    private javax.swing.JButton btnAnadirRol;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnEliminarJuego;
    private javax.swing.JButton btnEliminarRol;
    private javax.swing.JButton btnRenombrarJuego;
    private javax.swing.JButton btnRenombrarRol;
    private javax.swing.JList<String> listaJuegos;
    private javax.swing.JList<String> listaRoles;
    private javax.swing.JPanel panelCerrar;
    private javax.swing.JPanel panelJuegos;
    private javax.swing.JPanel panelRoles;
    private javax.swing.JTabbedPane pestanasCatalogos;
    private javax.swing.JScrollPane scrollJuegos;
    private javax.swing.JScrollPane scrollRoles;
    // End of variables declaration//GEN-END:variables
}
