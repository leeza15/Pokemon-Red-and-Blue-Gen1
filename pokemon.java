//general class for 1 pokemon
public class Pokemon {
     String name;
     Stats stats; 
     
     public Pokemon(String name, Stats stats){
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