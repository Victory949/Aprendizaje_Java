/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.event.ActionListener;
import view.GUI_VistaLibro;
import view.GUI_VistaMenu;
import controller.ControladorMenu;
import java.awt.event.ActionEvent;
import model.*;

/**
 *
 * @author ggame
 */
public class ControladorLibro  implements ActionListener{
    private Libro libro = new Contenido().crearLibro();
    private ResultadosEjercicios resultados;
    private String[][] respuestasDadas;
    private int intento = 1;
    
    
    
    private ControladorMenu menu;
    private GUI_VistaLibro vLibro = new GUI_VistaLibro();
    
    
    public ControladorLibro(ControladorMenu menu)
    {
        this.menu = menu;
        //reloj.setActionCommand("TICK");
        //animacion.setActionCommand("PASO");
        crearResultados();
        vLibro.addLibroListener(this);
        
    }
    
    private void crearResultados()
    {
        int max = 0;
        for (int i = 0; i < libro.totalLecciones(); i++)
        {
            max = Math.max(max, libro.getLeccion(i).totalEjercicios());
            
        }
        resultados = new ResultadosEjercicios(libro.totalLecciones(), max);
        respuestasDadas = new String[libro.totalLecciones()][max];
    }
    
    public void abrir()
    {
        vLibro.setLocationRelativeTo(null);
        vLibro.setVisible(true);
    }
    
    public void cerrar()
    {
        vLibro.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        
        switch(e.getActionCommand())
        {
            case "MENU":
                vLibro.setVisible(false);
                menu.mostrarMenu();
                        System.out.println("Capítulos: " + libro.totalLecciones());        // 3
                        System.out.println("Ejercicios: " + libro.totalEjerciciosLibro()); // 15
                break;
                
            
        }
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
}
