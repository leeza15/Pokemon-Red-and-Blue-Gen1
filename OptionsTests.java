import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.NoSuchElementException;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class OptionsTests {
    private InputStream originalIn;
    private PrintStream originalOut;
    private ByteArrayOutputStream testOut;

    private List<Pokemon> team;
    private Pokemon player;
    private Pokemon enemy;

    /*
     * Options creates a NEW Scanner(System.in) every time Option() / switchPokemon() is called.
     * A normal ByteArrayInputStream would be swallowed whole by the first Scanner's buffer, so the
     * second call would see no input. This stream hands out one line per read(), which is how a real
     * console behaves, so several Scanners can read from it one after another.
     */
    private static class LineInputStream extends InputStream {
        private final byte[] data;
        private int pos = 0;

        LineInputStream(String s) {
            data = s.getBytes();
        }

        @Override
        public int read() {
            return pos < data.length ? data[pos++] : -1;
        }

        @Override
        public int read(byte[] b, int off, int len) {
            if (pos >= data.length) return -1;
            int n = 0;
            while (n < len && pos < data.length) {
                b[off + n++] = data[pos++];
                if (data[pos - 1] == '\n') break;
            }
            return n;
        }

        @Override
        public int available() {
            return 0;
        }
    }

    private void setInput(String input) {
        System.setIn(new LineInputStream(input));
    }

    // Stats' health/attack are random, so tests overwrite attack to get predictable damage.
    // (Health is random too, but every level 5 pokemon has at least 15 HP.)
    private Pokemon makePokemon(String name, int level, int attack) {
        Pokemon p = new Pokemon(name, new Stats(level, false));
        p.getStats().attack = attack;
        return p;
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

    // ASSUMPTION: Store.getStores() returns the same mutable static List<Pokemon> every call.
    @Before
    public void init() {
        originalIn = System.in;
        originalOut = System.out;
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));

        player = makePokemon("Bulbasaur", 5, 1);
        enemy = makePokemon("Pidgey", 5, 1);

        team = Store.getStores();
        team.clear();
        team.add(player);
        team.add(makePokemon("Charmander", 5, 1));
        team.add(makePokemon("Squirtle", 5, 1));
    }

    @After
    public void restoreStreams() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    // ---------- enemyAttack ----------

    @Test
    public void enemyAttackDamagesPlayer() {
        enemy.getStats().attack = 4;
        int before = player.getStats().getCurrentHP();

        Options.enemyAttack(player, enemy);

        assertEquals(before - 4, player.getStats().getCurrentHP());
        assertTrue(testOut.toString().contains("Your Pokemon Health Now: " + (before - 4)));
    }

    @Test
    public void enemyAttackCannotDropBelowZero() {
        enemy.getStats().attack = 1000;

        Options.enemyAttack(player, enemy);

        assertEquals(0, player.getStats().getCurrentHP());
        assertTrue(player.getStats().isFainted());
    }

    // ---------- attack ----------

    @Test
    public void attackDamagesEnemy() {
        player.getStats().attack = 3;
        int before = enemy.getStats().getCurrentHP();

        Options.attack(player, enemy);

        assertEquals(before - 3, enemy.getStats().getCurrentHP());
        assertTrue(testOut.toString().contains("Enemy Health Now: " + (before - 3)));
    }

    @Test
    public void attackEnemySurvivesReturnsFalseAndEnemyCounterattacks() {
        enemy.getStats().attack = 2;
        int playerBefore = player.getStats().getCurrentHP();

        boolean result = Options.attack(player, enemy);

        assertFalse(result);
        assertFalse(enemy.getStats().isFainted());
        assertEquals(playerBefore - 2, player.getStats().getCurrentHP());
        assertTrue(testOut.toString().contains("Your Pokemon Health Now: "));
        assertFalse(testOut.toString().contains("You Beat Them!"));
    }

    @Test
    public void attackKillsEnemyReturnsTrue() {
        player.getStats().attack = 1000;

        boolean result = Options.attack(player, enemy);

        assertTrue(result);
        assertTrue(enemy.getStats().isFainted());
        assertEquals(0, enemy.getStats().getCurrentHP());
        assertTrue(testOut.toString().contains("You Beat Them!"));
    }

    @Test
    public void attackKillLevelsUpAndHealsPlayer() {
        player.getStats().attack = 1000;
        int levelBefore = player.getStats().getBaseLevel();
        int hpBefore = player.getStats().getCurrentHP();

        Options.attack(player, enemy);

        assertEquals(levelBefore + 1, player.getStats().getBaseLevel());
        assertTrue(testOut.toString().contains("This pokemon's level is now: " + (levelBefore + 1)));
        // heal() adds 10 (it is not capped at max health)
        assertEquals(hpBefore + 10, player.getStats().getCurrentHP());
    }

    @Test
    public void attackKillDoesNotLetDeadEnemyCounterattack() {
        player.getStats().attack = 1000;
        enemy.getStats().attack = 5;
        int hpBefore = player.getStats().getCurrentHP();

        Options.attack(player, enemy);

        // only the +10 heal, no damage taken
        assertEquals(hpBefore + 10, player.getStats().getCurrentHP());
        assertFalse(testOut.toString().contains("Your Pokemon Health Now: "));
    }

    @Test
    public void attackKillKeepsActiveSlotFilled() {
        player.getStats().attack = 1000;
        int sizeBefore = team.size();

        Options.attack(player, enemy);

        // slot 0 is replaced by Evolutions.checkEvolution(player) (same pokemon if it cannot evolve)
        assertNotNull(Store.getStores().get(0));
        assertEquals(sizeBefore, Store.getStores().size());
    }

    @Test
    public void attackPlayerFaintsReturnsFalse() {
        enemy.getStats().attack = 1000;

        boolean result = Options.attack(player, enemy);

        assertFalse(result);
        assertTrue(player.getStats().isFainted());
        assertFalse(enemy.getStats().isFainted());
        assertTrue(testOut.toString().contains("..."));
    }

    // ---------- seeStats ----------

    @Test
    public void seeStatsPrintsBothPokemonsStats() {
        Pokemon strongEnemy = makePokemon("Pidgey", 8, 7);
        player.getStats().attack = 3;
        Stats ps = player.getStats();
        Stats es = strongEnemy.getStats();

        Options.seeStats(strongEnemy);

        String output = testOut.toString();
        assertTrue(output.contains("Your Bulbasaur's Stats:"));
        assertTrue(output.contains("Level: " + ps.getBaseLevel()));
        assertTrue(output.contains("Health: " + ps.getCurrentHP() + "/" + ps.getHealth()));
        assertTrue(output.contains("Attack: " + ps.getAttack()));

        assertTrue(output.contains("Enemy Pidgey's Stats:"));
        assertTrue(output.contains("Level: " + es.getBaseLevel()));
        assertTrue(output.contains("Health: " + es.getCurrentHP() + "/" + es.getHealth()));
        assertTrue(output.contains("Attack: " + es.getAttack()));
    }

    @Test
    public void seeStatsIsNotATurn() {
        int playerBefore = player.getStats().getCurrentHP();
        int enemyBefore = enemy.getStats().getCurrentHP();

        Options.seeStats(enemy);

        assertEquals(playerBefore, player.getStats().getCurrentHP());
        assertEquals(enemyBefore, enemy.getStats().getCurrentHP());
    }

    // ---------- flee ----------

    // ASSUMPTION: Pokedex is already populated, because flee() picks a random pokemon from it
    @Test
    public void fleeReturnsTrueAndPrintsMessage() {
        boolean result = Options.flee();

        assertTrue(result);
        assertTrue(testOut.toString().contains("You fled from battle. A new wild enemy approaches!"));
    }

    // ---------- switchPokemon ----------

    @Test
    public void switchPokemonWithOnlyOnePokemon() {
        team.clear();
        team.add(player);
        setInput("2\n");
        int hpBefore = player.getStats().getCurrentHP();

        Options.switchPokemon(enemy);

        assertTrue(testOut.toString().contains("You do not have enough pokemon to switch."));
        assertSame(player, team.get(0));
        // no switch happened, so no free enemy attack either
        assertEquals(hpBefore, player.getStats().getCurrentHP());
    }

    @Test
    public void switchPokemonSwapsAndEnemyAttacksNewActive() {
        Pokemon second = team.get(1);
        int secondBefore = second.getStats().getCurrentHP();
        int playerBefore = player.getStats().getCurrentHP();
        setInput("2\n");

        Options.switchPokemon(enemy);

        assertSame(second, team.get(0));
        assertSame(player, team.get(1));
        // enemy attack = 1
        assertEquals(secondBefore - 1, second.getStats().getCurrentHP());
        assertEquals(playerBefore, player.getStats().getCurrentHP());
    }

    // ---------- attemptCatch ----------

    // Catch.attempt() is random, so check whichever outcome happened.
    // (Injecting a Random or a Catch into Options would make this deterministic.)
    @Test
    public void attemptCatchOutcomeIsConsistent() {
        enemy.getStats().attack = 2;
        int hpBefore = player.getStats().getCurrentHP();

        Options.attemptCatch(enemy);

        String output = testOut.toString();
        if (output.contains("Pokemon caught!")) {
            assertTrue(Store.getStores().contains(enemy));
            assertFalse(output.contains("Failed to catch"));
            assertEquals(hpBefore, player.getStats().getCurrentHP());
        } else {
            assertTrue(output.contains("Failed to catch pokemon, skill issue"));
            assertFalse(Store.getStores().contains(enemy));
            // failed catch costs a turn
            assertEquals(hpBefore - 2, player.getStats().getCurrentHP());
        }
    }

    // ---------- Option (menu) ----------

    @Test
    public void optionPrintsMenu() {
        setInput("3\n");

        Options.Option(enemy);

        String output = testOut.toString();
        assertTrue(output.contains("1. Attack"));
        assertTrue(output.contains("2. Switch Pokemon"));
        assertTrue(output.contains("3. See Stats"));
        assertTrue(output.contains("4. Flee"));
        assertTrue(output.contains("5. Attempt Catch"));
    }

    @Test
    public void optionOneAttacks() {
        setInput("1\n");
        int before = enemy.getStats().getCurrentHP();

        Options.Option(enemy);

        assertEquals(before - 1, enemy.getStats().getCurrentHP());
    }

    @Test
    public void optionTwoWithOnePokemon() {
        team.clear();
        team.add(player);
        setInput("2\n");

        Options.Option(enemy);

        assertTrue(testOut.toString().contains("You do not have enough pokemon to switch."));
    }

    @Test
    public void optionTwoSwitchesEndToEnd() {
        Pokemon second = team.get(1);
        // first line goes to the menu, second line goes to Switching's prompt
        setInput("2\n2\n");

        Options.Option(enemy);

        assertSame(second, team.get(0));
        assertSame(player, team.get(1));
    }

    @Test
    public void optionThreeShowsStats() {
        setInput("3\n");

        Options.Option(enemy);

        assertTrue(testOut.toString().contains("Your Bulbasaur's Stats:"));
        assertTrue(testOut.toString().contains("Enemy Pidgey's Stats:"));
    }

    @Test
    public void optionFourFlees() {
        setInput("4\n");

        Options.Option(enemy);

        assertTrue(testOut.toString().contains("You fled from battle."));
    }

    @Test
    public void optionFiveAttemptsCatch() {
        setInput("5\n");

        Options.Option(enemy);

        String output = testOut.toString();
        assertTrue(output.contains("Pokemon caught!")
                || output.contains("Failed to catch pokemon, skill issue"));
    }

    @Test
    public void optionNonIntegerThenValidChoice() {
        setInput("abc\n1\n");
        int before = enemy.getStats().getCurrentHP();

        Options.Option(enemy);

        assertTrue(testOut.toString().contains("Please pick 1-5"));
        assertEquals(before - 1, enemy.getStats().getCurrentHP());
    }

    // Documents CURRENT behavior: an out of range number prints the error, then sc.next() eats the
    // following token, and nothing happens. Probably not intended - update when the code is fixed.
    @Test
    public void optionOutOfRangeSwallowsNextToken() {
        setInput("9\n1\n");
        int before = enemy.getStats().getCurrentHP();

        Options.Option(enemy);

        assertTrue(testOut.toString().contains("Please pick 1-5"));
        assertEquals(before, enemy.getStats().getCurrentHP());
    }

    // Documents CURRENT behavior: these crash instead of re-prompting
    @Test(expected = NoSuchElementException.class)
    public void optionOutOfRangeWithNoMoreInputThrows() {
        setInput("9\n");
        Options.Option(enemy);
    }

    @Test(expected = NoSuchElementException.class)
    public void optionNonIntegerWithNoMoreInputThrows() {
        setInput("abc\n");
        Options.Option(enemy);
    }

    // ---------- fight ----------

    @Test
    public void fightFleeReturnsFalse() {
        setInput("4\n");

        boolean result = Options.fight(enemy);

        assertFalse(result);
        assertTrue(testOut.toString().contains("You fled from battle."));
    }

    @Test
    public void fightPlayerWinsReturnsTrue() {
        player.getStats().attack = 1000;
        setInput("1\n");

        boolean result = Options.fight(enemy);

        assertTrue(result);
        assertTrue(enemy.getStats().isFainted());
    }

    @Test
    public void fightPlayerLosesReturnsFalse() {
        enemy.getStats().attack = 1000;
        setInput("1\n");

        boolean result = Options.fight(enemy);

        assertFalse(result);
        assertTrue(Store.getStores().get(0).getStats().isFainted());
    }

    @Test
    public void fightLoopsUntilFlee() {
        // round 1: attack (nobody dies), round 2: flee
        setInput("1\n4\n");
        int before = enemy.getStats().getCurrentHP();

        boolean result = Options.fight(enemy);

        assertFalse(result);
        assertEquals(before - 1, enemy.getStats().getCurrentHP());
        assertEquals(2, countOccurrences(testOut.toString(), "1. Attack"));
    }

    @Test
    public void fightLoopsUntilEnemyFaints() {
        // put the enemy at exactly 3 HP so it takes 3 attacks of 1 damage
        enemy.getStats().takeDamage(enemy.getStats().getCurrentHP() - 3);
        setInput("1\n1\n1\n");

        boolean result = Options.fight(enemy);

        assertTrue(result);
        assertEquals(3, countOccurrences(testOut.toString(), "1. Attack"));
        assertTrue(enemy.getStats().isFainted());
    }

    @Test
    public void seeStatsDoesNotEndFight() {
        // stats is not a turn, so the fight keeps going until the flee
        setInput("3\n4\n");

        boolean result = Options.fight(enemy);

        assertFalse(result);
        assertEquals(2, countOccurrences(testOut.toString(), "1. Attack"));
        assertTrue(testOut.toString().contains("Enemy Pidgey's Stats:"));
    }

    @Test
    public void fightResetsStateBetweenFights() {
        // first fight ends with a flee (fightOver = true internally)
        setInput("4\n");
        assertFalse(Options.fight(enemy));

        // second fight should start fresh and be winnable
        Pokemon enemy2 = makePokemon("Rattata", 5, 1);
        Store.getStores().get(0).getStats().attack = 1000;
        setInput("1\n");

        assertTrue(Options.fight(enemy2));
    }
}