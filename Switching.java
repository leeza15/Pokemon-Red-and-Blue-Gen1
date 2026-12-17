import java.util.Scanner;
public class Switching {

    public static void switchPokemon(){
        Scanner in = new Scanner(System.in);
        Pokemon temp = null; 
        while(true){
            System.out.println("Which Pokemon do you want to switch to? (1-6)");
            System.out.println(Store.getStores());
            if(in.hasNextInt()){
                int choice = in.nextInt();
                if(choice == 2){
                    temp = Store.getStores().get(0);
                    Store.getStores().set(0, Store.getStores().get(choice - 1));
                    Store.getStores().set(choice - 1, temp);
                    break;
                }
                else if(choice == 3){
                    temp = Store.getStores().get(0);
                    Store.getStores().set(0, Store.getStores().get(choice - 1));
                    Store.getStores().set(choice - 1, temp);
                    break;
                }
                else if(choice == 4){
                    temp = Store.getStores().get(0);
                    Store.getStores().set(0, Store.getStores().get(choice - 1));
                    Store.getStores().set(choice - 1, temp);
                    break;
                }
                else if(choice == 5){
                    temp = Store.getStores().get(0);
                    Store.getStores().set(0, Store.getStores().get(choice - 1));
                    Store.getStores().set(choice - 1, temp);
                    break;
                }
                else if(choice == 6){
                    temp = Store.getStores().get(0);
                    Store.getStores().set(0, Store.getStores().get(choice - 1));
                    Store.getStores().set(choice - 1, temp);
                    break;
                }else{
                    System.out.println("Invalid choice. Try again");
                }
            }else{
                System.out.println("Invalid choice. Try again");
                in.next();
            }
        }
    }
}