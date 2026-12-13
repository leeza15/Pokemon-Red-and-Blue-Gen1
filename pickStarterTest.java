// import java.util.Arrays;
// import org.junit.Assert;
// import org.junit.Before;
// import org.junit.Test;

public class pickStarterTest {
    private pickStarter testStarteter;

    @Before
    public void init() {
        testStarteter = new pickStarter();
    }
    @Test
    public void rightKey(){
        int chosenKey = 1;

        assertTrue(
            "You must choose one of the keys 1, 2, or 3 to continue on your journey",
            Arrays.asList(1, 2, 3).contains(chosenKey)
        );
    }

    @Test
    public void wrongKey() {
        int chosenKey = 4;

        assertFalse(
            "You must choose one of the keys 1, 2, or 3 to continue on your journey",
            Arrays.asList(1, 2, 3).contains(chosenKey)
        );
    }
}