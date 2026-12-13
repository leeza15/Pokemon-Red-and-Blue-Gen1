/* encounters made as a tree; depending on win or loss, go down a specific set of encounters. 
this is the TREE class for the tree. */

import java.util.*;

public class EncounterTree {
    // constructors:
    private EncounterNode root;
    private EncounterNode currentNode; // where player stands

    public EncounterTree(EncounterNode root) {
        this.root = root;
        this.currentNode = root;
    }

    public EncounterNode getCurrentNode() {
        return currentNode;
    }

    // moves to next encounter based on results of battle,
    // false if no encounter ( run's done ! :3c )
    public boolean forward(boolean playerWon) {
        EncounterNode next = playerWon ? currentNode.getWinNode() : currentNode.getLoseNode();
        if (next == null) {
            return false;
        }
        currentNode = next;
        return true;
    }

    public boolean isFinished() {
        return currentNode.hasEnded();
    }

    public void reset() {
        currentNode = root;
    }

    // printing tree for debugging purposes:
    public void printTree() {
        printTree(root, 0, "start!!");
    }

    private void printTree(EncounterNode node, int depth, String label) {
        if (node == null) {
            return;
        }
        String indent = "  ".repeat(depth);
        System.out.println(indent + label + ": " + node.getDescription());
        printTree(node.getWinNode(), depth + 1, "win");
        printTree(node.getLoseNode(), depth + 1, "lose");
    }
}