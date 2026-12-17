//import org.junit.Before;
import static org.junit.Assert.*;
import org.junit.Test;

public class EvolutionsTests {

    @Test
    public void Evolvetest(){
        Pokemon pidgey = new Pokemon("Pidgey", statsAtLevel(6));
        assertEquals("pidgeot", Evolutions.checkEvolution(pidgey));
    }

    @Test
    public void pidgeyDoesNotEvolveBelowLevel6() {
        Pokemon pidgey = new Pokemon("Pidgey", statsAtLevel(5));
        assertEquals("pidgey", Evolutions.checkEvolution(pidgey));
    }

    private Stats statsAtLevel(int level) {
        Stats stats = new Stats();
        return stats;
    }


}