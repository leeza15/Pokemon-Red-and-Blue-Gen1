import org.junit.Test;
//import org.junit.Before;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

public class EvolutionsTests {


    @Test
    public void Evolvetest(){
        Pokemon pidgey = new Pokemon("Pidgey", statsAtLevel(6));
        assertEquals("pidgeot", Evolutions.checkEvolution(pidgey));
    }

    @Test
    public void pidgeyDoesNotEvolveBelowLevel6() {
        Pokemon pidgey = new Pokemon("Pidgey", statsAtLevel(5));
        assertSame(pidgey, Evolutions.checkEvolution(pidgey));
    }

    private Stats statsAtLevel(int level) {
        // Build your stats object here with the given base level
        throw new UnsupportedOperationException("fill this in");
    }


}