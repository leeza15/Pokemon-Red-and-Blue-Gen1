import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class EvolutionsTests {
    @Test
    public void Evolvetest() throws Exception {
        Pokemon pidgey = new Pokemon("pidgey");
        assertEquals("pidgeot", Evolutions.checkEvolution(pidgey));
    }
}