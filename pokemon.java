//general class for 1 pokemon
public class pokemon {
    String name;
     Stats stats; 

   public pokemon(String name, Stats stats){
        this.name = name;
        this.stats = stats;
   }

   public String getName(){
        return name;
   }

   public Stats getStats(){
        return stats;
   }

   @Override
   public String toString(){
     return name;
   }
}