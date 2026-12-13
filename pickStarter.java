import java.util.Scanner;
import java.util.Random;
public class pickStarter {
    Random rand = new Random();
    Pokemon starterPokemon;

    public pickStarter(Pokemon starterPokemon){
        starterPokemon = starter(); 
    }


    public Pokemon starter(){
        
        Scanner in = new Scanner(System.in);

        while(true){
            System.out.println("\nPick a starter Pokemon! (1-3)");
            System.out.print("1. Charmander" + "\n2. Squirtle" + "\n3. Bulbasaur ");
            if(in.hasNextInt()){
                int choice = in.nextInt();
                if(choice ==1){
                    starterPokemon = new Pokemon("Charmander", null);
                    Stats pokeStats = new Stats(Stats.generateLevel(0), true);
                    starterPokemon = new Pokemon("Charmander", pokeStats);
                    Store.addPokemon(starterPokemon);
                    break;
                }else if(choice==2){ 
                    starterPokemon = new Pokemon("Squirtle", null);
                    Stats pokeStats = new Stats(Stats.generateLevel(0), true);
                    starterPokemon = new Pokemon("Squirtle", pokeStats);
                    Store.addPokemon(starterPokemon);
                    break;
                }else if(choice==3){
                    starterPokemon = new Pokemon("Bulbasaur", null);
                    Stats pokeStats = new Stats(Stats.generateLevel(0), true);
                    starterPokemon = new Pokemon("Bulbasaur", pokeStats);
                    Store.addPokemon(starterPokemon);
                    break;
                }else{
                    System.out.println("Invalid choice. Try again");
                }
            }else{
                System.out.println("Invalid choice. Try again");
                in.next();
            }
        }
        System.out.println("Great choice! You picked " + starterPokemon);
        return starterPokemon;
    }

    public Pokemon getStarterPokemon() {
        return starterPokemon;
    }
}
