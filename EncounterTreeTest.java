import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class EncounterTreeTest {
    private EncounterTree tree;
    private EncounterNode root, winChild, loseChild, winWin;

    @Before
    public void setup() {
        root = new EncounterNode("first fight", null);
        winChild  = new EncounterNode("second fight (won first)", null);
        loseChild = new EncounterNode("game over (lost first)", null);
        winWin = new EncounterNode("victory", null);

        root.setWinNode(winChild);
        root.setLoseNode(loseChild);
        winChild.setWinNode(winWin);

        tree = new EncounterTree(root);
    }

    @Test
    public void startsAtRoot() {
        assertSame(root, tree.getCurrentNode());
    }

    @Test
    public void forward() {
        // win goes to win node
        assertTrue(tree.forward(true));
        assertSame(winChild, tree.getCurrentNode());

        tree.reset();
        
        // lose goes to lose node
        assertTrue(tree.forward(false));
        assertSame(loseChild, tree.getCurrentNode());
    }

    @Test
    public void forwardFalseAndStays() {
        while (tree.forward(true)) { }
        assertSame(winWin, tree.getCurrentNode());
        assertFalse(tree.forward(true));
        assertFalse(tree.forward(false));
        assertSame(winWin, tree.getCurrentNode());
    }

    @Test
    public void forwardMissingBranchFalse() {
        tree.forward(true); // now at winChild
        assertFalse(tree.forward(false)); // no lose node there
        assertSame(winChild, tree.getCurrentNode());
    }

    @Test
    public void notFinishedAtStart() {
        assertFalse(tree.isFinished());
    }

    @Test
    public void finishedAtLeaf() {
        tree.forward(false);
        assertTrue(tree.isFinished());
    }

    @Test
    public void resetReturnsToRoot() {
        tree.forward(true);
        tree.reset();
        assertSame(root, tree.getCurrentNode());
    }

    @Test
    public void printTreeStartsWithRoot() {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        try {
            tree.printTree();
        } finally {
            System.setOut(original);
        }
        String out = output.toString();
        assertTrue(out.startsWith("start!!: first fight"));
        assertTrue(out.contains("win: second fight (won first)"));
        assertTrue(out.contains("lose: game over (lost first)"));
    }
}