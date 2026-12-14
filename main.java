
/*TODO:
- Evolutions (Only 2 stages), evolve at level 15 to next stage
- Fighting
- Game Loop
- Fleeing (Make it close program((Maybe make it save to file?))
- Catching */
import java.util.Random;
public class main {
    static Random rand = new Random();
    static Pokedex pokedex = new Pokedex();
    public static void main(String[] args) {
        generatePokemon(); // tree pulls from dex
        pickStarter chooseStarter = new pickStarter(null);
        pokemon starterPokemon = chooseStarter.getStarterPokemon();


        // Pokemon enemyPokemon = Pokedex.generateWildEncounter();
        // Options.Option(enemyPokemon);
        // System.out.println(starterPokemon.getStats());

        // EncounterTree tree = Encounters.buildRoute1();

        // while (true) {
        //     EncounterNode node = tree.getCurrentNode();
        //     System.out.println(node.getDescription());

        //     boolean won = Options.fight(node.getEnemy());

        //     Stats mine = Store.getStores().get(0).getStats();
            
        //     if (Store.getStores().get(0).getStats().isFainted()) {
        //         System.out.println("Your Pokemon fainted..");
        //         break;
        //     }
        //     if (tree.isFinished()) {
        //         System.out.println(won ? "Route cleared!" : "Your run ends here...");
        //         break;
        //     }
        //     tree.forward(won);
        // }

        // Options.Option(enemyPokemon);
      
      

        



        // System.out.println(starterPokemon.getStats());
    
      
        
        // //adds all the pokemon with randomized stats


        // System.out.println(test2.getStores());
        
       

      

    //    for(int i = 0; i < 5; i++){
    //         Pokemon wild = Pokedex.generateWildEncounter();
    //         int index = Pokedex.getPokedex().indexOf(wild);
    //         int level = Stats.generateLevel(index);
    //         Stats newStats = new Stats(level, true);
    //         Store.addPokemon(wild);
    //          System.out.println(wild.getStats());
    //     }

       

    //     Switching.switchPokemon();
    //     System.out.println(Store.getStores());
       
       


        // test3.switchPokemon();

        // System.out.println(Store.getStores());

        // System.out.println(pokedex);
    }


    public static void generatePokemon(){
        // int levelOne = rand.nextInt(0,6);

        // Pokemon Caterpie = new Pokemon("Caterpie", Stats.generateStats());
        
        Pokedex pokedex = new Pokedex();
        // First-stage Pokemon (Levels 1-5)
        Pokedex.addPokemon(new Pokemon("Bulbasaur",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Charmander",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Squirtle",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Caterpie",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Weedle",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Pidgey",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Rattata",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Spearow",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Ekans",new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Pikachu",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Sandshrew",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Nidoran♀",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));

        // Second-stage Pokemon (Levels 6-10)
        Pokedex.addPokemon(new Pokemon("Ivysaur",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Charmeleon",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Wartortle",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Metapod",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Kakuna",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Pidgeotto",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Raticate",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Fearow",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Arbok",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Raichu",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Sandslash",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Nidorina",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));

        // Third-stage Pokemon (Levels 11-15)
        Pokedex.addPokemon(new Pokemon("Venusaur",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Charizard",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Blastoise",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Butterfree",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Beedrill",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Pidgeot",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
        Pokedex.addPokemon(new Pokemon("Nidoqueen",
            new Stats(Stats.generateLevel(Pokedex.getPokedex().size()), true)));
    }
}

class Pokemon extends pokemon {
    Pokemon(String name, Stats stats) {
        super(name, stats);
    }
}