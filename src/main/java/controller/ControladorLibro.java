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
    private int aciertos;
    private final int LECCION =0;
    private final int ACTIVIDAD = 1;
    private final int RES_CAP = 2;
    private final int RES_TOTAL = 3;
    private  int intento = 1;
    
    
    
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
                
            case "COMPROBAR":
                comprobar();
                break;
                
            case "NUEVO_INTENTO":
                nuevoIntento();
                break;
                
            case "CAPITULOS":
                irACapitulos();
                break;
                
                default:
                    if (e.getActionCommand().startsWith("CAP_"))
                    {
                      int c = Integer.parseInt(e.getActionCommand().substring(4));
                      irACapitulo(c);
                    }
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
    
    public void abrirActividades()
    {
    for (int i = 0; i < paginas.size(); i++)
    {
        if (paginas.get(i).tipo == ACTIVIDAD)
        {
            irAPagina(i);
            break;
        }
    }
    vLibro.setLocationRelativeTo(null);
    vLibro.setVisible(true);
    }
    
    public void abrirResultados()
    {
        irAPagina(paginas.size() - 1);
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
                
            case RES_CAP:
                mostrarResultadosCapitulo(p.cap);
                break;
                
            case RES_TOTAL:
                mostrarResultadosTotales();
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
        String dada = respuestasDadas[c][a];
        if(dada !=null)
        {
            vLibro.mostrarRespuestaDada(dada);
            vLibro.mostrarRetroalimentacion(ejercicio.evaluar(dada), ejercicio.correccion(dada));
            vLibro.bloqueo();
        }
        
        actualizarContadores();
        
        
        
    }
    
    private int totalAciertos()
    {
        int total = 0;
        for (int i = 0; i < libro.totalLecciones(); i++)
        {
            total += resultados.getAciertos(i);
            
        }
        return total;
    }
    
    private int totalRespondidas()
    {
        int total = 0;
        for(int i = 0; i<libro.totalLecciones(); i++)
        {
            total += resultados.cantRespuestas(i);
        }
        return total;
    }
    
    private void actualizarContadores()
    {
        vLibro.actualizarContadores(totalAciertos(), totalRespondidas() - totalAciertos());
    }
    
    private void comprobar()
    {
        Pagina p = paginas.get(indice);
        if (p.tipo != ACTIVIDAD)
        {
            return;
        }
        
        Ejercicios ejercicio = libro.getLeccion(p.cap).getEjercicios(p.act);
        String respuesta = vLibro.getRespuesta();
        
        if (respuesta == null || respuesta.trim().isEmpty())
        {
            vLibro.mostrarMensaje("Elija o escribe una respuesta antes de comprobar");
            return;
        }
        
        if(respuestasDadas[p.cap][p.act] != null)
        {
            vLibro.mostrarMensaje("Esta actividad ya fye contada");
            return;
        }
        
        Evaluable evaluable = ejercicio;
        boolean correcta = evaluable.evaluar(respuesta);
        
        if(resultados.registroEstado(p.cap, p.act, correcta, respuesta))
        {
            respuestasDadas[p.cap][p.act] = respuesta;
            vLibro.mostrarRetroalimentacion(correcta, evaluable.correccion(respuesta));
            vLibro.bloqueo();
            actualizarContadores();
        }
        
        
        
        
        
        
    }
    
        private int porcentaje(int aciertos, int respondidas)
    {
        if (respondidas == 0)
        {
            return 0;
        }
        return (int) Math.round(aciertos * 100.0 / respondidas);
    }

    private String[] filaCapitulo(int c)
    {
        int respondidas = resultados.cantRespuestas(c);
        int aciertos = resultados.getAciertos(c);
        return new String[]{
            libro.getLeccion(c).getTitulo(),
            respondidas + "/" + libro.getLeccion(c).totalEjercicios(),
            String.valueOf(aciertos),
            String.valueOf(respondidas - aciertos),
            porcentaje(aciertos, respondidas) + "%"
        };
    }

    private void mostrarResultadosCapitulo(int c)
    {
        int respondidas = resultados.cantRespuestas(c);
        int aciertos = resultados.getAciertos(c);
        vLibro.mostrarResultados("Resultados del capítulo " + (c + 1),
                new String[][]{filaCapitulo(c)},
                respondidas, aciertos, respondidas - aciertos,
                porcentaje(aciertos, respondidas), intento);
    }

    private void mostrarResultadosTotales()
    {
        String[][] filas = new String[libro.totalLecciones()][];
        for (int c = 0; c < filas.length; c++)
        {
            filas[c] = filaCapitulo(c);
        }
        int respondidas = totalRespondidas();
        int aciertos = totalAciertos();
        vLibro.mostrarResultados("Resultados generales", filas,
                respondidas, aciertos, respondidas - aciertos,
                porcentaje(aciertos, respondidas), intento);
    }

    private void nuevoIntento()
    {
        if (vLibro.confirmar("¿Iniciar un nuevo intento? Se borrarán las respuestas actuales."))
        {
            crearResultados();     // matrices nuevas y vacías
            intento++;
            irAPagina(0);          // en el paso 8 esto cambia a irACapitulos()
        }
    }
    
        private void irACapitulos()
    {
        int n = libro.totalLecciones();
        String[] titulos = new String[n];
        String[] objetivos = new String[n];
        String[] progreso = new String[n];
        for (int c = 0; c < n; c++)
        {
            Leccion leccion = libro.getLeccion(c);
            titulos[c] = leccion.getTitulo();
            objetivos[c] = leccion.getTexto()[0];
            progreso[c] = resultados.cantRespuestas(c) + " de "
                    + leccion.totalEjercicios() + " actividades respondidas";
        }
        vLibro.mostrarCapitulos(titulos, objetivos, progreso);
        vLibro.setNavegacion(false, false);
    }

    private void irACapitulo(int c)
    {
        for (int i = 0; i < paginas.size(); i++)
        {
            Pagina p = paginas.get(i);
            if (p.tipo == LECCION && p.cap == c)
            {
                irAPagina(i);
                return;
            }
        }
        vLibro.mostrarMensaje("No se encontró ese capítulo.");
    }
    
    
    
    
    
    
    
    
    
    
    
    
}
