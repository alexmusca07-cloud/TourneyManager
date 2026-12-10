/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

/**
 *
 * @author AlexG
 */
import es.izquierdofp.tourneymanager.datos.JuegoDAO;
import es.izquierdofp.tourneymanager.modelo.Juego;
import es.izquierdofp.tourneymanager.modelo.Torneo;
import es.izquierdofp.tourneymanager.datos.TorneoDAO;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;

public class DialogoTorneo extends javax.swing.JDialog {

    private Torneo torneo;
    private boolean guardado = false;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogoTorneo.class.getName());

    /**
     * Creates new form DialogoTorneo
     */
    public DialogoTorneo(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    public DialogoTorneo(java.awt.Frame parent, Torneo torneo) {
        this(parent, true);
        this.torneo = torneo;

        cargarJuegos();

        if (torneo != null) {
            setTitle("Editar torneo");
            cargarTorneo();
        }

        setLocationRelativeTo(parent);
    }

    private void cargarJuegos() {
        cmbJuego.removeAllItems();

        JuegoDAO juegoDAO = new JuegoDAO();

        for (Juego juego : juegoDAO.listar()) {
            cmbJuego.addItem(juego.getNombre());
        }

        cmbJuego.setSelectedIndex(-1);
    }

    private void cargarTorneo() {
        txtNombre.setText(torneo.getNombre());
        txtFecha.setText(torneo.getFecha());
        spnPremio.setValue(torneo.getPremio());
        chkOnline.setSelected(torneo.isOnline());

        JuegoDAO juegoDAO = new JuegoDAO();
        Juego juego = juegoDAO.obtener(torneo.getJuegoId());

        if (juego != null) {
            cmbJuego.setSelectedItem(juego.getNombre());
        }
    }

    public boolean isGuardado() {
        return guardado;
    }

    private void guardarTorneo() {
        String nombre = txtNombre.getText().trim();
        String fecha = txtFecha.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Introduce el nombre del torneo.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            txtNombre.requestFocusInWindow();
            return;
        }

        String nombreJuego = (String) cmbJuego.getSelectedItem();
        if (nombreJuego == null) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un videojuego.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            cmbJuego.requestFocusInWindow();
            return;
        }

        int juegoId = -1;
        for (Juego juego : new JuegoDAO().listar()) {
            if (juego.getNombre().equals(nombreJuego)) {
                juegoId = juego.getId();
                break;
            }
        }

        if (juegoId == -1) {
            JOptionPane.showMessageDialog(this,
                    "El videojuego seleccionado ya no está disponible.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!fecha.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) {
            JOptionPane.showMessageDialog(this,
                    "La fecha debe tener el formato AAAA-MM-DD.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            txtFecha.requestFocusInWindow();
            return;
        }

        try {
            LocalDate.parse(fecha);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                    "Introduce una fecha que exista realmente.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            txtFecha.requestFocusInWindow();
            return;
        }

        try {
            spnPremio.commitEdit();
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this,
                    "Introduce un premio numérico válido.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            spnPremio.requestFocusInWindow();
            return;
        }

        double premio = ((Number) spnPremio.getValue()).doubleValue();
        if (!Double.isFinite(premio) || premio < 0) {
            JOptionPane.showMessageDialog(this,
                    "El premio debe ser un número igual o mayor que cero.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            spnPremio.requestFocusInWindow();
            return;
        }

        Torneo datos = new Torneo();
        datos.setNombre(nombre);
        datos.setJuegoId(juegoId);
        datos.setFecha(fecha);
        datos.setPremio(premio);
        datos.setOnline(chkOnline.isSelected());

        TorneoDAO torneoDAO = new TorneoDAO();
        boolean resultado;

        if (torneo == null) {
            resultado = torneoDAO.insertar(datos) > 0;
        } else {
            datos.setId(torneo.getId());
            resultado = torneoDAO.actualizar(datos);
        }

        if (!resultado) {
            JOptionPane.showMessageDialog(this,
                    "No se ha podido guardar el torneo. Consulta la ventana Output.",
                    "Error al guardar", JOptionPane.ERROR_MESSAGE);
            return;
        }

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

        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblJuego = new javax.swing.JLabel();
        cmbJuego = new javax.swing.JComboBox();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblPremio = new javax.swing.JLabel();
        spnPremio = new javax.swing.JSpinner();
        chkOnline = new javax.swing.JCheckBox();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nuevo torneo");
        setModal(true);
        setResizable(false);

        lblNombre.setText("Nombre");

        lblJuego.setText("Videojuego");

        lblFecha.setText("Fecha (AAAA-MM-DD)");

        lblPremio.setText("Premio");

        spnPremio.setModel(new javax.swing.SpinnerNumberModel(0.0d, 0.0d, null, 1.0d));
        spnPremio.setEditor(new javax.swing.JSpinner.NumberEditor(spnPremio, "0.00"));

        chkOnline.setText("Torneo online");

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNombre)
                    .addComponent(txtNombre)
                    .addComponent(lblJuego)
                    .addComponent(cmbJuego, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFecha)
                            .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPremio)
                            .addComponent(spnPremio, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(chkOnline)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnCancelar)
                        .addGap(12, 12, 12)
                        .addComponent(btnGuardar)))
                .addGap(24, 24, 24))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblNombre)
                .addGap(6, 6, 6)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblJuego)
                .addGap(6, 6, 6)
                .addComponent(cmbJuego, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFecha)
                    .addComponent(lblPremio))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnPremio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(chkOnline)
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar)
                    .addComponent(btnGuardar))
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        guardarTorneo();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnCancelarActionPerformed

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
                DialogoTorneo dialog = new DialogoTorneo(new javax.swing.JFrame(), true);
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
    private javax.swing.JCheckBox chkOnline;
    private javax.swing.JComboBox cmbJuego;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblJuego;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPremio;
    private javax.swing.JSpinner spnPremio;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
