/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import view.GUI_VistaMenu;

/**
 *
 * @author ggame
 */
public class ControladorMenu implements ActionListener{
    
    private GUI_VistaMenu vMenu = new GUI_VistaMenu();
    private ControladorLibro libro;
    
    public ControladorMenu()
    {
        libro = new ControladorLibro(this);
        vMenu.addMenuListener(this);
    }
    
    public void iniciar()
    {
        vMenu.setLocationRelativeTo(null);
        vMenu.setVisible(true);
    }
    
    
    @Override
    public void actionPerformed(ActionEvent e) {
        
        switch(e.getActionCommand())
        {
            case "INICIAR":
                vMenu.setVisible(false);
                libro.abrir();
                break;
                
            case "SALIR":
                libro.cerrar();
                vMenu.dispose();
                break;
                
        }
    }
    
    public void mostrarMenu()
    {
        vMenu.setVisible(true);
    }
    
}
