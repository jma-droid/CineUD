package modelo;

import java.time.LocalDate;
import java.time.LocalTime;

public class Funcion {
    
    private int id;
    private int pelicula_id;
    private int sala_id;    
    private boolean doblaje;
    private boolean subtitulos;
    private LocalDate fecha;
    private LocalTime hora;
    
    /**
     * Constructor vacio para el Jackson
     */
    public Funcion(){}
    
    public Funcion(int id, int pelicula_id, int sala_id, boolean doblaje, boolean subtitulos, LocalDate fecha, LocalTime hora){
        this.id = id;
        this.pelicula_id = pelicula_id;
        this.sala_id = sala_id;
        this.doblaje = doblaje;
        this.subtitulos = subtitulos;
        this.fecha = fecha;
        this.hora = hora;
    }

    
    public int getId(){return id;}
    public void setId(int id){
        this.id = id;
    }

    public int getPelicula_id(){return pelicula_id;}
    public void setPelicula_id(int pelicula_id){
        this.pelicula_id = pelicula_id;
    }

    public int getSala_id(){return sala_id;}
    public void setSala_id(int sala_id){
        this.sala_id = sala_id;
    }

    public boolean isDoblaje(){return doblaje;}
    public void setDoblaje(boolean doblaje){
        this.doblaje = doblaje;
    }

    public boolean isSubtitulos(){return subtitulos;}
    public void setSubtitulos(boolean subtitulos){
        this.subtitulos = subtitulos;
    }

    public LocalDate getFecha(){return fecha;}
    public void setFecha(LocalDate fecha){
        this.fecha = fecha;
    }

    public LocalTime getHora(){return hora;}
    public void setHora(LocalTime hora){
        this.hora = hora;
    }

    @Override
    public String toString() {
        return "Funcion #" + id + " - Peli: " + pelicula_id + " - Sala: " + sala_id + " - " + fecha + " " + hora;
    }
}
