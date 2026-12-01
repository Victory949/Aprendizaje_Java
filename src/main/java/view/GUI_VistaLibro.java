/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author ggame
 */
public class GUI_VistaLibro extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GUI_VistaLibro.class.getName());

    /**
     * Creates new form GUI_VistaLibro
     */
    public GUI_VistaLibro() {
        initComponents();

        pnlCentro.removeAll();
        pnlCentro.setLayout(new java.awt.CardLayout());
        pnlCentro.add(pnlLeccion, "LECCION");
        pnlCentro.add(pnlActividad, "ACTIVIDAD");
        pnlOpciones.setLayout(new javax.swing.BoxLayout(pnlOpciones, javax.swing.BoxLayout.Y_AXIS));

        // Mantener la navegación por delante
        getContentPane().setComponentZOrder(pnlNavegacion, 0);
        pnlNavegacion.setVisible(true);

        getContentPane().setLayout(new java.awt.BorderLayout());

        getContentPane().add(pnlCentro, java.awt.BorderLayout.CENTER);

        getContentPane().add(pnlNavegacion, java.awt.BorderLayout.SOUTH);

        pnlNavegacion.setLayout(
                new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10)
        );

        pnlNavegacion.setPreferredSize(
                new java.awt.Dimension(820, 80)
        );

        pack();
        setLocationRelativeTo(null);

        pnlNavegacion.setLayout(
                new java.awt.GridLayout(1, 3, 10, 0)
                );
    }

    private javax.swing.ButtonGroup grupo = new javax.swing.ButtonGroup();

    public void mostrarPantalla(String nombre) {
        ((java.awt.CardLayout) pnlCentro.getLayout()).show(pnlCentro, nombre);

    }

    public void mostrarActividad(String cabecera, String tipo, String enunciado, String[] opciones) {

        txtRetro.setText("");
        txtRetro.setBackground(java.awt.Color.WHITE);
        btnComprobar.setEnabled(true);
        txtRespuesta.setEnabled(true);

        lblEncabezado.setText(cabecera + " . " + tipo);
        txtEnunciado.setText(enunciado);
        txtEnunciado.setCaretPosition(0);

        pnlOpciones.removeAll();
        grupo = new javax.swing.ButtonGroup();
        for (String texto : opciones) {
            javax.swing.JRadioButton rb = new javax.swing.JRadioButton(texto);
            grupo.add(rb);
            pnlOpciones.add(rb);
        }

        txtRespuesta.setText("");
        txtRespuesta.setVisible(opciones.length == 0);
        pnlOpciones.revalidate();
        pnlOpciones.repaint();

        mostrarPantalla("ACTIVIDAD");

    }

    public void mostrarLecciones(String titulo, String objetivo, String explicacion, String ejemplo) {
        lblTitulo.setText(titulo);
        txtObjetivo.setText(objetivo);
        txtExplicacion.setText(explicacion);
        txtEjemplo.setText(ejemplo);

    }

    public void mostrarMensaje(String texto) {
        JOptionPane.showMessageDialog(null, texto);
    }

    public void setNavegacion(boolean anterior, boolean siguiente) {
        btnAnterior.setEnabled(anterior);
        btnSiguiente.setEnabled(siguiente);
    }

    public String getRespuesta() {
        if (txtRespuesta.isVisible()) {
            return txtRespuesta.getText();

        }
        for (java.util.Enumeration<javax.swing.AbstractButton> en = grupo.getElements(); en.hasMoreElements();) {
            javax.swing.AbstractButton b = en.nextElement();
            if (b.isSelected()) {
                return b.getText();
            }
        }
        return null;
    }

    public void mostrarRespuestaDada(String respuesta) {
        if (txtRespuesta.isVisible()) {
            txtRespuesta.setText(respuesta);
            return;
        }

        for (java.util.Enumeration<javax.swing.AbstractButton> en = grupo.getElements(); en.hasMoreElements();) {
            javax.swing.AbstractButton b = en.nextElement();
            if (b.getText().equals(respuesta)) {
                b.setSelected(true);
            }
        }
    }

    public void mostrarRetroalimentacion(boolean correcta, String texto) {
        txtRetro.setText(texto);
        txtRetro.setCaretPosition(0);
        txtRetro.setBackground(correcta ? new java.awt.Color(226, 245, 238)
                : new java.awt.Color(252, 232, 231));
    }

    public void bloqueo() {
        btnComprobar.setEnabled(false);
        txtRespuesta.setEnabled(false);
        for (java.awt.Component c : pnlOpciones.getComponents()) {
            c.setEnabled(false);
        }

    }

    public void actualizarContadores(int aciertos, int errores) {
        lblContadores.setText("Aciertos: " + aciertos + " Errores: " + errores);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlCentro = new javax.swing.JPanel();
        pnlLeccion = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtEjemplo = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtExplicacion = new javax.swing.JTextArea();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtObjetivo = new javax.swing.JTextArea();
        btnComprobar = new javax.swing.JButton();
        pnlActividad = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtEnunciado = new javax.swing.JTextArea();
        lblEncabezado = new javax.swing.JLabel();
        pnlOpciones = new javax.swing.JPanel();
        lblContadores = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        txtRetro = new javax.swing.JTextArea();
        txtRespuesta = new javax.swing.JTextField();
        pnlNavegacion = new javax.swing.JPanel();
        btnAnterior = new javax.swing.JButton();
        btnMenu = new javax.swing.JButton();
        btnSiguiente = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        pnlCentro.setBackground(new java.awt.Color(4, 27, 50));
        pnlCentro.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlLeccion.setBackground(new java.awt.Color(8, 28, 51));

        lblTitulo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/lblTitulo.png"))); // NOI18N

        txtEjemplo.setBackground(new java.awt.Color(40, 84, 107));
        txtEjemplo.setColumns(20);
        txtEjemplo.setForeground(new java.awt.Color(255, 255, 255));
        txtEjemplo.setRows(5);
        jScrollPane3.setViewportView(txtEjemplo);

        jScrollPane2.setBackground(new java.awt.Color(39, 84, 107));

        txtExplicacion.setBackground(new java.awt.Color(40, 84, 107));
        txtExplicacion.setColumns(20);
        txtExplicacion.setForeground(new java.awt.Color(255, 255, 255));
        txtExplicacion.setRows(5);
        jScrollPane2.setViewportView(txtExplicacion);

        jScrollPane1.setBackground(new java.awt.Color(40, 84, 107));

        txtObjetivo.setBackground(new java.awt.Color(40, 84, 107));
        txtObjetivo.setColumns(20);
        txtObjetivo.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo.setRows(5);

        btnComprobar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/btnComprobar.png"))); // NOI18N
        btnComprobar.setBorderPainted(false);
        btnComprobar.setContentAreaFilled(false);
        btnComprobar.setFocusPainted(false);
        btnComprobar.setFocusable(false);
        btnComprobar.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/btnComprobar_seleccionado.png"))); // NOI18N
        btnComprobar.addActionListener(this::btnComprobarActionPerformed);

        javax.swing.GroupLayout pnlLeccionLayout = new javax.swing.GroupLayout(pnlLeccion);
        pnlLeccion.setLayout(pnlLeccionLayout);
        pnlLeccionLayout.setHorizontalGroup(
            pnlLeccionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLeccionLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlLeccionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 801, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlLeccionLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 595, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, 799, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlLeccionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 799, Short.MAX_VALUE)
                        .addComponent(jScrollPane1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlLeccionLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnComprobar, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );
        pnlLeccionLayout.setVerticalGroup(
            pnlLeccionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLeccionLayout.createSequentialGroup()
                .addGap(79, 79, 79)
                .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnComprobar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );

        pnlCentro.add(pnlLeccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 830, 810));

        pnlActividad.setBackground(new java.awt.Color(8, 28, 51));
        pnlActividad.setMinimumSize(new java.awt.Dimension(810, 640));
        pnlActividad.setPreferredSize(new java.awt.Dimension(810, 800));
        pnlActividad.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane4.setBackground(new java.awt.Color(40, 84, 107));

        txtEnunciado.setBackground(new java.awt.Color(40, 84, 107));
        txtEnunciado.setColumns(20);
        txtEnunciado.setRows(5);
        jScrollPane4.setViewportView(txtEnunciado);

        pnlActividad.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 760, 140));

        lblEncabezado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/lblEncabezado.png"))); // NOI18N
        pnlActividad.add(lblEncabezado, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        pnlOpciones.setBackground(new java.awt.Color(63, 95, 111));

        javax.swing.GroupLayout pnlOpcionesLayout = new javax.swing.GroupLayout(pnlOpciones);
        pnlOpciones.setLayout(pnlOpcionesLayout);
        pnlOpcionesLayout.setHorizontalGroup(
            pnlOpcionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 760, Short.MAX_VALUE)
        );
        pnlOpcionesLayout.setVerticalGroup(
            pnlOpcionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 60, Short.MAX_VALUE)
        );

        pnlActividad.add(pnlOpciones, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 760, 60));

        lblContadores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/lblContadores.png"))); // NOI18N
        lblContadores.setFocusable(false);
        lblContadores.setRequestFocusEnabled(false);
        lblContadores.setVerifyInputWhenFocusTarget(false);
        pnlActividad.add(lblContadores, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 890, 572, 64));

        txtRetro.setEditable(false);
        txtRetro.setColumns(20);
        txtRetro.setRows(5);
        jScrollPane5.setViewportView(txtRetro);

        pnlActividad.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 760, 120));

        txtRespuesta.setBackground(new java.awt.Color(40, 84, 107));
        txtRespuesta.addActionListener(this::txtRespuestaActionPerformed);
        pnlActividad.add(txtRespuesta, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 760, 60));

        pnlCentro.add(pnlActividad, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 820, -1));

        getContentPane().add(pnlCentro, java.awt.BorderLayout.CENTER);

        pnlNavegacion.setBackground(new java.awt.Color(8, 28, 51));
        pnlNavegacion.setLayout(new java.awt.GridLayout());

        btnAnterior.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/btnAnterior.png"))); // NOI18N
        btnAnterior.setBorderPainted(false);
        btnAnterior.setContentAreaFilled(false);
        btnAnterior.setFocusPainted(false);
        btnAnterior.setFocusable(false);
        btnAnterior.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/btnAnterior_seleccionado.png"))); // NOI18N
        btnAnterior.addActionListener(this::btnAnteriorActionPerformed);
        pnlNavegacion.add(btnAnterior);

        btnMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/btnMenu.png"))); // NOI18N
        btnMenu.setBorderPainted(false);
        btnMenu.setContentAreaFilled(false);
        btnMenu.setFocusPainted(false);
        btnMenu.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/btnMenu_seleccionado.png"))); // NOI18N
        btnMenu.addActionListener(this::btnMenuActionPerformed);
        pnlNavegacion.add(btnMenu);

        btnSiguiente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/btnSiguiente.png"))); // NOI18N
        btnSiguiente.setBorderPainted(false);
        btnSiguiente.setContentAreaFilled(false);
        btnSiguiente.setFocusPainted(false);
        btnSiguiente.setFocusable(false);
        btnSiguiente.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/btnSiguiente_seleccionado.png"))); // NOI18N
        btnSiguiente.addActionListener(this::btnSiguienteActionPerformed);
        pnlNavegacion.add(btnSiguiente);

        getContentPane().add(pnlNavegacion, java.awt.BorderLayout.PAGE_START);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void txtRespuestaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRespuestaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRespuestaActionPerformed

    private void btnSiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiguienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSiguienteActionPerformed

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnMenuActionPerformed

    private void btnComprobarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnComprobarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnComprobarActionPerformed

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new GUI_VistaLibro().setVisible(true));
    }

    public void addLibroListener(ActionListener listener) {
        btnSiguiente.setActionCommand("SIGUIENTE");
        btnAnterior.setActionCommand("ANTERIOR");
        btnMenu.setActionCommand("MENU");
        btnComprobar.setActionCommand("COMPROBAR");

        btnSiguiente.addActionListener(listener);
        btnAnterior.addActionListener(listener);
        btnMenu.addActionListener(listener);
        btnComprobar.addActionListener(listener);

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnComprobar;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JLabel lblContadores;
    private javax.swing.JLabel lblEncabezado;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel pnlActividad;
    private javax.swing.JPanel pnlCentro;
    private javax.swing.JPanel pnlLeccion;
    private javax.swing.JPanel pnlNavegacion;
    private javax.swing.JPanel pnlOpciones;
    private javax.swing.JTextArea txtEjemplo;
    private javax.swing.JTextArea txtEnunciado;
    private javax.swing.JTextArea txtExplicacion;
    private javax.swing.JTextArea txtObjetivo;
    private javax.swing.JTextField txtRespuesta;
    private javax.swing.JTextArea txtRetro;
    // End of variables declaration//GEN-END:variables
}
