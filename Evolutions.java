import java.util.Map;
import java.util.HashMap;
public class Evolutions {

    static final Map<String, Object[]> Evolve = new HashMap<>();

    static{  
            Evolve.put("Bulbasaur", new Object[]{"Ivysaur", 6});
            Evolve.put("Charmander", new Object[]{"Charmeleon", 6});
            Evolve.put("Squirtle", new Object[]{"Wartortle", 6});
            Evolve.put("Caterpie", new Object[]{"Metapod", 6});
            Evolve.put("Weedle", new Object[]{"Kakuna", 6});
            Evolve.put("Pidgey", new Object[]{"Pidgeotto", 6});
            Evolve.put("Rattata", new Object[]{"Raticate", 6});
            Evolve.put("Spearow", new Object[]{"Fearow", 6});
            Evolve.put("Ekans", new Object[]{"Arbok", 6});
            Evolve.put("Pikachu", new Object[]{"Raichu", 6});
            Evolve.put("Sandshrew", new Object[]{"Sandslash", 6});
            Evolve.put("Nidoran♀", new Object[]{"Nidorina", 6}); }

    public static Pokemon checkEvolution(Pokemon p){
        Object[] next = Evolve.get(p.getName());
        if(next == null){
            return p;
        }
        if(p.getStats().getBaseLevel() < (int)next[1]){
            return p;
        }
        System.out.println("Your " + p.getName() + " evolved into a " + next[0]);
        return new Pokemon((String) next[0], p.getStats());

    }
    

}