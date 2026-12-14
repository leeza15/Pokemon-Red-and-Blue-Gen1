import org.junit.Test;

import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.Before;

public class EncounterTreeTest {
    private EncounterTree tree;
    @Before 
    public void setup(){
        if (Pokedex.getPokedex() == null || Pokedex.getPokedex().isEmpty()) {
            main.generatePokemon();
        }

    }

    @Test
    public void isFoward(){
        EncounterNode next = tree.getCurrentNode().getWinNode();
        assertNotNull("Route 1 should continue after the first win", next);

        assertTrue(tree.forward(true));
        assertSame(next, tree.getCurrentNode());

        // Keep winning until there is nowhere left to go
        while (tree.forward(true)) {
        }
        EncounterNode last = tree.getCurrentNode();
        assertFalse(tree.forward(true));
        assertSame(last, tree.getCurrentNode());
    }

    @Test
    public void notFinished(){
        assertFalse("New tree shouldnt be finished", tree.isFinished());
        
    }

    @Test
    public void doPrintTree(){
        PrintStream out = System.out;

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        try {
            tree.printTree();
        } finally {
            System.setOut(out);
        }

        String expected = "start!!: " + tree.getCurrentNode().getDescription();
        assertTrue(output.toString().startsWith(expected));
    }
        
}
    
