package Reservation;
import GestionVol.*;
import java.util.ArrayList;
import java.util.List;
import GestionVol.Compagnie;
import GestionVol.Escale;
import GestionVol.Vol;

public class Client{
   private String name;
   private List<Reservation>reservations=new ArrayList<>();
   private Payer paiement;
   private String contact; 
   
   
   public Client(){
   }
   
   
  public Client(String name, List<Reservation> reservations, Payer paiement, String contact) {
        this.name = name;
        this.reservations = reservations;
        this.paiement = paiement;
        this.contact = contact;
    }


   public String getName() {
        return name;
    }
   public void setName(String name) {
        this.name = name;
    }
    
       public void setContact(String c)
   {
   	this.contact = c ;
   }
   
      public String getContact()
   {
   	return this.contact ;
   }
   

    public List getReservation(){
        return reservations;
    }
    public void addReservation(Reservation reservation) {
        this.reservations.add(reservation);
    }
    public void removeReservation(Reservation reservation) {
        this.reservations.remove(reservation);
    }
    public void payer(  Vol vol){
        if (vol.ouvrirReservation()){
            this.paiement=Payer.PAYER;
        }else{
            this.paiement=Payer.NONPAYER;
        }
    }
    
    //Alternative 
   /* public Reservation reserver( Vol vol, Passager passager ){
        if (vol.getEtat()) {
            SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy hh:mm");
            Date date = new Date(System.currentTimeMillis());                 
            Reservation r = new Reservation(vol, date, this, passager);
            reservations.add(r);
            passager.setReservation(r);
            return r;
        }

        return null;
    }*/
    
    @Override
    public String toString(){
        String client = "";
        client += "\n\tClient\n";
        client += "\n Nom : " + this.name;
        return client;
    }
      
    
}  
