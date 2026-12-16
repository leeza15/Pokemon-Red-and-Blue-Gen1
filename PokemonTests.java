import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class PokemonTests {
    private Stats stats;
    private Pokemon pokemon;

    @Before
    public void init() {
        // generate a new pokemon for each test
        stats = new Stats(5, false);
        pokemon = new Pokemon("Bulbasaur", stats);
    }

    // ---------- constructor ----------

    @Test
    public void constructor() {
        assertEquals("Bulbasaur", pokemon.name);
        assertSame(stats, pokemon.stats);
    }

    @Test
    public void constructorDoesNotCopyStats() {
        // the pokemon holds the same Stats object, so battle damage shows up on both
        int before = stats.getCurrentHP();

        pokemon.getStats().takeDamage(3);

        assertEquals(before - 3, stats.getCurrentHP());
    }

    // Documents current behavior, no validation of the arguments
    @Test
    public void constructorAcceptsNullName() {
        Pokemon p = new Pokemon(null, stats);

        assertNull(p.getName());
        assertSame(stats, p.getStats());
    }

    @Test
    public void constructorAcceptsNullStats() {
        Pokemon p = new Pokemon("Pidgey", null);

        assertEquals("Pidgey", p.getName());
        assertNull(p.getStats());
    }

    @Test
    public void constructorAcceptsEmptyName() {
        Pokemon p = new Pokemon("", stats);

        assertEquals("", p.getName());
    }

    // ---------- getName ----------

    @Test
    public void getNameReturnsName() {
        assertEquals("Bulbasaur", pokemon.getName());
    }

    @Test
    public void getNameDifferentNames() {
        assertEquals("Charmander", new Pokemon("Charmander", stats).getName());
        assertEquals("Squirtle", new Pokemon("Squirtle", stats).getName());
    }

    @Test
    public void getNameIsCaseSensitive() {
        Pokemon p = new Pokemon("pikachu", stats);

        assertEquals("pikachu", p.getName());
        assertNotEquals("Pikachu", p.getName());
    }

    @Test
    public void getNameKeepsSpacesAndSymbols() {
        Pokemon p = new Pokemon("Mr. Mime", stats);

        assertEquals("Mr. Mime", p.getName());
    }

    // ---------- getStats ----------

    @Test
    public void getStatsReturnsSameStatsObject() {
        assertSame(stats, pokemon.getStats());
    }

    @Test
    public void getStatsReflectsLevelUp() {
        int before = pokemon.getStats().getBaseLevel();

        pokemon.getStats().levelUp();

        assertEquals(before + 1, pokemon.getStats().getBaseLevel());
    }

    @Test
    public void getStatsReflectsFainting() {
        pokemon.getStats().takeDamage(1000);

        assertTrue(pokemon.getStats().isFainted());
    }

    @Test
    public void pokemonDoNotShareStats() {
        Pokemon other = new Pokemon("Charmander", new Stats(5, false));
        int otherBefore = other.getStats().getCurrentHP();

        pokemon.getStats().takeDamage(5);

        assertNotSame(pokemon.getStats(), other.getStats());
        assertEquals(otherBefore, other.getStats().getCurrentHP());
    }

    // ---------- toString ----------

    @Test
    public void toStringReturnsName() {
        assertEquals("Bulbasaur", pokemon.toString());
    }

    @Test
    public void toStringMatchesGetName() {
        assertEquals(pokemon.getName(), pokemon.toString());
    }

    @Test
    public void toStringWithNullNameIsNull() {
        // documents CURRENT behavior: toString() returns null instead of a String like "null"
        Pokemon p = new Pokemon(null, stats);

        assertNull(p.toString());
    }

    @Test
    public void toStringUsedInStringConcatenation() {
        // Options and Switching print pokemon directly, so this is what the player sees
        assertEquals("Your Bulbasaur's Stats:", "Your " + pokemon + "'s Stats:");
    }

    @Test
    public void toStringUsedInListPrinting() {
        // Switching prints Store.getStores(), which uses toString on each element
        java.util.List<Pokemon> team = new java.util.ArrayList<>();
        team.add(pokemon);
        team.add(new Pokemon("Charmander", stats));
        team.add(new Pokemon("Squirtle", stats));

        assertEquals("[Bulbasaur, Charmander, Squirtle]", team.toString());
    }

    // ---------- equality ----------

    // Pokemon does not override equals/hashCode, so two Pokemon with the same name and stats
    // are still different objects. Store.getStores().contains(...) relies on this (identity).
    @Test
    public void equalsIsIdentityBased() {
        Pokemon same = new Pokemon("Bulbasaur", stats);

        assertEquals(pokemon, pokemon);
        assertNotEquals(pokemon, same);
    }

    @Test
    public void listContainsUsesIdentity() {
        java.util.List<Pokemon> team = new java.util.ArrayList<>();
        team.add(pokemon);

        assertTrue(team.contains(pokemon));
        assertFalse(team.contains(new Pokemon("Bulbasaur", stats)));
    }
}