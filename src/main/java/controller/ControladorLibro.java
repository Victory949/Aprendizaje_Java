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

/**
 *
 * @author ggame
 */
public class ControladorLibro  implements ActionListener{
    private ControladorMenu menu;
    private GUI_VistaLibro vLibro = new GUI_VistaLibro();
    
    
    public ControladorLibro(ControladorMenu menu)
    {
        this.menu = menu;
        //reloj.setActionCommand("TICK");
        //animacion.setActionCommand("PASO");
        vLibro.addLibroListener(this);
        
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
                break;
        }
        
        
    }
    
    
    
    
    
    
    
    
    
    
}
