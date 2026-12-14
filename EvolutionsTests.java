import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.assertEquals;

public class EvolutionsTests {


    @Test
    public void Evolvetest() throws Exception {
        Pokemon pidgey = new Pokemon();
        assertEquals("pidgeot", Evolutions.checkEvolution(pidgey));
    }
}