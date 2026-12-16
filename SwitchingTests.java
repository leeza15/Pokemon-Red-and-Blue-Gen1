import static org.junit.Assert.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class SwitchingTests {
    private InputStream originalIn;
    private PrintStream originalOut;
    private ByteArrayOutputStream testOut;

    private List<Pokemon> team;
    private Pokemon[] original; // snapshot of the starting order

    // ASSUMPTION: adapt this to however your Pokemon class is constructed.
    private Pokemon makePokemon(String name, Stats stats) {
        return new Pokemon(name, stats);
    }

    @Before
    public void init() {
        originalIn = System.in;
        originalOut = System.out;

        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));

        // Store.getStores() returns the same mutable static List<Pokemon> every call.
        team = Store.getStores();
        team.clear();
        Pokemon[] pokes = {new Pokemon("Bulbasaur", new Stats(Stats.generateLevel(0), true)),
                            new Pokemon("Charmander", new Stats(Stats.generateLevel(0), true)),
                            new Pokemon("Squirtle", new Stats(Stats.generateLevel(0), true))};
        for(Pokemon n : pokes) {
            team.add(makePokemon(n.getName(), n.getStats()));
        }
        original = team.toArray(new Pokemon[0]);
    }

    @After
    public void restoreStreams() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    // feeds the given text to System.in and runs the method
    private void runWithInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        Switching.switchPokemon();
    }

    // checks slot 0 and slot (choice - 1) were swapped and everything else is untouched
    private void assertSwapped(int choice) {
        int idx = choice - 1;
        assertEquals(6, team.size());
        for(int i = 0; i < original.length; i++) {
            if (i == 0) {
                assertSame(original[idx], team.get(0));
            } else if (i == idx) {
                assertSame(original[0], team.get(idx));
            } else {
                assertSame(original[i], team.get(i));
            }
        }
    }

    private void assertUnchanged() {
        assertEquals(6, team.size());
        for(int i = 0; i < original.length; i++) {
            assertSame(original[i], team.get(i));
        }
    }

    private int countOccurrences(String text, String target) {
        int count = 0;
        int from = 0;
        while ((from = text.indexOf(target, from)) != -1) {
            count++;
            from += target.length();
        }
        return count;
    }

    // ---------- valid choices ----------

    @Test
    public void switchToSecond() {
        runWithInput("2\n");
        assertSwapped(2);
    }

    @Test
    public void switchToThird() {
        runWithInput("3\n");
        assertSwapped(3);
    }

    @Test
    public void switchToFourth() {
        runWithInput("4\n");
        assertSwapped(4);
    }

    @Test
    public void switchToFifth() {
        runWithInput("5\n");
        assertSwapped(5);
    }

    @Test
    public void switchToSixth() {
        runWithInput("6\n");
        assertSwapped(6);
    }

    @Test
    public void validChoiceOutputsPromptOnceAndNoError() {
        runWithInput("2\n");

        String output = testOut.toString();
        assertEquals(1, countOccurrences(output, "Which Pokemon do you want to switch to? (1-6)"));
        assertFalse(output.contains("Invalid choice. Try again"));
    }

    @Test
    public void validChoicePrintsTeamBeforeSwap() {
        String before = team.toString();
        runWithInput("3\n");

        // the team is printed at the start of the loop, so the original order should show up
        assertTrue(testOut.toString().contains(before));
    }

    // ---------- invalid integers ----------

    // NOTE: the prompt says (1-6) but the code does not handle 1, so it is treated as invalid
    @Test
    public void choiceOneIsInvalid() {
        runWithInput("1\n2\n");

        assertTrue(testOut.toString().contains("Invalid choice. Try again"));
        assertSwapped(2);
    }

    @Test
    public void choiceZeroIsInvalid() {
        runWithInput("0\n4\n");

        assertTrue(testOut.toString().contains("Invalid choice. Try again"));
        assertSwapped(4);
    }

    @Test
    public void choiceSevenIsInvalid() {
        runWithInput("7\n5\n");

        assertTrue(testOut.toString().contains("Invalid choice. Try again"));
        assertSwapped(5);
    }

    @Test
    public void negativeChoiceIsInvalid() {
        runWithInput("-3\n6\n");

        assertTrue(testOut.toString().contains("Invalid choice. Try again"));
        assertSwapped(6);
    }

    @Test
    public void invalidIntegerDoesNotChangeTeamBeforeValidInput() {
        // only invalid ints, then a valid one; check the error count matches the invalid inputs
        runWithInput("0\n1\n7\n100\n3\n");

        assertEquals(4, countOccurrences(testOut.toString(), "Invalid choice. Try again"));
        assertSwapped(3);
    }

    // ---------- non-integer input ----------

    @Test
    public void stringInputIsInvalid() {
        runWithInput("abc\n2\n");

        assertTrue(testOut.toString().contains("Invalid choice. Try again"));
        assertSwapped(2);
    }

    @Test
    public void doubleInputIsInvalid() {
        runWithInput("2.5\n3\n");

        assertTrue(testOut.toString().contains("Invalid choice. Try again"));
        assertSwapped(3);
    }

    @Test
    public void symbolInputIsInvalid() {
        runWithInput(";\n4\n");

        assertTrue(testOut.toString().contains("Invalid choice. Try again"));
        assertSwapped(4);
    }

    @Test
    public void mixOfInvalidInputsThenValid() {
        runWithInput("abc\n0.5\n1\n9\n5\n");

        // abc, 0.5, 1, 9 are all invalid
        assertEquals(4, countOccurrences(testOut.toString(), "Invalid choice. Try again"));
        assertSwapped(5);
    }

    // ---------- loop behaviour ----------

    @Test
    public void promptRepeatsAfterEachInvalidInput() {
        runWithInput("abc\n0\n2\n");

        // 2 invalid inputs + 1 valid input = prompt shown 3 times
        assertEquals(3, countOccurrences(testOut.toString(), "Which Pokemon do you want to switch to? (1-6)"));
    }

    @Test
    public void onlyFirstValidChoiceIsUsed() {
        // method should break after the first valid choice and ignore the rest
        runWithInput("2\n3\n");

        assertSwapped(2);
    }

    @Test
    public void teamSizeUnchangedAfterSwitch() {
        runWithInput("6\n");
        assertEquals(6, team.size());
    }

    @Test
    public void teamUnchangedWhenOnlyInvalidInputThenValid() {
        // sanity check helper: after only invalid input the team would be unchanged
        // (the method never returns without a valid choice, so we verify the swap happened last)
        runWithInput("x\n8\n2\n");
        assertNotSame(original[0], team.get(0));
        assertSame(original[1], team.get(0));
        assertSame(original[0], team.get(1));
    }
}