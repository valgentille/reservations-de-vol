package GestionVol;
import Reservation.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

public class Compagnie {

    private String name;

    private Collection<Vol> vols = new ArrayList<>();


    public Compagnie() {
    //faire une initialisation
    }
    
        public Compagnie( String str ) {
        this.name = str;
    }

    
    

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Collection<Vol> getVols() {
        return this.vols;
    }
    

    public void setVols(Collection<Vol> vols) {
        for(Vol v : this.vols){
            v.setCompagnieWithoutBidirectional(null);
        }

        this.vols = vols;

        if(this.vols != null) {
            for (Vol v : this.vols) {
                v.setCompagnieWithoutBidirectional(this);
            }
        }
    }

    public void addVol(Vol vol){
        vol.setCompagnieWithoutBidirectional(this);
        this.vols.add(vol);
    }

    public void removeVol(Vol vol){
        vol.setCompagnieWithoutBidirectional(null);
        this.vols.remove(vol);
    }


    protected void setVolsWithoutBidirectional(Collection<Vol> vols) {
        this.vols = vols;
    }

    protected void addVolWithoutBidirectional(Vol vol){
        this.vols.add(vol);
    }

    protected void removeVolWithoutBidirectional(Vol vol){
        this.vols.remove(vol);
    }
    public void openReservation(){
        for(Vol vol:vols){
            vol.ouvrirReservation();
         }
       }
    public void closeReservation(){
        for(Vol vol:vols){
            vol.fermerReservation();
         }
       }
       
       @Override
	public String toString(){
        String compagnie = "";
        compagnie += "\n\tCompagnie\n";
        compagnie += "\n Nom : " + this.name + "\n\n";
        compagnie += this.vols.toString();
		return compagnie;
	}
       
       
       
       
}
