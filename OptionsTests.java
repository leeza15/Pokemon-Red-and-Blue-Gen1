import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;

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
            if(pos >= data.length) return -1;
            int n = 0;
            while(n < len && pos < data.length) {
                b[off + n++] = data[pos++];
                if(data[pos - 1] == '\n') break;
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

    private Pokemon makePokemon(String name, int level, int attack) {
        Pokemon p = new Pokemon(name, new Stats(level, false));
        p.getStats().attack = attack;
        return p;
    }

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

    // enemy attack

    @Test
    public void enemyAttackDamagesPlayer() {
        enemy.getStats().attack = 4;
        int before = player.getStats().getCurrentHP();

        Options.enemyAttack(player, enemy);

        assertEquals(before - 4, player.getStats().getCurrentHP());
        assertTrue(testOut.toString().contains("Your Pokemon Health Now: " + (before - 4)));
    }

    // attack

    @Test
    public void attackEnemySurvivesReturnsFalseAndEnemyCounterattacks() {
        enemy.getStats().attack = 2;
        int playerBefore = player.getStats().getCurrentHP();

        boolean result = Options.attack(player, enemy);

        assertFalse(result);
        assertFalse(enemy.getStats().isFainted());
        assertEquals(playerBefore - 2, player.getStats().getCurrentHP());
        assertFalse(testOut.toString().contains("You Beat Them!"));
    }

    @Test
    public void attackKillsEnemyReturnsTrue() {
        player.getStats().attack = 1000;

        boolean result = Options.attack(player, enemy);

        assertTrue(result);
        assertTrue(enemy.getStats().isFainted());
        assertTrue(testOut.toString().contains("You Beat Them!"));
    }

    @Test
    // also shows the dead enemy doesn't counterattack: its attack is 1, so HP would be +9 if it did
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
    public void attackPlayerFaintsReturnsFalse() {
        enemy.getStats().attack = 1000;

        boolean result = Options.attack(player, enemy);

        assertFalse(result);
        assertTrue(player.getStats().isFainted());
        assertFalse(enemy.getStats().isFainted());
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

    // flee

    @Test
   public void fleeReturnsTrueAndPrintsMessage() {
    main.generatePokemon();

    boolean result = Options.flee();

    assertTrue(result);
    assertTrue(testOut.toString().contains("You fled from battle. A new wild enemy approaches!"));
}

    // switch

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

    // attempt catch

    // Catch.attempt() is random, so check whichever outcome happened.
    @Test
    public void attemptCatchOutcome() {
        enemy.getStats().attack = 2;
        int hpBefore = player.getStats().getCurrentHP();

        Options.attemptCatch(enemy);

        String output = testOut.toString();
        if(output.contains("Pokemon caught!")) {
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

    // Option menu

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
    }
}