import org.junit.Test;

import static org.junit.Assert.*;

import java.util.Random;

import org.junit.Before;

public class StoreTest{
    private Pokemon first;
    private Pokemon second;

    private Pokemon newPokemon(String name){
        return new Pokemon(name, null);
    }

    private Random fixedRoll(int roll){
        return new Random(){
        @Override
        public int nextInt(int origin,int bound){return roll;}};
    }

    @Before
    public void storeTest(){
        Store.getStores().clear();
        first = newPokemon("Pikachu");
        second = newPokemon("Bulbasaur");
    }


    @Test
    public void storingFirstPokemon(){
        Store.addPokemon(first);
        Store.addPokemon(second);

        assertEquals(2, Store.getStores().size());
        assertSame(first, Store.getFirstPokemon());
    }

    @Test
    public void testCurrentStats(){
        Store.addPokemon(first);
        Store.addPokemon(second);

        assertSame(first.getStats(), Store.getCurrentStats());

    }

    @Test
    public void testAttempt(){
        assertTrue(new Catch(first, fixedRoll(0)).attempt());
        assertTrue(new Catch(first, fixedRoll(49)).attempt());
        assertFalse(new Catch(first, fixedRoll(50)).attempt());

        assertFalse(new Catch(first, fixedRoll(99)).attempt());

    }

    @Test
    public void testgetPokemon(){
        Catch attempt = new Catch(first, new Random());

        assertSame(first, attempt.getPokemon());
    }
}