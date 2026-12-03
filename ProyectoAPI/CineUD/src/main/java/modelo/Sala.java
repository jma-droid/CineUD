
package modelo;

/**
 *
 * @author johnm
 */
public class Sala {
    
    private int id;
    private int numero_sala;
    private Tipo experiencia;
    private int asientos;
    private boolean disponible;
    
    public enum Tipo{NORMAL, VIP, PREMIUM}
    
    /**
     * Constructor vacio para el Jackson
     */
    public Sala(){}
    
    public Sala(int id, int numero_sala, Tipo experiencia, int asientos, boolean disponible){
        this.id = id;
        this.numero_sala = numero_sala;
        this.experiencia = experiencia;
        this.asientos = asientos;
        this.disponible = true;
    }
    
     public int getId(){return id;}
    public void setId(int id){
        this.id = id;
    }

    public int getNumero_sala(){return numero_sala;}
    public void setNumero_sala(int numero_sala){
        this.numero_sala = numero_sala;
    }

    public Tipo getExperiencia(){return experiencia;}
    public void setExperiencia(Tipo experiencia){
        this.experiencia = experiencia;
    }

    public int getAsientos(){return asientos;}
    public void setAsientos(int asientos){
        this.asientos = asientos;
    }

    public boolean isDisponible(){return disponible;}
    public void setDisponible(boolean disponible){
        this.disponible = disponible;
    }
    
    
}
