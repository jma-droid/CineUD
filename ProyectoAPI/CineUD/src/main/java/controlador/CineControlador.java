package controlador;

import modelo.Pelicula.Clasificacion;
import modelo.Funcion;
import modelo.Pelicula.Historia;
import modelo.Pelicula;
import modelo.Sala;
import modelo.Sala.Tipo;
import repository.FuncionRepository;
import repository.PeliculaRepository;
import repository.SalaRepository;
import vista.CineVista;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class CineControlador{

    private final CineVista vista;
    private final PeliculaRepository peliculaRepo;
    private final SalaRepository salaRepo;
    private final FuncionRepository funcionRepo;

    public CineControlador(CineVista vista, PeliculaRepository peliculaRepo, SalaRepository salaRepo, FuncionRepository funcionRepo){
        this.vista = vista;
        this.peliculaRepo = peliculaRepo;
        this.salaRepo = salaRepo;
        this.funcionRepo = funcionRepo;
    }

    public void iniciar(){
        int opcion;
        do{
            vista.mostrarMenu();
            opcion = vista.leerOpcion();
            try{
                switch(opcion){
                    case 1 -> listarPeliculas();
                    case 2 -> crearPelicula();
                    case 3 -> listarSalas();
                    case 4 -> crearSala();
                    case 5 -> cambiarDisponibilidad();
                    case 6 -> listarFunciones();
                    case 7 -> crearFuncion();
                    case 8 -> listarFuncionesPorPelicula();
                    case 0 -> vista.mostrarMensaje("Saliendo...");
                    default -> vista.mostrarMensaje("Opcion invalida");
                }
            }catch(Exception e){
                vista.mostrarMensaje("Error: " + e.getMessage());
            }
        }while (opcion != 0);
    }

    // peli
    private void listarPeliculas(){
        List<String> datos = peliculaRepo.listar()
                .stream().map(Pelicula::toString).toList();
        vista.mostrarLista("PELICULAS", datos);
    }

    private void crearPelicula(){
        String[] d = vista.leerDatosPelicula();
        // Orden de la cista: titulo, anio, duracion, resumen, genero, director, publico
        Pelicula p = new Pelicula();
        p.setTitulo(d[0]);
        p.setAnio(Integer.parseInt(d[1]));
        p.setDuracion(Integer.parseInt(d[2]));
        p.setResumen(d[3]);
        p.setGenero(Historia.valueOf(d[4]));
        p.setDirector(d[5]);
        p.setPublico(Clasificacion.valueOf(d[6]));

        Pelicula creada = peliculaRepo.crear(p);
        vista.mostrarMensaje("Creada: " + creada);
    }

    // sala
    private void listarSalas() {
        List<String> datos = salaRepo.listar()
                .stream().map(Sala::toString).toList();
        vista.mostrarLista("SALAS", datos);
    }

    private void crearSala(){
        String[] d = vista.leerDatosSala();
        // Orden de la vista: numero_sala, experiencia, asientos, disponible
        Sala s = new Sala();
        s.setNumero_sala(Integer.parseInt(d[0]));
        s.setExperiencia(Tipo.valueOf(d[1]));
        s.setAsientos(Integer.parseInt(d[2]));
        s.setDisponible(Boolean.parseBoolean(d[3]));

        Sala creada = salaRepo.crear(s);
        vista.mostrarMensaje("Creada: " + creada);
    }

    private void cambiarDisponibilidad(){
        int id = vista.leerEntero("ID Sala: ");
        boolean disponible = Boolean.parseBoolean(vista.leerTexto("Disponible? (true/false): "));
        Sala actualizada = salaRepo.cambiarDisponibilidad(id, disponible);
        vista.mostrarMensaje("Actualizada: " + actualizada);
    }

    // funcion
    private void listarFunciones(){
        List<String> datos = funcionRepo.listar()
                .stream().map(Funcion::toString).toList();
        vista.mostrarLista("FUNCIONES", datos);
    }

    private void crearFuncion(){
        String[] d = vista.leerDatosFuncion();
        // Orden de la vista: pelicula_id, sala_id, doblaje, subtitulos, fecha, hora
        Funcion f = new Funcion();
        f.setPelicula_id(Integer.parseInt(d[0]));
        f.setSala_id(Integer.parseInt(d[1]));
        f.setDoblaje(Boolean.parseBoolean(d[2]));
        f.setSubtitulos(Boolean.parseBoolean(d[3]));
        f.setFecha(LocalDate.parse(d[4])); 
        f.setHora(LocalTime.parse(d[5]));  

        Funcion creada = funcionRepo.crear(f);
        vista.mostrarMensaje("Creada: " + creada);
    }

    private void listarFuncionesPorPelicula(){
        int peliculaId = vista.leerEntero("ID Pelicula: ");
        List<String> datos = funcionRepo.listarPorPelicula(peliculaId)
                .stream().map(Funcion::toString).toList();
        vista.mostrarLista("FUNCIONES DE PELICULA " + peliculaId, datos);
    }
}
