package Reservation;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import GestionVol.Vol;

public class Reservation {

    private Client client; //un passager
    private int numero;
    private Date date ;
    private Passager passager;
    private Vol vol ;
    private EtatReservation etatReservation;
    
    public Reservation(){

    }
    public Reservation(Client client , int numero, Vol vol,Passager passager) {
        this.client = client;
		this.numero = numero;
		this.vol= vol;
        this.passager=passager;
    }
    
    //Surcharge
    public Reservation( Vol vol, Date date, Client client, Passager passager , int numero){
        this.vol = vol;
        this.date = date;

        this.client = client;
        this.passager = passager;
        this.numero = numero ;

        etatReservation = EtatReservation.EN_ATTENTE;
    }
    

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
    public int getnumero() {
        return numero;
    }

    public void setnumero(int numero) {
        this.numero= numero;
    }
    public Date getDateReservation() {
        return date;
    }

    public void setDateReservation(Date date) {
        this.date = date;
    }
    public Passager getPassager() {
        return passager;
    }

    public void setPassager(Passager passager) {
        this.passager= passager;
    }
    public Vol getVol() {
        return vol;
    }
    public void setVolReserver(Vol vol) {
		this.vol = vol;
	}
    public void setPassager(Vol vol) {
        this.vol= vol;
    }

     public void confirmer(){
        this.etatReservation = EtatReservation.CONFIRMER;
    }

    public void annuler(){
        this.etatReservation = EtatReservation.ANNULER;
    }
    
        public void en_attente(){
        this.etatReservation = EtatReservation.EN_ATTENTE;
    }
    
        public void payer(){
        this.etatReservation = EtatReservation.PAYER;
    }
    
    
    @Override
    public String toString() {
        String reservation = "";
        reservation += "\n\n\tReservation\n";
        reservation += "\n\n Date de depart : " + this.date.toString() + '\n';
        reservation += "\n" + this.client + '\n';
        reservation += "\n" + this.passager + '\n';
        reservation += "\n Etat : " + this.etatReservation;
        return reservation; 
    }
    
    
    
    
}
