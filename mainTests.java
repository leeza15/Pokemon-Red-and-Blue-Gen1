import org.junit.Test;

import static org.junit.Assert.*;

import org.junit.Before;

public class mainTests {
    @Before
    public void setup(){
        new Pokedex();
        main.generatePokemon();
    }

    @Test
    public void generatePokemonAddsAll() {
        // 12 first-stage + 12 second-stage + 7 third-stage
        assertEquals(31, Pokedex.getPokedex().size());
    }

    @Test
    public void generatePokemon() {
        // names
        assertEquals("Bulbasaur", Pokedex.getPokedex().get(0).getName());
        assertEquals("Ivysaur", Pokedex.getPokedex().get(12).getName());
        assertEquals("Nidorina", Pokedex.getPokedex().get(23).getName());
        assertEquals("Pidgeot", Pokedex.getPokedex().get(29).getName());
        
        for(int i = 0; i < 31; i++) {
            // levels
            Stats s = Pokedex.getPokedex().get(i).getStats();

            if(i == 0) {
                assertEquals(5, s.getBaseLevel());
            } else if(i <= 23) {
                assertTrue(s.getBaseLevel() >= 6 && s.getBaseLevel() <= 10);
            } else {
                assertTrue(s.getBaseLevel() >= 11 && s.getBaseLevel() <= 15);
            }

            // stats
            int level = s.getBaseLevel();
            if(level <= 5) {
                assertTrue(s.getHealth() >= 15 && s.getHealth() <= 30);
                assertTrue(s.getAttack() >= 5 && s.getAttack() <= 10);
            } else if(level <= 10) {
                assertTrue(s.getHealth() >= 30 && s.getHealth() <= 55);
                assertTrue(s.getAttack() >= 10 && s.getAttack() <= 20);
            } else {
                assertTrue(s.getHealth() >= 55 && s.getHealth() <= 70);
                assertTrue(s.getAttack() >= 20 && s.getAttack() <= 30);
            }

            assertEquals(s.getHealth(), s.getCurrentHP());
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