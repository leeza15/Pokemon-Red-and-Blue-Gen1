import java.util.Random;

class Stats{
    static Random rand = new Random();
    int baseLevel, health, attack;
    boolean canEvolve;

    public Stats(int baseLevel, boolean canEvolve) {
        this.baseLevel = baseLevel;
        this.canEvolve = canEvolve;
        generateStats(baseLevel);
        currentHP = health;
    }

    public void generateStats(int baseLevel) {
        if(baseLevel <= 5){
            health = rand.nextInt(15, 30+1);
            attack = rand.nextInt(5, 10+1);
        } else if(baseLevel <= 10 && baseLevel > 5){
            health = rand.nextInt(30, 55+1);
            attack = rand.nextInt(10, 20+1);
        } else if(baseLevel <= 15 && baseLevel > 10){
            health = rand.nextInt(55, 70+1);
            attack = rand.nextInt(20, 31);
        } else{
            health = rand.nextInt(70, 100+1);
            attack = rand.nextInt(30, 41);
        }
    }

    public static int generateLevel(int index) {
        Random rand = new Random();

        // if (index == 11) {
        //     return rand.nextInt(1, 6);  // Levels 1-5
        // } 
        if(index == 0){
            return 5;
        }
        else if (index <= 23) {
            return rand.nextInt(6, 11); // Levels 6-10
        } 
        else {
            return rand.nextInt(11, 16); // Levels 11-15
        }
    }

    public int getHealth(){
        return health;
    }

    public int getBaseLevel(){
        return baseLevel;
    }

    public int getAttack(){
        return attack;
    }

    public boolean getCanEvolve(){
        return canEvolve;
    }

    // for fighting, we need to keep track of the current HP of the Pokemon
    private int currentHP = health;
    public boolean isFainted() {
        return currentHP <= 0;
    }

    // shows current HP (mid-battle)
    public int getCurrentHP() 
    {
        return currentHP;
    }

    public void heal(){
        currentHP += 10;
    }
    // records damage taken in battles
    public void takeDamage(int dmg) {
        currentHP = Math.max(0, currentHP-dmg);
    }

    // records when pokemon levels up
    public void levelUp() {
        baseLevel++;
    }

    @Override
    public String toString() {
        return "Stats [baseLevel = " + baseLevel + ", health = " + health
                + ", attack = " + attack + ", canEvolve = " + canEvolve + "]";
    }
}