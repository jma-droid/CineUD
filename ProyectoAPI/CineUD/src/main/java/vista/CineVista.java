package vista;

import java.util.List;
import java.util.Scanner;

public class CineVista {

    private final Scanner sc = new Scanner(System.in);

    public void mostrarMenu() {
        System.out.println("\n===== CINE UD =====");
        System.out.println("1. Listar peliculas");
        System.out.println("2. Crear pelicula");
        System.out.println("3. Listar salas");
        System.out.println("4. Crear sala");
        System.out.println("5. Cambiar disponibilidad sala");
        System.out.println("6. Listar funciones");
        System.out.println("7. Crear funcion");
        System.out.println("8. Ver funciones de una pelicula");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");
    }

    public int leerOpcion() {
        return Integer.parseInt(sc.nextLine());
    }

    public void mostrarLista(String titulo, List<String> datos){
        System.out.println("\n--- " + titulo + " ---");
        if (datos.isEmpty()) {
            System.out.println("No hay registros.");
            return;
        }
        datos.forEach(System.out::println);
    }

    public void mostrarMensaje(String msg){
        System.out.println(msg);
    }

    public String leerTexto(String mensaje){
        System.out.print(mensaje);
        return sc.nextLine();
    }

    public int leerEntero(String mensaje){
        System.out.print(mensaje);
        return Integer.parseInt(sc.nextLine());
    }

    // ===== PELICULA =====
    // Orden: titulo, anio, duracion, resumen, genero, director, publico
    public String[] leerDatosPelicula(){
        String titulo = leerTexto("Titulo: ");
        String anio = leerTexto("Anio: ");
        String duracion = leerTexto("Duracion (min): ");
        String resumen = leerTexto("Resumen: ");

        System.out.println("Genero: ACCION, DRAMA, FANTASIA, SCI_FI, DOCUMENTAL, ANIMADA, COMEDIA");
        String genero = leerTexto("Genero: ").toUpperCase();

        String director = leerTexto("Director: ");

        System.out.println("Publico: G, PG, PG_13, R, NC_17");
        String publico = leerTexto("Publico: ").toUpperCase();

        return new String[]{titulo, anio, duracion, resumen, genero, director, publico};
    }

    public String[] leerDatosSala(){
        String numero = leerTexto("Numero de sala: ");

        System.out.println("Experiencia: NORMAL, VIP, PREMIUM");
        String experiencia = leerTexto("Experiencia: ").toUpperCase();

        String asientos = leerTexto("Asientos: ");
        String disponible = leerTexto("Disponible? (true/false): ");

        return new String[]{numero, experiencia, asientos, disponible};
    }

    
    public String[] leerDatosFuncion(){
        String peliculaId = leerTexto("ID Pelicula: ");
        String salaId = leerTexto("ID Sala: ");
        String doblaje = leerTexto("Doblaje? (true/false): ");
        String subtitulos = leerTexto("Subtitulos? (true/false): ");
        String fecha = leerTexto("Fecha (AAAA-MM-DD): ");
        String hora = leerTexto("Hora (HH:MM): ");

        return new String[]{peliculaId, salaId, doblaje, subtitulos, fecha, hora};
    }
}