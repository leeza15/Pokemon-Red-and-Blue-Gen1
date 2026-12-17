import static org.junit.Assert.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.Before;
import org.junit.Test;


public class SwitchingTests {
    private ByteArrayOutputStream testOut;

    @Before
    public void init() {
        Store.getStores().clear();
        for(int i = 1; i <= 6; i++) {
            Store.getStores().add(new Pokemon("P" + i, new Stats(5, true)));
        }

        // capture what the program outputs
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));
    }

    // gives method its input
    private void switchWithInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Switching.switchPokemon();
    }

    // name of the Pokemon in a given slot (0-based)
    private String nameAt(int index) {
        return Store.getStores().get(index).getName();
    }

    @Test
    public void switchValidChoices() {
        for(int choice = 2; choice <= 6; choice++) {
            init();
            switchWithInput(choice + "\n");

            assertEquals("P" + choice, nameAt(0));
            assertEquals("P1", nameAt(choice - 1));
            assertEquals(6, Store.getStores().size());

            // every other slot should be unchanged
            for(int i = 1; i < 6; i++) {
                if (i != choice - 1) {
                    assertEquals("P" + (i + 1), nameAt(i));
                }
            }
        }
    }

    @Test
    public void switchPrompt() {
        switchWithInput("2\n");

        assertTrue(testOut.toString().contains("Which Pokemon do you want to switch to? (1-6)"));
    }

    @Test
    public void switchOutOfBounds() {
        switchWithInput("7\n0\n-1\n3\n");

        assertEquals("P3", nameAt(0));
        assertTrue(testOut.toString().contains("Invalid choice. Try again"));
    }

    @Test
    public void switchNonInteger() {
        switchWithInput("abc\n2.5\n4\n");

        assertEquals("P4", nameAt(0));
        assertEquals("P1", nameAt(3));
        assertTrue(testOut.toString().contains("Invalid choice. Try again"));
    }

    @Test
    public void switchPromptRepeatsOnInvalid() {
        switchWithInput("99\nabc\n2\n");

        String output = testOut.toString();
        int prompts = output.split("Which Pokemon do you want to switch to", -1).length - 1;
        assertEquals(3, prompts);
    }

    @Test
    public void switchChoiceOneIsInvalid() {
        switchWithInput("1\n2\n");

        assertTrue(testOut.toString().contains("Invalid choice. Try again"));
        assertEquals("P2", nameAt(0));
    }
}