import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class EncounterNodeTests {
    private EncounterNode node;
    private Pokemon enemy;

    @Before
    public void init() { // generates new node for tests
        enemy = new Pokemon("Bulbasaur", new Stats(Stats.generateLevel(0), true));
        node = new EncounterNode("A wild Bulbasaur appeared!", enemy);
    }

    @Test
    public void constructor() {
        assertEquals("A wild Bulbasaur appeared!", node.getDescription());
        assertSame(enemy, node.getEnemy());
        assertNull(node.getWinNode());
        assertNull(node.getLoseNode());
    }

    @Test
    public void getDescription() {
        assertEquals("A wild Bulbasaur appeared!", node.getDescription());
    }

    @Test
    public void getEnemy() {
        assertSame(enemy, node.getEnemy());
    }

    @Test
    public void setWinNode() {
        EncounterNode win = new EncounterNode("You won!", enemy);
        node.setWinNode(win);

        assertSame(win, node.getWinNode());
        // setting the win node shouldn't touch the lose node
        assertNull(node.getLoseNode());
    }

    @Test
    public void setLoseNode() {
        EncounterNode lose = new EncounterNode("You lost...", enemy);
        node.setLoseNode(lose);

        assertSame(lose, node.getLoseNode());
        // setting the lose node shouldn't touch the win node
        assertNull(node.getWinNode());
    }

    @Test
    public void setNodesOverwrite() {
        EncounterNode first = new EncounterNode("First", enemy);
        EncounterNode second = new EncounterNode("Second", enemy);

        node.setWinNode(first);
        node.setWinNode(second);
        assertSame(second, node.getWinNode());

        node.setLoseNode(first);
        node.setLoseNode(second);
        assertSame(second, node.getLoseNode());
    }

    @Test
    public void setNodesToNull() {
        node.setWinNode(new EncounterNode("Win", enemy));
        node.setLoseNode(new EncounterNode("Lose", enemy));

        node.setWinNode(null);
        node.setLoseNode(null);

        assertNull(node.getWinNode());
        assertNull(node.getLoseNode());
    }

    @Test
    public void hasEndedNoChildren() {
        assertEquals(true, node.hasEnded());
    }

    @Test
    public void hasEndedWithChildren() {
        // only win node
        node.setWinNode(new EncounterNode("Win", enemy));
        assertEquals(false, node.hasEnded());

        // both nodes
        node.setLoseNode(new EncounterNode("Lose", enemy));
        assertEquals(false, node.hasEnded());

        // only lose node
        node.setWinNode(null);
        assertEquals(false, node.hasEnded());
    }

    @Test
    public void hasEndedAfterRemovingChildren() {
        node.setWinNode(new EncounterNode("Win", enemy));
        node.setLoseNode(new EncounterNode("Lose", enemy));
        assertFalse(node.hasEnded());

        node.setWinNode(null);
        node.setLoseNode(null);
        assertTrue(node.hasEnded());
    }

    @Test
    public void treeTraversal() {
        // build a small tree: root -> win -> winWin, root -> lose
        EncounterNode win = new EncounterNode("Win", enemy);
        EncounterNode lose = new EncounterNode("Lose", enemy);
        EncounterNode winWin = new EncounterNode("Win again", enemy);

        node.setWinNode(win);
        node.setLoseNode(lose);
        win.setWinNode(winWin);

        assertSame(winWin, node.getWinNode().getWinNode());
        assertTrue(node.getWinNode().getWinNode().hasEnded());
        assertTrue(node.getLoseNode().hasEnded());
        assertFalse(node.getWinNode().hasEnded());
    }
}