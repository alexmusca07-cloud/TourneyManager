/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.EquipoDAO;
import es.izquierdofp.tourneymanager.datos.JugadorDAO;
import es.izquierdofp.tourneymanager.datos.RolDAO;
import es.izquierdofp.tourneymanager.modelo.Jugador;
import es.izquierdofp.tourneymanager.modelo.Rol;
import java.text.ParseException;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author AlexG
 */
public class DialogoJugador extends javax.swing.JDialog {

    private int equipoId;
    private Jugador jugador;
    private boolean guardado;
    private List<Rol> roles;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogoJugador.class.getName());

    /**
     * Creates new form DialogoJugador
     */
    public DialogoJugador(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        btnCancelar.addActionListener(e -> dispose());
    }

    public DialogoJugador(java.awt.Frame parent, int equipoId) {
        this(parent, true);
        this.equipoId = equipoId;
        cargarRoles();
        btnGuardar.addActionListener(e -> guardarJugador());
        setLocationRelativeTo(parent);
    }

    public DialogoJugador(java.awt.Frame parent, Jugador jugador) {
        this(parent, jugador.getEquipoId());
        this.jugador = jugador;
        setTitle("Editar jugador");
        txtNick.setText(jugador.getNick());
        txtNombre.setText(jugador.getNombre());
        spnEdad.setValue(jugador.getEdad());
        for (int i = 0; i < roles.size(); i++) {
            if (roles.get(i).getId() == jugador.getRolId()) {
                cmbRol.setSelectedIndex(i);
                break;
            }
        }
    }

    public boolean isGuardado() {
        return guardado;
    }

    private void cargarRoles() {
        cmbRol.removeAllItems();
        roles = new RolDAO().listar();
        for (Rol rol : roles) {
            cmbRol.addItem(rol.getNombre());
        }
        cmbRol.setSelectedIndex(-1);
    }

    private void guardarJugador() {
        String nick = txtNick.getText().trim();
        String nombre = txtNombre.getText().trim();

        if (nick.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Introduce el nick del jugador.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            txtNick.requestFocusInWindow();
            return;
        }
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Introduce el nombre del jugador.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            txtNombre.requestFocusInWindow();
            return;
        }
        int indiceRol = cmbRol.getSelectedIndex();
        if (indiceRol < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un rol.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            cmbRol.requestFocusInWindow();
            return;
        }

        try {
            spnEdad.commitEdit();
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Introduce una edad válida entre 14 y 60 años.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            spnEdad.requestFocusInWindow();
            return;
        }
        int edad = ((Number) spnEdad.getValue()).intValue();
        if (edad < 14 || edad > 60) {
            JOptionPane.showMessageDialog(this, "La edad debe estar entre 14 y 60 años.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (equipoId <= 0 || new EquipoDAO().obtener(equipoId) == null) {
            JOptionPane.showMessageDialog(this, "El equipo seleccionado ya no está disponible.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int rolId = roles.get(indiceRol).getId();
        if (new RolDAO().obtener(rolId) == null) {
            JOptionPane.showMessageDialog(this, "El rol seleccionado ya no está disponible.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JugadorDAO dao = new JugadorDAO();
        if (jugador == null && dao.listarPorEquipo(equipoId).size() >= 7) {
            JOptionPane.showMessageDialog(this, "El equipo ya tiene 7 jugadores.",
                    "Equipo completo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        for (Jugador existente : dao.listar()) {
            if (existente.getNick().equals(nick)
                    && (jugador == null || existente.getId() != jugador.getId())) {
                JOptionPane.showMessageDialog(this, "Ya existe un jugador con ese nick.",
                        "Nick repetido", JOptionPane.WARNING_MESSAGE);
                txtNick.requestFocusInWindow();
                return;
            }
        }

        Jugador datos = new Jugador();
        if (jugador != null) {
            datos.setId(jugador.getId());
        }
        datos.setEquipoId(equipoId);
        datos.setRolId(rolId);
        datos.setNick(nick);
        datos.setNombre(nombre);
        datos.setEdad(edad);

        boolean correcto = jugador == null ? dao.insertar(datos) > 0 : dao.actualizar(datos);
        if (!correcto) {
            JOptionPane.showMessageDialog(this, "No se ha podido guardar el jugador.",
                    "Error al guardar", JOptionPane.ERROR_MESSAGE);
            return;
        }
        jugador = datos;
        guardado = true;
        dispose();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblNick = new javax.swing.JLabel();
        txtNick = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblRol = new javax.swing.JLabel();
        cmbRol = new javax.swing.JComboBox<>();
        lblEdad = new javax.swing.JLabel();
        spnEdad = new javax.swing.JSpinner();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nuevo jugador");
        setModal(true);

        lblNick.setText("Nick");

        txtNick.setColumns(20);

        lblNombre.setText("Nombre");

        txtNombre.setColumns(20);

        lblRol.setText("Rol");

        cmbRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        lblEdad.setText("Edad");

        spnEdad.setModel(new javax.swing.SpinnerNumberModel(18, 14, 60, 1));
        spnEdad.setInheritsPopupMenu(true);

        btnCancelar.setText("Cancelar");

        btnGuardar.setText("Guardar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEdad)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNick)
                            .addComponent(lblNombre)
                            .addComponent(lblRol))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(114, 114, 114)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNick, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(8, 8, 8)
                                        .addComponent(spnEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbRol, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(86, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(157, 157, 157)
                .addComponent(btnCancelar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnGuardar)
                .addGap(88, 88, 88))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNick)
                    .addComponent(txtNick, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRol)
                    .addComponent(cmbRol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(lblEdad))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(spnEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar)
                    .addComponent(btnGuardar))
                .addGap(72, 72, 72))
        );

        pack();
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
                DialogoJugador dialog = new DialogoJugador(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JComboBox<String> cmbRol;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JLabel lblNick;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblRol;
    private javax.swing.JSpinner spnEdad;
    private javax.swing.JTextField txtNick;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
