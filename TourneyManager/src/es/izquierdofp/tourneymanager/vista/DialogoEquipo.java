/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;

/**
 *
 * @author AlexG
 */
import es.izquierdofp.tourneymanager.modelo.Equipo;
import es.izquierdofp.tourneymanager.datos.EquipoDAO;
import java.io.File;
import java.text.ParseException;
import javax.swing.JOptionPane;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

public class DialogoEquipo extends javax.swing.JDialog {

    private Equipo equipo;
    private String rutaLogo;
    private boolean guardado = false;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogoEquipo.class.getName());

    /**
     * Creates new form DialogoEquipo
     */
    public DialogoEquipo(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
    }

    public DialogoEquipo(java.awt.Frame parent, Equipo equipo) {
        this(parent, true);
        this.equipo = equipo;

        if (equipo != null) {
            setTitle("Editar equipo");
            lblTitulo.setText("Editar equipo");
            lblDescripcion.setText("Modifica los datos del equipo");
            cargarEquipo();
        }

        setLocationRelativeTo(parent);
    }

    private void cargarEquipo() {
        txtNombre.setText(equipo.getNombre());
        txtCiudad.setText(equipo.getCiudad());
        spnFundacion.setValue(equipo.getFundacion());
        rutaLogo = equipo.getLogo();

        if (rutaLogo != null && !rutaLogo.isBlank()) {
            if (!mostrarLogo(new File(rutaLogo))) {
                lblVistaLogo.setText("Logo no disponible");
            }
        }
    }

    public boolean isGuardado() {
        return guardado;
    }

    private void guardarEquipo() {
        String nombre = txtNombre.getText().trim();
        String ciudad = txtCiudad.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Introduce el nombre del equipo.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            txtNombre.requestFocusInWindow();
            return;
        }

        if (ciudad.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Introduce la ciudad del equipo.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            txtCiudad.requestFocusInWindow();
            return;
        }

        try {
            spnFundacion.commitEdit();
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this,
                    "Introduce un año válido entre 1990 y 2100.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            spnFundacion.requestFocusInWindow();
            return;
        }

        int fundacion = ((Number) spnFundacion.getValue()).intValue();

        if (fundacion < 1990 || fundacion > 2100) {
            JOptionPane.showMessageDialog(this,
                    "El año de fundación debe estar entre 1990 y 2100.",
                    "Datos incorrectos", JOptionPane.WARNING_MESSAGE);
            spnFundacion.requestFocusInWindow();
            return;
        }

        Equipo datos = new Equipo();
        datos.setNombre(nombre);
        datos.setCiudad(ciudad);
        datos.setFundacion(fundacion);
        datos.setLogo(rutaLogo);

        EquipoDAO equipoDAO = new EquipoDAO();
        boolean resultado;

        if (equipo == null) {
            resultado = equipoDAO.insertar(datos) > 0;
        } else {
            datos.setId(equipo.getId());
            resultado = equipoDAO.actualizar(datos);
        }

        if (!resultado) {
            JOptionPane.showMessageDialog(this,
                    "No se ha podido guardar el equipo.\n"
                    + "El nombre debe ser único. Si no está repetido, "
                    + "consulta el error en la ventana Output.",
                    "Error al guardar", JOptionPane.ERROR_MESSAGE);
            return;
        }

        guardado = true;
        dispose();
    }

    private void seleccionarLogo() {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccionar logo del equipo");
        selector.setFileSelectionMode(JFileChooser.FILES_ONLY);
        selector.setAcceptAllFileFilterUsed(false);
        selector.setFileFilter(new FileNameExtensionFilter(
                "Imágenes (*.png, *.jpg, *.jpeg, *.gif, *.bmp)",
                "png", "jpg", "jpeg", "gif", "bmp"));

        if (selector.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File archivo = selector.getSelectedFile();

        if (mostrarLogo(archivo)) {
            rutaLogo = archivo.getAbsolutePath();
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se puede abrir la imagen seleccionada.\n"
                    + "Elige un archivo de imagen válido.",
                    "Imagen no válida", JOptionPane.WARNING_MESSAGE);
        }
    }

    private boolean mostrarLogo(File archivo) {
        try {
            BufferedImage imagen = ImageIO.read(archivo);

            if (imagen == null) {
                return false;
            }

            int anchoDisponible = Math.max(1, lblVistaLogo.getWidth() - 12);
            int altoDisponible = Math.max(1, lblVistaLogo.getHeight() - 12);

            double escala = Math.min(
                    (double) anchoDisponible / imagen.getWidth(),
                    (double) altoDisponible / imagen.getHeight());

            int ancho = Math.max(1,
                    (int) (imagen.getWidth() * escala));
            int alto = Math.max(1,
                    (int) (imagen.getHeight() * escala));

            Image imagenEscalada = imagen.getScaledInstance(
                    ancho, alto, Image.SCALE_SMOOTH);

            lblVistaLogo.setIcon(new ImageIcon(imagenEscalada));
            lblVistaLogo.setText("");
            return true;

        } catch (IOException e) {
            return false;
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblDescripcion = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtCiudad = new javax.swing.JTextField();
        lblCiudad = new javax.swing.JLabel();
        lblFundacion = new javax.swing.JLabel();
        spnFundacion = new javax.swing.JSpinner();
        lblLogo = new javax.swing.JLabel();
        lblVistaLogo = new javax.swing.JLabel();
        btnSeleccionarLogo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Nuevo equipo");
        setModal(true);
        setResizable(false);

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setText("Nuevo equipo");

        lblDescripcion.setText("Introduce los datos del equipo");

        lblNombre.setText("Nombre");

        lblCiudad.setText("Ciudad");

        lblFundacion.setText("Año de fundación");

        spnFundacion.setModel(new javax.swing.SpinnerNumberModel(2026, 1990, 2100, 1));
        spnFundacion.setEditor(new javax.swing.JSpinner.NumberEditor(spnFundacion, "0"));

        lblLogo.setText("Logo");

        lblVistaLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblVistaLogo.setText("Sin logo");

        btnSeleccionarLogo.setText("Elegir imagen…");
        btnSeleccionarLogo.addActionListener(this::btnSeleccionarLogoActionPerformed);

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNombre)
                    .addComponent(lblTitulo)
                    .addComponent(lblDescripcion)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCiudad)
                    .addComponent(lblFundacion)
                    .addComponent(spnFundacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 109, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblLogo)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnSeleccionarLogo, javax.swing.GroupLayout.DEFAULT_SIZE, 156, Short.MAX_VALUE)
                            .addComponent(lblVistaLogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(48, 48, 48))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCancelar)
                .addGap(18, 18, 18)
                .addComponent(btnGuardar)
                .addGap(17, 17, 17))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblDescripcion)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNombre)
                    .addComponent(lblLogo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(19, 19, 19)
                        .addComponent(lblCiudad)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblFundacion)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spnFundacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(lblVistaLogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSeleccionarLogo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar)
                    .addComponent(btnCancelar))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        guardarEquipo();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnSeleccionarLogoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSeleccionarLogoActionPerformed
        // TODO add your handling code here:
        seleccionarLogo();
    }//GEN-LAST:event_btnSeleccionarLogoActionPerformed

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
                DialogoEquipo dialog = new DialogoEquipo(null, null);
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
    private javax.swing.JButton btnSeleccionarLogo;
    private javax.swing.JLabel lblCiudad;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblFundacion;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblVistaLogo;
    private javax.swing.JSpinner spnFundacion;
    private javax.swing.JTextField txtCiudad;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
