import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

public class PokedexTest{
    private Pokemon Pikachu;

    @Before
    public void setUp(){
        new Pokedex();
        Pikachu = new Pokemon("Pikachu", new Stats(5, true));
        Pokedex.addPokemon(Pikachu);
    }

    @Test
    public void addPokemonStores(){
        assertTrue(Pokedex.getPokedex().size() == 1);
        assertTrue(Pikachu.equals(Pokedex.getPokemon(0)));
    }

    @Test
    public void ranPokeLevelRange(){
        Pokemon p = Pokedex.getRandomPokemon(3, 7);
        assertEquals("Pikachu",p.getName());
        assertTrue(p.getStats().getBaseLevel() >= 3);
        assertTrue(p.getStats().getBaseLevel() <= 7);
    }

    @Test
    public void spawnDNChange(){
        Pokedex.getRandomPokemon(1, 15);
        assertTrue(Pikachu.getStats().getBaseLevel() == 5);
    }

}