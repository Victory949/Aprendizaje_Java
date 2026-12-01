Aprendizaje Java

Libro interactivo educativo desarrollado en Java con swing, para el curso TM-2100 Fundamentos de programación
Univerdiad de Costa Rica, Sede del Pacifico, II Semestre 2026

----INTEGRANTES----

Aarón Victory Hidalgo 
Evan Alvarado Esquivel
Gerald Amador

------Tema del Libro------
Estructuras de control condicionales en Java. El libro explica, con una descripción breve y muestra ejemplos en las páginas.
	1. Estructura if
	2. Estrucutura if-else
	3. Estructura switch
Después de las tres paginas educativas, el usuario resuelve actividades de 5 preguntas de cada estructura, puede realizar hasta 3 intentos y consultar el historial de sus resultados. Las preguntas se dividen entre elección múltiple, verdadero o falso y completar.
Además posee un modo de juego plataformeo donde el usuario puede acomodar estructura depende de su definición, y otro donde puede tener un duelo de escribir pedazos de código depende de la estructura contra otros usuarios.


----Público meta----

Estudiantes de primer ingreso en programación que esten viendo estructura condicionales por primera vez. De manera que puedan construir bases iniciales que les ayude durante el curso.


----Requisitos----

- JDK 25 (definido en `pom.xml` con `maven.compiler.release`)
- Apache Maven 3.9 o superior
- NetBeans, recomendado, porque las vistas son archivos `.form`
- Dependencia `AbsoluteLayout` (`org.netbeans.external`), que Maven descarga sola


----Instalación y ejecución----

1.	Clonar el repositorio o descomprimir el ZIP del proyecto
2.	Abrir la carpeta en netBeans (file -> Open Project)
3.	Clic derecho sobre el proyecto -> Clean and Build
4.	Ejecutar la calse main.principal (clic derecho -> Run file) o usar el boton Run Project

En la parte del modo multijugador es necesarios que quien sea el host comparta su ip a su rival, se puede lograr abriendo cmd, luego escribiendo ipconfig y copiar la dirección IPv4, de esta manera el rival escribe esa IP en el campo y aprieta "Unirse a partida". ESO EN CASO DE INTERNETS COMPARTIDOS
Para ubicaciones distintas se necesitaría aplicar el uso de Tailscale o ZeroTier: los dos se unen a la misma red virtual. El rival escribe la IP virtual del host (en Tailscale empieza con 100.).

En caso de pruebas en singular, con tan solo iniciando el programa dos veces, luego que el host cree partida y que el rival escriba localhost para a continuación presionar "Unirse a partida" debería permitir observar el como funciona el duelo 1v1.


----Estructura general----
//main//
-Principal.java

//model//
-Bloque.java
-Cliente.java
-Competicion.java
-Contenido.java
-ContenidoBloque.java
-CuadroDefinicion.java
-EjercicioCompletar.java
-EjercicioEleccionMultiple.java
-EjercicioVerdaderoFalso.java
-Ejercicios.java
-Elemento.java
-Evaluable.java
-Juego.java
-Jugador.java
-Leccion.java
-Libro.java
-ManejadorCliente.java
-ResultadosEjercicios.java
-ResultadosSimulador.java
-Reto.java
-Servidor.java
-Simulador.java

//controller//
-ControladorCompetencia.java
-ControladorJuegoPlataformas.java
-ControladorLibro.java
-ControladorMenu.java

//view//
-GUI_VistaCompetencia.java
-GUI_VistaJuegoPlataformas.java
-GUI_VistaLibro.java
-GUI_VistaMenu.java
-GUI_VistaModo.java
-GUI_VistaResultadosCompetencia.java


---Funciones disponibles en esta entrega--

Principales:
- Menú con las opciones Iniciar y Salir.
- Libro interactivo con navegación entre páginas (lección y actividades de cada capítulo).
- Tres tipos de actividad: elección múltiple, verdadero/falso y completar.
- Comprobación de respuestas con explicación y contador de aciertos y fallos por capítulo y total.

Extras:
- Competencia en red (cliente y servidor con sockets): dos jugadores escriben código `if`, `if-else` o `switch` para resolver retos y gana quien termine primero.
- Juego de plataformas: se recogen bloques de `if`, `if-else` o `switch` y se colocan en su definición.
- Simulador de `if`, `if-else` y `switch` (`Simulador`, `ResultadosSimulador`).

## Documentación
Manual:
https://docs.google.com/document/d/1fdPub1jQMqcsk0RvoEvnIFjSI5S4J-cw_ZXYSYuad5M/edit?usp=sharing
UML Editable:
https://drive.google.com/file/d/15HpMFGod6d-Qyx9CVBOS90mtS5EQeir1/view?usp=sharing
