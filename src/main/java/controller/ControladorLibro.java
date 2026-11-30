/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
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
    private int LECCION =0;
    private int ACTIVIDAD = 1;
    private int RES_CAP = 2;
    private int RES_TOTAL = 3;
    private int intento = 1;
    
    
    
    private ControladorMenu menu;
    private GUI_VistaLibro vLibro = new GUI_VistaLibro();
    
    
    public ControladorLibro(ControladorMenu menu)
    {
        this.menu = menu;
        //reloj.setActionCommand("TICK");
        //animacion.setActionCommand("PASO");
        crearResultados();
        construirPaginas();
        vLibro.addLibroListener(this);
        
    }
    
    private class Pagina
    {
        int tipo, cap, act;

        public Pagina(int tipo, int cap, int act) {
            this.tipo = tipo;
            this.cap = cap;
            this.act = act;
        }
        
        
    }
    
    private ArrayList<Pagina> paginas = new ArrayList<>();
    private int indice = 0;
    
    

    @Override
    public void actionPerformed(ActionEvent e) {
        
        switch(e.getActionCommand())
        {
            case "MENU":
                vLibro.setVisible(false);
                menu.mostrarMenu();
                        
                break;
                
            case "SIGUIENTE":
                irAPagina(indice + 1);
                break;
                
            case "ANTERIOR":
                irAPagina(indice - 1);
                break;
                
            
        }
        
        
    }
    
    private void crearResultados()// metodo para crear resultados, es provicional
    {
        int max = 0;
        for (int i = 0; i < libro.totalLecciones(); i++)
        {
            max = Math.max(max, libro.getLeccion(i).totalEjercicios());
            
        }
        resultados = new ResultadosEjercicios(libro.totalLecciones(), max);
        respuestasDadas = new String[libro.totalLecciones()][max];
    }
    
    private void construirPaginas()
    {
        for (int i = 0; i < libro.totalLecciones(); i++)
        {
            paginas.add(new Pagina(LECCION, i, 0));
            for (int j = 0; j < libro.getLeccion(i).totalEjercicios(); j++)
            {
                paginas.add(new Pagina(ACTIVIDAD, i, j));
            }
            paginas.add(new Pagina(RES_CAP, i, 0));
        }
        paginas.add(new Pagina(RES_TOTAL, 0, 0));
    }
    
    public void abrir()
    {
        irAPagina(0);
        vLibro.setLocationRelativeTo(null);
        vLibro.setVisible(true);
    }
    
    public void cerrar()
    {
        vLibro.dispose();
    }
    
    public void irAPagina(int nuevo)
    {
        Pagina p;
        try
        {
            p = paginas.get(nuevo);
        }
        catch(IndexOutOfBoundsException ex)
        {
            vLibro.mostrarMensaje("No hay mas paginas en esa direccion");
            return;
        }
        
        indice = nuevo;
        switch(p.tipo)
        {
            case LECCION:
                mostrarLeccion(p.cap);
                break;
                
            case ACTIVIDAD:
                mostrarActividad(p.cap, p.act);
                break;
        }
        
        vLibro.setNavegacion(indice > 0 , indice < paginas.size() - 1);
    }
    
    public void mostrarLeccion(int c)
    {
        Leccion l = libro.getLeccion(c);
        String[] texto = l.getTexto();
        vLibro.mostrarLecciones("Capitulo "+ (c + 1)+ ": "+l.getTitulo(),
                texto[0],
                texto.length > 1 ? texto[1] : "",
                l.getEjemplos());
        
        vLibro.mostrarPantalla("LECCION");
    }
    
    public void mostrarActividad(int c, int a)
    {
        
        Leccion leccion = libro.getLeccion(c);
        Ejercicios ejercicio = leccion.getEjercicios(a);
        String cabecera = "Capitulo "+ (c + 1) + " . Actividad " + (a + 1)
                + " de "+ leccion.totalEjercicios();
        
        vLibro.mostrarActividad(cabecera, ejercicio.tipo(), ejercicio.getEnunciado(), ejercicio.opciones());
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
}
