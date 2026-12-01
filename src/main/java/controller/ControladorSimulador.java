/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.ResultadosSimulador;
import model.Simulador;
import view.GUI_VistaSimulador;

/**
 *
 * @author ggame
 */
public class ControladorSimulador implements ActionListener {
    private Simulador sim = new Simulador();
    private GUI_VistaSimulador vista = new GUI_VistaSimulador();
    private ControladorMenu menu;

    public ControladorSimulador(ControladorMenu menu) {
        this.menu = menu;
        vista.cargarTipos(sim.getSimuladores());
        vista.addSimuladorListener(this);
    }

    public void iniciar() {
        vista.mostrarCodigo(sim.getCodigo(vista.getTipo(), "?"));
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "TIPO":
                vista.mostrarCodigo(sim.getCodigo(vista.getTipo(), "?"));
                break;
            case "SIMULAR":
                simular();
                break;
            case "MENU":
                vista.setVisible(false);
                menu.mostrarMenu();
                break;
        }
    }

    private void simular() {
        int valor;
        try {
            valor = Integer.parseInt(vista.getValor());
        } catch (NumberFormatException ex) {
            vista.mostrarMensaje("Escriba un número entero");
            return;
        }
        int tipo = vista.getTipo();
        vista.mostrarCodigo(sim.getCodigo(tipo, String.valueOf(valor)));
        ResultadosSimulador r = sim.simular(tipo, valor);
        vista.resaltarLineas(r.getCantLineas());
        vista.mostrarResultado(r.getSalida(), r.getExplicacion());
    }
}
