/* encounters made as a tree; depending on win or loss, go down a specific set of encounters. 
this is the TREE BUILDER class for the tree. */

// when ready to use, add Encounters.buildRoute1() to the main method in Main.java (or where ever we go)
public class Encounters {
    public static EncounterTree buildRoute1() {
        Pokemon p1 = Pokedex.getRandomPokemon(2, 5);
        Pokemon p2 = Pokedex.getRandomPokemon(4, 8);
        Pokemon p3 = Pokedex.getRandomPokemon(1, 3);
        Pokemon p4 = Pokedex.getRandomPokemon(5, 8);
        Pokemon p5 = Pokedex.getRandomPokemon(6, 10);


        EncounterNode startNode = new EncounterNode(p1.getName() + " rustles in the grass...!", p1);
        EncounterNode win1 = new EncounterNode("A wild " + p2.getName() + " steps in your way!", p2);
        EncounterNode lose1 = new EncounterNode(p3.getName() + " emerges from the nearby cave...!", p3);
        EncounterNode winWin = new EncounterNode("A wild " + p4.getName() + " appears!", p4);
        EncounterNode winLoss = new EncounterNode("You stumble upon a " + p5.getName() + "!", p5);

        startNode.setWinNode(win1);
        startNode.setLoseNode(lose1);
        win1.setWinNode(winWin);
        win1.setLoseNode(winLoss);
        // EncounterNode lose1 has no children; leaf node (ENDS RUN) 

        return new EncounterTree(startNode);
        //Melani note: maybe we can do a if statement if we won a battle it would wait 4 sec and generate the next encounter
    }
}