package GestionVol;
import Reservation.*;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Escale{
    private Date dateDepart;
    private Date dateArrivee;
    private Aeroport aeroport;
    
    public Escale(){ //constructeur vide
    }
    
     public Escale (Aeroport aeroport, Date depart, Date arrivee) {
        this.aeroport = aeroport;
        this.dateArrivee = arrivee;
        this.dateDepart = depart;
    }

    
    
    public Date getDateDepart() {
        return dateDepart;
    }

    public void setDateDepart(Date dateDepart) {
        this.dateDepart = dateDepart;
    }

    public Date getDateArrivee() {
        return dateArrivee;
    }

    public void setDateArrivee(Date dateArrivee) {
        this.dateArrivee = dateArrivee;
    }
    
    
    
    
    public Duration obtenirDuree() {
        if(this.dateDepart != null && this.dateArrivee != null) {
            return Duration.of(dateArrivee.getTime() - dateDepart.getTime(), ChronoUnit.MILLIS);
        }
        return null;
    }
    
    public Aeroport getAeroport() {
        return aeroport;
    }

    public void setAeroport (Aeroport aeroport) {
        this.aeroport = aeroport;
    }
    
    
    @Override
    public String toString() {
	    String escale = "";
	    escale += "\n\n\tESCALE\n";
	    escale += "\n Aeroport : " + this.aeroport + "\n";
	    escale += "\n Date d'arrivee : " + this.dateArrivee.toString() + "\n";
	    escale += "\n Date de depart : " + this.dateDepart.toString() + "\n";

	    // Appel à obtenirDuree() pour obtenir la durée
	    Duration duree = obtenirDuree();

	    // Vérifier si duree est null
	    if (duree != null) {
		// Formater la durée, si besoin
		long hours = duree.toHours();
		long minutes = duree.toMinutes() % 60; // Récupère les minutes restantes
		long seconds = duree.getSeconds() % 60; // Récupère les secondes restantes
		
		escale += String.format("\n Duree : %02d:%02d:%02d\n", hours, minutes, seconds);
	    } else {
		escale += "\n Duree : Non définie\n";
    		}

    		return escale;
	}
}
