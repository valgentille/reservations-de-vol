package GestionVol;
import Reservation.*;
import java.time.Duration;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

public class Vol {

    private String numero;

    private Aeroport depart;

    private Aeroport arrivee;
    
    private Compagnie compagnie;

    private Date dateDepart;

    private Date dateArrivee;
    
    private List<Passager> listeDePassagers=new ArrayList<>();
     
    private int nbPlace;

    private List<Reservation> reservation=new ArrayList<>();
    @SuppressWarnings("unused")
    
    private boolean ouvertALaReservation ;
    
    private List <Escale> escales=new ArrayList<>();

    public Duration obtenirDuree() {
        if(this.dateDepart != null && this.dateArrivee != null) {
            return Duration.of(dateArrivee.getTime() - dateDepart.getTime(), ChronoUnit.MILLIS);
        }
        return null;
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

    public Vol() {//constructeur par défaut 
    }
    
    
    
    public Vol(String numeroVol,int nbPlace,Aeroport depart,Aeroport arrive,
			Date dateDepart,Date datearrive, List<Reservation> reservationsClients,Compagnie compagnie) {
		this.numero= numeroVol;
		this.nbPlace = nbPlace;
		this.arrivee= depart;
		this.depart = depart;
		this.dateDepart = dateDepart;
        this.dateArrivee= datearrive;
		this.reservation= reservationsClients;
        this.compagnie=compagnie;
	}

    protected Vol(String numero){
        this.numero = numero;
    }

    public Compagnie getCompagnie() {
        return compagnie;
    }

    public void setCompagnie(Compagnie compagnie) {
        if(compagnie!=null) {
            compagnie.addVolWithoutBidirectional(this);
        }
        if(this.compagnie!=null){
            this.compagnie.removeVolWithoutBidirectional(this);
        }
        this.compagnie = compagnie;
    }

    protected void setCompagnieWithoutBidirectional(Compagnie compagnie) {
        this.compagnie = compagnie;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Aeroport getDepart() {
        return depart;
    }

    public void setDepart(Aeroport depart) {
        this.depart = depart;
    }

    public Aeroport getArrivee() {
        return arrivee;
    }

    public void setArrivee(Aeroport arrivee) {
        this.arrivee = arrivee;
    }
    public int getNbPlace() {
		return nbPlace;
	}

	public void setNbPlace(int nbPlace) {
		this.nbPlace = nbPlace;
	}
    public boolean ouvrirReservation(){
        return listeDePassagers.size() < nbPlace;
    }
    public boolean fermerReservation(){
      return listeDePassagers.size() >= nbPlace;
    }

    //methode pour les escale d'un vol
    public void addEscale(Escale escale) {
        this.escales.add(escale);
    }
    public void removeEscale(Escale escale) {
        this.escales.remove(escale);
    } //je crois quil faut une liste de passager avec une capacite pour savoir so cest ouvert a la reservation ou pas
    public List<Reservation> getReservationsClients() {
		return reservation;
	}

	public void setReservationsClients(List<Reservation> reservationsClients) {
		this.reservation = reservationsClients;
	}
    
    @Override  //redefinition de equals
    public boolean equals(Object obj) {
        try {
            return ((Vol) obj).getNumero().equals(this.numero); //partant sur le principe que les numeros de vols sont uniques 
        } catch (Exception e){
            return false;
        }
    }
    
    @Override
	public String toString(){
        String vol = "";
        vol += "\tVol\n";
        vol += "\n Numero : " + this.numero + "\n";
        vol += "\n Aéroport de Départ : " + this.depart.toString();
        vol += "\n\n Date de Départ :" + this.dateDepart.toString() ;
        vol += "\n\n Aéroport d'Arrivée : " + this.arrivee.toString();
        vol += "\n\n Date de d'arrivée : " + this.dateArrivee.toString() ;
        vol += "\n\n Durée de vol : " + obtenirDuree().toString().substring(2);
        for (Escale e : escales) {
            vol += e.toString();
		}
        vol += this.reservation.toString();
        return vol;
	}
    
   
    
}
