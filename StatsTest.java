import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class StatsTest {
    private Stats stats;

    @Before
    public void init() {
        stats = new Stats(5, true);
    }

    @Test
    public void constructor() {
        assertEquals(5, stats.baseLevel);
        assertTrue(stats.canEvolve);
        assertTrue(stats.health >= 15 && stats.health <= 30);
        assertTrue(stats.attack >= 5 && stats.attack <= 10);
        // current HP should start out at full health
        assertEquals(stats.health, stats.getCurrentHP());
    }

    @Test
    public void generateStatsRanges() {
        int[][] ranges = {{5, 15, 30, 5, 10},
                        {6, 30, 55, 10, 20},
                        {10, 30, 55, 10, 20},
                        {11, 55, 70, 20, 30},
                        {15, 55, 70, 20, 30},
                        {16, 70, 100, 30, 40}};
        
        for(int[] r : ranges) {
                stats.generateStats(r[0]);
                assertTrue(stats.health >= r[1] && stats.health <= r[2]);
                assertTrue(stats.attack >= r[3] && stats.attack <= r[4]);
        }
    }

    @Test
    public void generateLevel() {
        // index 0
        assertEquals(5, Stats.generateLevel(0));

        // indexes 1-23
        for(int i = 1; i<=23; i++) {
                int level = Stats.generateLevel(i);
                assertTrue(level >= 6 && level <= 10);
        }

        // indexes 24 and up
        int[] indexes = {24, 30, 100};

        for(int i : indexes) {
                int level = Stats.generateLevel(i);
                assertTrue(level >= 11 && level <= 15);
        }
    }

    @Test
    public void isFainted() {
        // false
        assertEquals(false, stats.isFainted());

        // true
        stats.takeDamage(stats.getHealth());
        assertEquals(true, stats.isFainted());
    }

    @Test
    public void takeDamage() {
        int startHP = stats.getCurrentHP();
        stats.takeDamage(3);

        assertEquals(startHP-3, stats.getCurrentHP());
        assertEquals(startHP, stats.getHealth()); // max health remains unchanged

        // makes sure HP never goes negative
        stats.takeDamage(stats.getHealth()+500);
        assertEquals(0, stats.getCurrentHP());
    }

    @Test
    public void healAfterDamage() {
        stats.takeDamage(8);
        int hpBeforeHeal = stats.getCurrentHP();
        stats.heal();

        assertEquals(hpBeforeHeal + 10, stats.getCurrentHP());
    }

    @Test
    public void levelUp() {
        stats.levelUp();
        assertEquals(6, stats.getBaseLevel());

        stats.levelUp();
        stats.levelUp();
        assertEquals(8, stats.getBaseLevel());
    }

    @Test
    public void getters() {
        // set the values directly so the expected values are known
        stats.baseLevel = 7;
        stats.health = 40;
        stats.attack = 12;
        stats.canEvolve = false;

        assertEquals(7, stats.getBaseLevel());
        assertEquals(40, stats.getHealth());
        assertEquals(12, stats.getAttack());
        assertEquals(false, stats.getCanEvolve());
    }

    @Test
    public void toStringOutput() {
        stats.baseLevel = 7;
        stats.health = 40;
        stats.attack = 12;
        stats.canEvolve = false;

        String expected = "Stats [baseLevel = 7, health = 40, attack = 12, canEvolve = false]";
        assertEquals(expected, stats.toString());
    }
}