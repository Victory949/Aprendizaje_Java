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
        pnlCentro.add(pnlCapitulos, "CAPITULOS");
        pnlCentro.add(pnlResultados1, "RESULTADOS");
                // Reacomodar el panel de actividades para que todo quepa en el área visible
        pnlActividad.setLayout(null);
        lblEncabezado.setBounds(30, 15,
                lblEncabezado.getPreferredSize().width, lblEncabezado.getPreferredSize().height);
        jScrollPane4.setBounds(20, 60, 760, 90);      // enunciado
        pnlOpciones.setBounds(20, 160, 760, 100);
        txtRespuesta.setBounds(20, 270, 760, 40);
        jScrollPane5.setBounds(20, 320, 760, 70);     // txtRetro
        btnComprobar.setBounds(610, 400,
                btnComprobar.getPreferredSize().width, btnComprobar.getPreferredSize().height);
                lblContadores.setForeground(java.awt.Color.WHITE);
        lblContadores.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        lblContadores.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblContadores.setVerticalTextPosition(javax.swing.SwingConstants.CENTER);
        lblContadores.setBounds(20, 403, 440, 35);
        pnlActividad.setPreferredSize(new java.awt.Dimension(820, 500));
        pnlOpciones.setLayout(new javax.swing.BoxLayout(pnlOpciones, javax.swing.BoxLayout.Y_AXIS));

        // Mantener la navegación por delante
        //getContentPane().setComponentZOrder(pnlNavegacion, 0);
        //pnlNavegacion.setVisible(true);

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

        setSize(840, 621);
        setLocationRelativeTo(null);
        setResizable(false);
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
    
        public void mostrarResultados(String titulo, String[][] filas, int respondidas,
                                  int aciertos, int errores, int porcentaje, int intento)
    {
        lblResTitulo.setText(titulo + "  (intento " + intento + ")");
        lblRespondidas.setText("Total respondido: " + respondidas);
        lblAciertos.setText("Aciertos: " + aciertos);
        lblErrores.setText("Errores: " + errores);
        lblPorcentaje.setText("Desempeño: " + porcentaje + "%");

        String[] columnas = {"Capítulo", "Respondidas", "Aciertos", "Errores", "Desempeño"};
        tblResultados.setModel(new javax.swing.table.DefaultTableModel(filas, columnas)
        {
            @Override
            public boolean isCellEditable(int fila, int columna)
            {
                return false;
            }
        });
        mostrarPantalla("RESULTADOS");
    }

    public boolean confirmar(String texto)
    {
        return JOptionPane.showConfirmDialog(this, texto, "Confirmar",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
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
    
        public void mostrarCapitulos(String[] titulos, String[] objetivos, String[] progreso)
    {
        javax.swing.JButton[] botones = {btnCapitulo1, btnCapitulo2, btnCapitulo3};
        javax.swing.JLabel[] detalles = {lblDetalle1, lblDetalle2, lblDetalle3};
        for (int i = 0; i < botones.length; i++)
        {
            boolean existe = i < titulos.length;
            botones[i].setVisible(existe);
            detalles[i].setVisible(existe);
            if (existe)
            {
                detalles[i].setText("<html>" + titulos[i] + "<br>" + objetivos[i]
                        + "<br><b>" + progreso[i] + "</b></html>");
            }
        }
        mostrarPantalla("CAPITULOS");
    }

    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlResultados1 = new javax.swing.JPanel();
        lblResTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblResultados = new javax.swing.JTable();
        lblRespondidas = new javax.swing.JLabel();
        lblAciertos = new javax.swing.JLabel();
        lblErrores = new javax.swing.JLabel();
        lblPorcentaje = new javax.swing.JLabel();
        btnVolverCapitulos = new javax.swing.JButton();
        btnNuevoIntento1 = new javax.swing.JButton();
        pnlCentro = new javax.swing.JPanel();
        pnlLeccion = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtEjemplo = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtExplicacion = new javax.swing.JTextArea();
        txtObjetivo = new javax.swing.JTextArea();
        pnlActividad = new javax.swing.JPanel();
        btnComprobar = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtEnunciado = new javax.swing.JTextArea();
        lblEncabezado = new javax.swing.JLabel();
        pnlOpciones = new javax.swing.JPanel();
        lblContadores = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        txtRetro = new javax.swing.JTextArea();
        txtRespuesta = new javax.swing.JTextField();
        pnlCapitulos = new javax.swing.JPanel();
        btnCapitulo1 = new javax.swing.JButton();
        btnCapitulo2 = new javax.swing.JButton();
        btnCapitulo3 = new javax.swing.JButton();
        lblTituloCap = new javax.swing.JLabel();
        lblDetalle1 = new javax.swing.JLabel();
        lblDetalle2 = new javax.swing.JLabel();
        lblDetalle3 = new javax.swing.JLabel();
        pnlNavegacion = new javax.swing.JPanel();
        btnAnterior = new javax.swing.JButton();
        btnMenu = new javax.swing.JButton();
        btnSiguiente = new javax.swing.JButton();

        pnlResultados1.setBackground(new java.awt.Color(8, 28, 51));

        lblResTitulo.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblResTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblResTitulo.setText("ResTitulo");

        tblResultados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        jScrollPane1.setViewportView(tblResultados);

        lblRespondidas.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblRespondidas.setForeground(new java.awt.Color(255, 255, 255));
        lblRespondidas.setText("Respondidas");

        lblAciertos.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAciertos.setForeground(new java.awt.Color(255, 255, 255));
        lblAciertos.setText("Aciertos");

        lblErrores.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblErrores.setForeground(new java.awt.Color(255, 255, 255));
        lblErrores.setText("Errores");

        lblPorcentaje.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblPorcentaje.setForeground(new java.awt.Color(255, 255, 255));
        lblPorcentaje.setText("Porcentaje");

        btnVolverCapitulos.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnVolverCapitulos.setText("Capitulos");

        btnNuevoIntento1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnNuevoIntento1.setText("Nuevo Intento");

        javax.swing.GroupLayout pnlResultados1Layout = new javax.swing.GroupLayout(pnlResultados1);
        pnlResultados1.setLayout(pnlResultados1Layout);
        pnlResultados1Layout.setHorizontalGroup(
            pnlResultados1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlResultados1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(pnlResultados1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblResTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlResultados1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(pnlResultados1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 749, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlResultados1Layout.createSequentialGroup()
                                .addGroup(pnlResultados1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(pnlResultados1Layout.createSequentialGroup()
                                        .addComponent(lblErrores, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lblPorcentaje, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pnlResultados1Layout.createSequentialGroup()
                                        .addComponent(lblRespondidas, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(111, 111, 111)
                                        .addComponent(lblAciertos, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnVolverCapitulos, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(15, 15, 15)))))
                .addContainerGap(25, Short.MAX_VALUE))
            .addGroup(pnlResultados1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlResultados1Layout.createSequentialGroup()
                    .addContainerGap(596, Short.MAX_VALUE)
                    .addComponent(btnNuevoIntento1, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(40, 40, 40)))
        );
        pnlResultados1Layout.setVerticalGroup(
            pnlResultados1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlResultados1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblResTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addGroup(pnlResultados1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRespondidas)
                    .addComponent(lblAciertos))
                .addGroup(pnlResultados1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlResultados1Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(pnlResultados1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPorcentaje)
                            .addComponent(lblErrores)))
                    .addGroup(pnlResultados1Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(btnVolverCapitulos, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(316, Short.MAX_VALUE))
            .addGroup(pnlResultados1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(pnlResultados1Layout.createSequentialGroup()
                    .addGap(286, 286, 286)
                    .addComponent(btnNuevoIntento1, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(383, Short.MAX_VALUE)))
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        pnlCentro.setBackground(new java.awt.Color(4, 27, 50));
        pnlCentro.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlLeccion.setBackground(new java.awt.Color(8, 28, 51));

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/lblTitulo.png"))); // NOI18N

        jScrollPane3.setForeground(new java.awt.Color(255, 255, 255));

        txtEjemplo.setBackground(new java.awt.Color(40, 84, 107));
        txtEjemplo.setColumns(20);
        txtEjemplo.setForeground(new java.awt.Color(255, 255, 255));
        txtEjemplo.setRows(5);
        jScrollPane3.setViewportView(txtEjemplo);

        jScrollPane2.setBackground(new java.awt.Color(39, 84, 107));
        jScrollPane2.setForeground(new java.awt.Color(255, 255, 255));

        txtExplicacion.setBackground(new java.awt.Color(40, 84, 107));
        txtExplicacion.setColumns(20);
        txtExplicacion.setForeground(new java.awt.Color(255, 255, 255));
        txtExplicacion.setRows(5);
        jScrollPane2.setViewportView(txtExplicacion);

        txtObjetivo.setBackground(new java.awt.Color(40, 84, 107));
        txtObjetivo.setColumns(20);
        txtObjetivo.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        txtObjetivo.setForeground(new java.awt.Color(255, 255, 255));
        txtObjetivo.setRows(5);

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
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 799, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlLeccionLayout.setVerticalGroup(
            pnlLeccionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLeccionLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(69, 69, 69)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtObjetivo, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(359, Short.MAX_VALUE))
        );

        pnlCentro.add(pnlLeccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -10, 830, 810));

        pnlActividad.setBackground(new java.awt.Color(8, 28, 51));
        pnlActividad.setMinimumSize(new java.awt.Dimension(810, 640));
        pnlActividad.setPreferredSize(new java.awt.Dimension(810, 800));
        pnlActividad.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnComprobar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/btnComprobar.png"))); // NOI18N
        btnComprobar.setBorderPainted(false);
        btnComprobar.setContentAreaFilled(false);
        btnComprobar.setFocusPainted(false);
        btnComprobar.setFocusable(false);
        btnComprobar.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/btnComprobar_seleccionado.png"))); // NOI18N
        btnComprobar.addActionListener(this::btnComprobarActionPerformed);
        pnlActividad.add(btnComprobar, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 500, -1, -1));

        jScrollPane4.setBackground(new java.awt.Color(40, 84, 107));

        txtEnunciado.setBackground(new java.awt.Color(40, 84, 107));
        txtEnunciado.setColumns(20);
        txtEnunciado.setForeground(new java.awt.Color(255, 255, 255));
        txtEnunciado.setRows(5);
        jScrollPane4.setViewportView(txtEnunciado);

        pnlActividad.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 760, 90));

        lblEncabezado.setForeground(new java.awt.Color(255, 255, 255));
        lblEncabezado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/lblEncabezado.png"))); // NOI18N
        pnlActividad.add(lblEncabezado, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        pnlOpciones.setBackground(new java.awt.Color(63, 95, 111));
        pnlOpciones.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout pnlOpcionesLayout = new javax.swing.GroupLayout(pnlOpciones);
        pnlOpciones.setLayout(pnlOpcionesLayout);
        pnlOpcionesLayout.setHorizontalGroup(
            pnlOpcionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 760, Short.MAX_VALUE)
        );
        pnlOpcionesLayout.setVerticalGroup(
            pnlOpcionesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 110, Short.MAX_VALUE)
        );

        pnlActividad.add(pnlOpciones, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 200, 760, 110));

        lblContadores.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/lblContadores.png"))); // NOI18N
        lblContadores.setFocusable(false);
        lblContadores.setRequestFocusEnabled(false);
        lblContadores.setVerifyInputWhenFocusTarget(false);
        pnlActividad.add(lblContadores, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 890, 572, 64));

        txtRetro.setEditable(false);
        txtRetro.setColumns(20);
        txtRetro.setRows(5);
        jScrollPane5.setViewportView(txtRetro);

        pnlActividad.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 430, 760, 50));

        txtRespuesta.setBackground(new java.awt.Color(40, 84, 107));
        txtRespuesta.setForeground(new java.awt.Color(255, 255, 255));
        txtRespuesta.addActionListener(this::txtRespuestaActionPerformed);
        pnlActividad.add(txtRespuesta, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, 760, 60));

        pnlCentro.add(pnlActividad, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 820, -1));

        getContentPane().add(pnlCentro, java.awt.BorderLayout.CENTER);

        pnlCapitulos.setBackground(new java.awt.Color(8, 28, 51));

        btnCapitulo1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/capitulo1.png"))); // NOI18N
        btnCapitulo1.setBorderPainted(false);
        btnCapitulo1.setContentAreaFilled(false);
        btnCapitulo1.setFocusPainted(false);
        btnCapitulo1.setFocusable(false);

        btnCapitulo2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/capitulo2.png"))); // NOI18N
        btnCapitulo2.setText("Capitulo 2 ");
        btnCapitulo2.setBorderPainted(false);
        btnCapitulo2.setContentAreaFilled(false);
        btnCapitulo2.setFocusPainted(false);
        btnCapitulo2.setFocusable(false);
        btnCapitulo2.addActionListener(this::btnCapitulo2ActionPerformed);

        btnCapitulo3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/GUI_VistaLibro/capitulo3.png"))); // NOI18N
        btnCapitulo3.setBorderPainted(false);
        btnCapitulo3.setContentAreaFilled(false);
        btnCapitulo3.setFocusPainted(false);
        btnCapitulo3.setFocusable(false);

        lblTituloCap.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblTituloCap.setForeground(new java.awt.Color(255, 255, 255));
        lblTituloCap.setText("Capítulos ");

        lblDetalle1.setForeground(new java.awt.Color(255, 255, 255));
        lblDetalle1.setText("Detalle1");

        lblDetalle2.setForeground(new java.awt.Color(255, 255, 255));
        lblDetalle2.setText("Detalle2");

        lblDetalle3.setForeground(new java.awt.Color(255, 255, 255));
        lblDetalle3.setText("Detalle3");

        javax.swing.GroupLayout pnlCapitulosLayout = new javax.swing.GroupLayout(pnlCapitulos);
        pnlCapitulos.setLayout(pnlCapitulosLayout);
        pnlCapitulosLayout.setHorizontalGroup(
            pnlCapitulosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCapitulosLayout.createSequentialGroup()
                .addGroup(pnlCapitulosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlCapitulosLayout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(btnCapitulo1)
                        .addGap(83, 83, 83)
                        .addGroup(pnlCapitulosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTituloCap, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlCapitulosLayout.createSequentialGroup()
                                .addComponent(btnCapitulo2, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(50, 50, 50)
                                .addComponent(btnCapitulo3, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(pnlCapitulosLayout.createSequentialGroup()
                        .addGap(75, 75, 75)
                        .addComponent(lblDetalle1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(137, 137, 137)
                        .addComponent(lblDetalle2, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(125, 125, 125)
                        .addComponent(lblDetalle3, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlCapitulosLayout.setVerticalGroup(
            pnlCapitulosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCapitulosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTituloCap)
                .addGap(85, 85, 85)
                .addGroup(pnlCapitulosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCapitulo1)
                    .addComponent(btnCapitulo2)
                    .addComponent(btnCapitulo3, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlCapitulosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDetalle1)
                    .addComponent(lblDetalle2)
                    .addComponent(lblDetalle3))
                .addContainerGap(76, Short.MAX_VALUE))
        );

        getContentPane().add(pnlCapitulos, java.awt.BorderLayout.PAGE_END);

        pnlNavegacion.setBackground(new java.awt.Color(8, 28, 51));
        pnlNavegacion.setLayout(new java.awt.GridLayout(1, 0));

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

    private void btnCapitulo2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCapitulo2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCapitulo2ActionPerformed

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
        btnCapitulo1.setActionCommand("CAP_0");
        btnCapitulo2.setActionCommand("CAP_1");
        btnCapitulo3.setActionCommand("CAP_2");
        btnVolverCapitulos.setActionCommand("NUEVO_INTENTO");
        btnVolverCapitulos.setActionCommand("CAPITULOS");

        btnSiguiente.addActionListener(listener);
        btnAnterior.addActionListener(listener);
        btnMenu.addActionListener(listener);
        btnComprobar.addActionListener(listener);
        btnCapitulo1.addActionListener(listener);
        btnCapitulo2.addActionListener(listener);
        btnCapitulo3.addActionListener(listener);
        btnVolverCapitulos.addActionListener(listener);
        btnVolverCapitulos.addActionListener(listener);
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnCapitulo1;
    private javax.swing.JButton btnCapitulo2;
    private javax.swing.JButton btnCapitulo3;
    private javax.swing.JButton btnComprobar;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnNuevoIntento1;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.JButton btnVolverCapitulos;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JLabel lblAciertos;
    private javax.swing.JLabel lblContadores;
    private javax.swing.JLabel lblDetalle1;
    private javax.swing.JLabel lblDetalle2;
    private javax.swing.JLabel lblDetalle3;
    private javax.swing.JLabel lblEncabezado;
    private javax.swing.JLabel lblErrores;
    private javax.swing.JLabel lblPorcentaje;
    private javax.swing.JLabel lblResTitulo;
    private javax.swing.JLabel lblRespondidas;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTituloCap;
    private javax.swing.JPanel pnlActividad;
    private javax.swing.JPanel pnlCapitulos;
    private javax.swing.JPanel pnlCentro;
    private javax.swing.JPanel pnlLeccion;
    private javax.swing.JPanel pnlNavegacion;
    private javax.swing.JPanel pnlOpciones;
    private javax.swing.JPanel pnlResultados1;
    private javax.swing.JTable tblResultados;
    private javax.swing.JTextArea txtEjemplo;
    private javax.swing.JTextArea txtEnunciado;
    private javax.swing.JTextArea txtExplicacion;
    private javax.swing.JTextArea txtObjetivo;
    private javax.swing.JTextField txtRespuesta;
    private javax.swing.JTextArea txtRetro;
    // End of variables declaration//GEN-END:variables
}
