//import org.junit.Before;
import static org.junit.Assert.*;
import org.junit.Test;

public class EvolutionsTests {

    @Test
    public void pidgeyEvolvesAtLevel6() {
        Pokemon pidgey = new Pokemon("Pidgey", statsAtLevel(6));
        assertEquals("Pidgeotto", Evolutions.checkEvolution(pidgey).getName());
    }

    @Test
    public void pidgeyDoesNotEvolveBelowLevel6() {
        Pokemon pidgey = new Pokemon("Pidgey", statsAtLevel(5));
        assertEquals("Pidgey", Evolutions.checkEvolution(pidgey).getName());
    }

    private Stats statsAtLevel(int level) {
        return new Stats(level, true );
    }


}