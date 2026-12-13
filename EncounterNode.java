/* encounters made as a tree; depending on win or loss, go down a specific set of encounters.
 this is the NODE class for the tree. */

import java.util.ArrayList;
import java.util.Random;

public class EncounterNode {
    // constructors: 
    private String encounterDescription;
    private Pokemon enemy;
    private EncounterNode winNode; // left node if player wins
    private EncounterNode loseNode; // right node if player loses

    public EncounterNode(String encounterDescription, Pokemon enemy) {
        this.encounterDescription = encounterDescription;
        this.enemy = enemy;
        this.winNode = null;
        this.loseNode = null;
    }
    
    public boolean hasEnded() {
        return winNode == null && loseNode == null;
    }

    // getters & setters:
    public String getDescription() {
        return encounterDescription;
    }
    public Pokemon getEnemy() {
        return enemy;
    }
    public EncounterNode getWinNode() {
        return winNode;
    }
    public EncounterNode getLoseNode() {
        return loseNode;
    }
    public void setWinNode(EncounterNode winNode) {
        this.winNode = winNode;
    }
    public void setLoseNode(EncounterNode loseNode) {
        this.loseNode = loseNode;
    }
    
}