import java.util.ArrayList;
import java.util.Random;


// stores all pokemon
public class Pokedex {
    static ArrayList<Pokemon> pokedex;
    private static final Random rand = new Random();

    public Pokedex() {
        pokedex = new ArrayList<>();
    } 

    public static void addPokemon(Pokemon pokemon) {
        pokedex.add(pokemon);
    }

    public static ArrayList<Pokemon> getPokedex() {
        return pokedex;
    }

    public static Pokemon getPokemon(int i){
        return pokedex.get(i);
    }

    public String toString() {
        StringBuilder build = new StringBuilder();

        for (Pokemon i : pokedex) {
            build.append(i);
            build.append("\n");
        }

        return build.toString();
    }

    // spawns a new Pokemon with the same name and stats as the given Pokedex, but with a new level
    // made so that wild encounter pokemon doesn't rewrite what's in pokedex.
    private static Pokemon spawn(Pokemon randomPokemon, int level) {
        boolean canEvolve = randomPokemon.getStats().getCanEvolve();
        return new Pokemon(randomPokemon.getName(), new Stats(level, canEvolve));
    }

    // picks random Pokemon from the Pokedex with a level between minLevel and maxLevel
    // passes it to spawn(); filters out pokemon that's not needed outside minLevel & maxLevel 
    public static Pokemon getRandomPokemon(int minLevel, int maxLevel) {
        Pokemon randomPokemon = pokedex.get(rand.nextInt(pokedex.size()));
        int level = minLevel + rand.nextInt(maxLevel - minLevel + 1);
        return spawn(randomPokemon, level);
    }

    // generates a random wild encounter with a Pokemon from the Pokedex
    // shortcut that calls getRandomPokemon(1, 31)
    public static Pokemon generateWildEncounter() {
        Pokemon wildEncounter = getRandomPokemon(1, 31); // Generates a random Pokemon from the Pokedex
        System.out.println("\nA wild " + wildEncounter + " appeared!");
        return wildEncounter;
    }

   


}