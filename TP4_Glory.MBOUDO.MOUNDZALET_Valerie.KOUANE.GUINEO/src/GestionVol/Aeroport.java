package GestionVol;
import Reservation.*;
import java.util.ArrayList;
import java.util.List;

public class Aeroport {

    private String nom;
    private List<Ville> villesDesservies=new ArrayList<>();


    public Aeroport() {
    }
    
    public Aeroport( String str ) {      
        this.nom = str;
    }
    

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
    public List<Ville> getVilles(){
        return villesDesservies;
    }
    public void addville(Ville ville){
        this.villesDesservies.add(ville);
        ville.addAeroportDesservi(this);
    }
    public void removeVilleDesservie(Ville ville) {
        this.villesDesservies.remove(ville);
        ville.removeAeroportDesservi(this);
    }
    
    
    
    //gestion de la double navigabilité
    public void setVilles( ArrayList<Ville> villes ) {
        for (Ville v : this.villesDesservies ){
            v.setAeroportWithoutBidirectional(null);
        } this.villesDesservies = villes ;
        if ( this.villesDesservies != null ){
            for ( Ville v : this.villesDesservies){
                v.setAeroportWithoutBidirectional(this);
            }
        }
    }

    protected void setVilleWithoutBidirectional( ArrayList<Ville> villes ) {
        this.villesDesservies = villes ;
    }


    //ajouter une ville à la liste des villes
    public void addVille( Ville ville ) {
        ville.setAeroportWithoutBidirectional( this );
        this.villesDesservies.add( ville );
	}

    // suppression d'une ville de le liste
    public void removeVille( Ville ville ) {
        ville.setAeroportWithoutBidirectional( null ); // supprimer un aeroport lorsqu'on supprime une ville
        this.villesDesservies.remove( ville );
    }

    // mise à jour de notre liste après avoir modifié une ville dans la liste de base

    protected void addVilleWithoutBidirectional( Ville ville ) {
        this.villesDesservies.add( ville );
	}

    protected void removeVilleWithoutBidirectional( Ville ville ) {
        this.villesDesservies.remove( ville );
    }
	

	@Override
    public String toString(){
        String aeroport = "";
        aeroport += this.nom + "\n\n";
        aeroport += " Villes : " + this.villesDesservies.toString();
		return aeroport;
	}
    

   
}
