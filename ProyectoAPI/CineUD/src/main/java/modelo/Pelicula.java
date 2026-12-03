package modelo;

public class Pelicula {
    
    private int id;
    private String titulo;
    private int anio;
    private int duracion;
    private String resumen;
    private Historia genero;
    private String director;
    private Clasificacion publico;
    
    public enum Clasificacion { G, PG, PG_13, R, NC_17 }
    public enum Historia { ACCION, DRAMA, FANTASIA, SCI_FI, DOCUMENTAL, ANIMADA, COMEDIA }
    
    /**
     * Constructor vacio para el Jackson
     */
    public Pelicula(){}
    
    public Pelicula(int id, String titulo, int anio, int duracion, String resumen, Historia genero, String director, Clasificacion publico){
        this.id = id;
        this.titulo = titulo;
        this.anio = anio;
        this.duracion = duracion;
        this.resumen = resumen; 
        this.genero = genero;
        this.director = director;
        this.publico = publico;
    }

    // getters y setters
    public int getId(){return id;}
    public void setId(int id){
        this.id = id;
    }

    public String getTitulo(){return titulo;}
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public int getAnio(){return anio;}
    public void setAnio(int anio){
        this.anio = anio;
    }

    public int getDuracion(){return duracion;}
    public void setDuracion(int duracion){
        this.duracion = duracion;
    }

    public String getResumen(){return resumen;}
    public void setResumen(String resumen){
        this.resumen = resumen;
    }

    public Historia getGenero(){return genero;}
    public void setGenero(Historia genero){
        this.genero = genero;
    }

    public String getDirector(){return director;}
    public void setDirector(String director){
        this.director = director;
    }

    public Clasificacion getPublico(){return publico;}
    public void setPublico(Clasificacion publico){
        this.publico = publico;
    }

    @Override
    public String toString() {
        return titulo + " (" + anio + ") - " + genero + " - " + duracion + " min";
    }
}