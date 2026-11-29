/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main;

import controller.*;

/**
 *
 * @author aaron
 */
public class Principal 
{

    public static void main(String[] args) {
//        ControladorJuegoPlataformas c = new ControladorJuegoPlataformas();
//        
//        c.iniciar();


        ControladorCompetencia c2 = new ControladorCompetencia();
        ControladorMenu menu = new ControladorMenu();
        //c2.iniciar();
        menu.iniciar();
        
    }
}
