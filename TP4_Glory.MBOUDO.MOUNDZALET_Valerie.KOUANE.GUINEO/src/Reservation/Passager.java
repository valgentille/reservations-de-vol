package Reservation;

public class Passager{
   private String name;
   
   
   
   public Passager(String passager){
      this.name=passager;
   }
   
   public String getName() {
        return name;
    }
    
   public void setName(String name) {
        this.name = name;
    }
    
    @Override 
    public String toString() {
        String passager = "";
        passager += "\n\tPassager\n";
        passager += "\n Nom : " + this.name + "\n";
        return passager;
    }
    
    
    
    
    
    
    
    
    
    
}
