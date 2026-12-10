/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

import es.izquierdofp.tourneymanager.datos.EquipoDAO;
import es.izquierdofp.tourneymanager.datos.InscripcionDAO;
import es.izquierdofp.tourneymanager.datos.TorneoDAO;
import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.modelo.Inscripcion;
import es.izquierdofp.tourneymanager.modelo.Torneo;
import java.text.ParseException;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author AlexG
 */
public class DialogoInscripcion extends javax.swing.JDialog {

    private Inscripcion inscripcion;
    private boolean guardado;
    private List<Equipo> equipos;
    private List<Torneo> torneos;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogoInscripcion.class.getName());

    /**
     * Creates new form DialogoInscripcion
     */
    public DialogoInscripcion(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        cargarEquipos();
        cargarTorneos();
        chkSinJugar.addActionListener(e -> actualizarPosicion());
        btnCancelar.addActionListener(e -> dispose());
        btnGuardar.addActionListener(e -> guardarInscripcion());
        setLocationRelativeTo(parent);
    }

    public DialogoInscripcion(java.awt.Frame parent, Inscripcion inscripcion) {
        this(parent, true);
        this.inscripcion = inscripcion;

        if (inscripcion != null) {
            setTitle("Editar inscripción");
            for (int i = 0; i < equipos.size(); i++) {
                if (equipos.get(i).getId() == inscripcion.getEquipoId()) {
                    cmbEquipo.setSelectedIndex(i);
                    break;
                }
            }
            for (int i = 0; i < torneos.size(); i++) {
                if (torneos.get(i).getId() == inscripcion.getTorneoId()) {
                    cmbTorneo.setSelectedIndex(i);
                    break;
                }
            }
            chkSinJugar.setSelected(inscripcion.getPosicion() == null);
            if (inscripcion.getPosicion() != null) {
                spnPosicion.setValue(inscripcion.getPosicion());
            }
            actualizarPosicion();
        }
    }

    public boolean isGuardado() {
        return guardado;
    }

    private void actualizarPosicion() {
        spnPosicion.setEnabled(!chkSinJugar.isSelected());
        lblPosicion.setEnabled(!chkSinJugar.isSelected());
    }

    private void cargarEquipos() {
        cmbEquipo.removeAllItems();
        equipos = new EquipoDAO().listar();
        for (Equipo equipo : equipos) {
            cmbEquipo.addItem(equipo.getNombre());
        }
        cmbEquipo.setSelectedIndex(-1);
    }

    private void cargarTorneos() {
        cmbTorneo.removeAllItems();
        torneos = new TorneoDAO().listar();
        for (Torneo torneo : torneos) {
            cmbTorneo.addItem(torneo.getNombre() + " (" + torneo.getFecha()
                    + ", ID " + torneo.getId() + ")");
        }
        cmbTorneo.setSelectedIndex(-1);
    }

    private void guardarInscripcion() {
        int indiceEquipo = cmbEquipo.getSelectedIndex();
        int indiceTorneo = cmbTorneo.getSelectedIndex();
        if (indiceEquipo < 0 || indiceTorneo < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un equipo y un torneo.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int equipoId = equipos.get(indiceEquipo).getId();
        int torneoId = torneos.get(indiceTorneo).getId();
        if (new EquipoDAO().obtener(equipoId) == null
                || new TorneoDAO().obtener(torneoId) == null) {
            JOptionPane.showMessageDialog(this, "El equipo o el torneo ya no está disponible.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Integer posicion = null;
        if (!chkSinJugar.isSelected()) {
            try {
                spnPosicion.commitEdit();
            } catch (ParseException e) {
                JOptionPane.showMessageDialog(this, "Introduce una posición válida.",
                        "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
                spnPosicion.requestFocusInWindow();
                return;
            }
            posicion = ((Number) spnPosicion.getValue()).intValue();
            if (posicion < 1) {
                JOptionPane.showMessageDialog(this, "La posición debe ser mayor que cero.",
                        "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        InscripcionDAO dao = new InscripcionDAO();
        int ocupadas = 0;
        for (Inscripcion existente : dao.listarPorTorneo(torneoId)) {
            if (inscripcion != null && existente.getId() == inscripcion.getId()) {
                continue;
            }
            ocupadas++;
            if (existente.getEquipoId() == equipoId) {
                JOptionPane.showMessageDialog(this, "Este equipo ya está inscrito en el torneo.",
                        "Inscripción duplicada", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (posicion != null && posicion.equals(existente.getPosicion())) {
                JOptionPane.showMessageDialog(this, "Esa posición ya está ocupada en el torneo.",
                        "Posición repetida", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        if (ocupadas >= 16) {
            JOptionPane.showMessageDialog(this, "El torneo ya tiene 16 equipos inscritos.",
                    "Torneo completo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Inscripcion datos = new Inscripcion();
        if (inscripcion != null) {
            datos.setId(inscripcion.getId());
        }
        datos.setEquipoId(equipoId);
        datos.setTorneoId(torneoId);
        datos.setPosicion(posicion);

        boolean correcto = inscripcion == null ? dao.insertar(datos) > 0 : dao.actualizar(datos);
        if (!correcto) {
            JOptionPane.showMessageDialog(this,
                    "No se ha podido guardar la inscripción. Comprueba los datos e inténtalo de nuevo.",
                    "Error al guardar", JOptionPane.ERROR_MESSAGE);
            return;
        }

        inscripcion = datos;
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

        lblEquipo = new javax.swing.JLabel();
        cmbEquipo = new javax.swing.JComboBox<>();
        lblTorneo = new javax.swing.JLabel();
        cmbTorneo = new javax.swing.JComboBox<>();
        chkSinJugar = new javax.swing.JCheckBox();
        lblPosicion = new javax.swing.JLabel();
        spnPosicion = new javax.swing.JSpinner();
        btnCancelar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nueva inscripción");
        setModal(true);

        lblEquipo.setText("Equipo");

        cmbEquipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        lblTorneo.setText("Torneo");

        cmbTorneo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        chkSinJugar.setText("Todavía no se ha jugado");

        lblPosicion.setText("Posición final");

        spnPosicion.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));

        btnCancelar.setText("Cancelar");

        btnGuardar.setText("Guardar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblEquipo)
                            .addComponent(lblTorneo)
                            .addComponent(lblPosicion))
                        .addGap(92, 92, 92)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbTorneo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cmbEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(spnPosicion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(52, 52, 52)
                        .addComponent(chkSinJugar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(118, 118, 118)
                .addComponent(btnCancelar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 117, Short.MAX_VALUE)
                .addComponent(btnGuardar)
                .addGap(107, 107, 107))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEquipo)
                    .addComponent(cmbEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTorneo)
                    .addComponent(cmbTorneo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addComponent(chkSinJugar)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPosicion)
                    .addComponent(spnPosicion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 72, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar)
                    .addComponent(btnGuardar))
                .addGap(56, 56, 56))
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
                DialogoInscripcion dialog = new DialogoInscripcion(new javax.swing.JFrame(), true);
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
    private javax.swing.JCheckBox chkSinJugar;
    private javax.swing.JComboBox<String> cmbEquipo;
    private javax.swing.JComboBox<String> cmbTorneo;
    private javax.swing.JLabel lblEquipo;
    private javax.swing.JLabel lblPosicion;
    private javax.swing.JLabel lblTorneo;
    private javax.swing.JSpinner spnPosicion;
    // End of variables declaration//GEN-END:variables
}
