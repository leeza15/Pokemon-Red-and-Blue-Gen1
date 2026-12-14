import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Set;

record pokemonData(int level, boolean canEvolve){}
public class Store{
    static ArrayList<Pokemon> storedPokemon = new ArrayList<>(); 
    

    public static ArrayList<Pokemon> getStores(){
        return storedPokemon;
    }

    public static void addPokemon(Pokemon pokemon){
        storedPokemon.add(pokemon);
    }

    public static Pokemon getFirstPokemon() {
        return storedPokemon.get(0);
    }

    public static Stats getCurrentStats() {
        return storedPokemon.get(0).getStats();
    }
}

class Catch {
    Pokemon pokemon;
    Random perRandom;

    public Catch(Pokemon pokemon, Random perRandom) {
        this.pokemon = pokemon;
        this.perRandom = perRandom;
    }

    public Pokemon getPokemon() {
        return pokemon;
    }

    public boolean attempt() {

        int roll = perRandom.nextInt(0, 100);
        return roll < 50;

        // Random rand = new Random();
        // int perRandom = rand.nextInt(0, 101);
        //     if(perRandom < 50){
        //         return true;
        //     } else{
        //         return false;
        //     }
        }
    }