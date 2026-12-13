import java.util.Scanner;


public class Options {

    private static boolean fightOver = false;
    private static boolean playerWon = false;

    public static boolean fight(Pokemon enemy) {
        fightOver = false;
        playerWon = false;
        while (true) {
            Option(enemy);


            if (fightOver) return playerWon; // fled/caught
            if (enemy.getStats().isFainted()) return true; // player won
            if (Store.getStores().get(0).getStats().isFainted()) {                
                return false; // player loses
            }
        }
    }

    public static void Option(Pokemon enemyPokemon){

        Scanner sc = new Scanner(System.in);
        
        System.out.println("1. Attack  ");
        System.out.println("2. Switch Pokemon  ");
        System.out.println("3. See Stats  ");
        System.out.println("4. Flee  ");
        System.out.print("5. Attempt Catch  ");

        if(!sc.hasNextInt()) {
            System.out.println("Please pick 1-5");
            sc.next();
        }

        int choice = sc.nextInt();
        if(choice < 1 || choice > 5) {
            System.out.println("Please pick 1-5");
            sc.next();
        }

        switch(choice) {
            case 1:
                attack(Store.getStores().get(0), enemyPokemon);
                break;

            case 2:
                switchPokemon(enemyPokemon);
                break;
        
            case 3:
                seeStats(enemyPokemon);
                break;

            case 4:
                flee();
                break;

            case 5:
                attemptCatch(enemyPokemon);
                break;
        }
    }


        
        
        //this class should let the player pick between 
        // - Fighting (subtracting your current pokemon's attack from the opposing pokemon's health)
        // - Switching (Switching to a new pokemon)
        // - See Stats (view current pokemon's stats)
        // - Flee (end game maybe save current data to a file)

        // public static int fight() { // do after attack method is finished
            // // our current pokemon attacks the enemy pokemon
            // attack(playerPokemon, enemy);
            // if (enemy.getStats().getHealth().isFainted()) return;

            // // enemy's turn to attack our current pokemon
            // attack(enemy, playerPokemon);
        
    

    public static boolean attack(Pokemon player, Pokemon enemy) { // False = Player Lost. True = Player won
        enemy.getStats().takeDamage(player.getStats().getAttack());
        System.out.println("Enemy Health Now: " + enemy.getStats().getCurrentHP());

        if(enemy.getStats().isFainted()) {
            System.out.println("You Beat Them!");
            player.getStats().levelUp();
            System.out.println("This pokemon's level is now: " + player.getStats().getBaseLevel());
            player.getStats().heal();
            Pokemon evolved = Evolutions.checkEvolution(player);
            Store.getStores().set(0, evolved);
            return true;
        }

        enemyAttack(player, enemy);

        if(player.getStats().isFainted()) {
            System.out.println("...");
            return false;
        }

        // switch pokemon and attack count as turns
        // see stats is not a turn
        // attempt catch fails, that counts as turn as you get attacked
        return false;
    }
            

    public static void enemyAttack(Pokemon player, Pokemon enemy) {
        player.getStats().takeDamage(enemy.getStats().getAttack());
        System.out.println("Your Pokemon Health Now: " + player.getStats().getCurrentHP());
    }

    public static void switchPokemon(Pokemon enemyPokemon) {
        if(Store.getStores().size() > 1 ){
            Switching.switchPokemon();
            enemyAttack(Store.getStores().get(0), enemyPokemon);
        } else{
            System.out.println("You do not have enough pokemon to switch.");
        }
        
        //TODO: implement switching logic, enemy attacks after switching
    }


    public static void seeStats(Pokemon enemyPokemon) {
        Stats yourStats = Store.getCurrentStats();
        Stats enemyStats = enemyPokemon.getStats();
        Pokemon currentPokemon = Store.getFirstPokemon();

        System.out.println("Your " + currentPokemon + "'s Stats:");
        System.out.println("Level: " + yourStats.getBaseLevel());
        System.out.println("Health: " + yourStats.getCurrentHP() + "/" + yourStats.getHealth());
        System.out.println("Attack: " + yourStats.getAttack());

        System.out.println("Enemy " + enemyPokemon + "'s Stats:");
        System.out.println("Level: " + enemyStats.getBaseLevel());
        System.out.println("Health: " + enemyStats.getCurrentHP() + "/" + enemyStats.getHealth());
        System.out.println("Attack: " + enemyStats.getAttack());
        
    }

    public static boolean flee() {
        fightOver = true;
        playerWon = false; // counts as loss
        System.out.println("You fled from battle. A new wild enemy approaches!");
        Pokemon enemy = Pokedex.getPokemon((int) (Math.random() * Pokedex.getPokedex().size()));
        return true;
    }

    public static void attemptCatch(Pokemon enemyPokemon){
        Catch attemptCatch = new Catch(null, null);
        if(attemptCatch.attempt()){
            System.out.println("Pokemon caught!");
            Store.addPokemon(enemyPokemon);
            fightOver = true;
            playerWon = true; // win
        } else{
            System.out.println("Failed to catch pokemon, skill issue");
            enemyAttack(Store.getStores().get(0), enemyPokemon);
        }

    } 
}
