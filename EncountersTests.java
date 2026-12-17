import org.junit.Test;

import static org.junit.Assert.*;

import org.junit.Before;

public class EncountersTests {
    private EncounterTree encounters;

    @Before
    public void setup(){
        if (Pokedex.getPokedex() == null || Pokedex.getPokedex().isEmpty()) {
            main.generatePokemon();
        }
        encounters = Encounters.buildRoute1();

    }

    @Test
    public void encounterWinning(){
        EncounterNode win1 = encounters.getCurrentNode().getWinNode();
        assertTrue(encounters.forward(true));

        assertSame(win1, encounters.getCurrentNode());
        assertFalse(encounters.isFinished());

        EncounterNode winWin = win1.getWinNode();
        assertTrue(encounters.forward(true));
        assertSame(winWin, encounters.getCurrentNode());

        assertTrue(encounters.isFinished());
        assertFalse(encounters.forward(true));
        assertSame(winWin, encounters.getCurrentNode());


    }

    @Test
    public void ecounterLosing(){
        EncounterNode  lose1 = encounters.getCurrentNode().getLoseNode();
        assertFalse(encounters.isFinished());

        assertTrue(encounters.forward(false));

        EncounterNode loseNode = encounters.getCurrentNode();
        assertNotSame(lose1, loseNode);

        assertTrue(encounters.isFinished());
        assertFalse(encounters.forward(false));
        assertSame(loseNode, encounters.getCurrentNode());
    }

    @Test
    public void encounterWinThenLose() {
        EncounterNode win1 = encounters.getCurrentNode().getWinNode();
        EncounterNode winLoss = win1.getLoseNode();

        assertTrue(encounters.forward(true));
        assertTrue(encounters.forward(false));
        assertSame(winLoss, encounters.getCurrentNode());
        assertTrue(encounters.isFinished());
        assertFalse(encounters.forward(true));
    }
    
}