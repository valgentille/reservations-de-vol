package GestionVol;
import Reservation.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Ville{

    private final String nom;
    private Set<Aeroport> aeroportsDesservis=new HashSet<>();//il nexiste pasdeux meme aeroport daans une meme ville
    
     private Aeroport aeroport;
    
    
    

    public Ville(String nom ) {
        this.nom=nom;
    }

    public String getNom() {
        return nom;
    }
    
    public void addAeroportDesservi(Aeroport aeroport) {
        this.aeroportsDesservis.add(aeroport);
    }
    public void removeAeroportDesservi(Aeroport aeroport) {
        this.aeroportsDesservis.remove(aeroport);
    }

    public Set<Aeroport> getAeroportsDesservis() {
        return aeroportsDesservis;
    }
    
    
    public Aeroport getAeroport(){
        return this.aeroport;
    }

    protected Aeroport getAeroportWithoutBidirectional(){
        return this.aeroport;
    }


    public void setAeroport( Aeroport aeroport ) {
        if ( aeroport != null ){                    
            this.aeroport.addVilleWithoutBidirectional(this);
        }
        if ( this.aeroport != null ) {
           this.aeroport.removeVilleWithoutBidirectional(this);
        }
        this.aeroport = aeroport;
    }



    protected void setAeroportWithoutBidirectional( Aeroport aeroport ) {
        this.aeroport = aeroport;
    }

	@Override
	public String toString(){
        String ville = "";
        ville += this.nom;
		return ville;
	}
    
    
    
    
    
    
    
    
    
    
    
    
 }
