/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import view.*;

/**
 *
 * @author ggame
 */
public class ControladorMenu implements ActionListener {

    private GUI_VistaMenu vMenu = new GUI_VistaMenu();
    private ControladorLibro libro;
    private ControladorCompetencia cc;
    private ControladorJuegoPlataformas cjp;
    private ControladorSimulador cs;

    public ControladorMenu() {
        libro = new ControladorLibro(this);
        cc = new ControladorCompetencia(this);
        cjp = new ControladorJuegoPlataformas(this);
        vMenu.addMenuListener(this);
        cs = new ControladorSimulador(this);
    }

    public void iniciar() {
        vMenu.setLocationRelativeTo(null);
        vMenu.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        switch (e.getActionCommand()) {
            case "INICIAR":
                vMenu.setVisible(false);
                libro.abrir();
                break;

            case "SALIR":
                System.exit(0);
                break;
            case "MULTIJUGADOR":
                vMenu.setVisible(false);
                cc.iniciar();
                break;
            case "PLATAFORMAS":
                vMenu.setVisible(false);
                cjp.iniciar();
                break;

            case "ACTIVIDADES":
                vMenu.setVisible(false);
                libro.abrirActividades();
                break;

            case "RESULTADOS":
                vMenu.setVisible(false);
                libro.abrirResultados();
                break;

            case "SIMULADOR":                       // en el switch
                vMenu.setVisible(false);
                cs.iniciar();
                break;

        }
    }

    public void mostrarMenu() {
        vMenu.setLocationRelativeTo(null);
        vMenu.setVisible(true);
    }

}
