// import java.util.Arrays;
// import org.junit.Assert;
// import org.junit.Before;
// import org.junit.Test;

public class pickStarterTest {
    @Test
    public void rightKey() {
        int chosenKey = 1;

        if (!Arrays.asList(1, 2, 3).contains(chosenKey)) {
            return;
        }
    }

    @Test
    public void wrongKey() {
        int chosenKey = 4;

        if (Arrays.asList(1, 2, 3).contains(chosenKey)) {
            throw new AssertionError("You must choose one of the keys 1, 2, or 3 to continue on your journey,Try again: ");
        }
    }
}