import org.junit.Test;

import static org.junit.Assert.*;

import org.junit.Before;

public class mainTests {

    @Before
    public void setup(){
        if(Pokedex.getPokedex().isEmpty()){
            main.generatePokemon();
        }

    }

    @Test
    public void doesEncounterhap(){
        for(int i = 0; i< 100;i++){
            Pokemon wild = Pokedex.generateWildEncounter();
            assertNotNull("An encounter should return a Pokemon", wild);
            assertTrue("The wild Pokemon should come from the Pokedex",Pokedex.getPokedex().contains(wild));
        }



    }

    @Test
    public void addPokemonPoke(){
        int sizeBefore = Pokedex.getPokedex().size();
        Pokemon Ekans = new Pokemon("Ekans",
                new Stats(Stats.generateLevel(5), true));

        Pokedex.addPokemon(Ekans);

        assertEquals(sizeBefore + 1, Pokedex.getPokedex().size());
        assertTrue(Pokedex.getPokedex().contains(Ekans));


    }
    
}