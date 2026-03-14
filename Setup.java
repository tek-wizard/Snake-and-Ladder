import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Setup {
    static Scanner sc=new Scanner(System.in);
    
    public static int getNumOfPlayers(){
        while(true){
            System.out.println("\nHow many Player Would like to play(up to seven)");
            int num=sc.nextInt();

            if(num<2){
                System.out.println("WARNING: Atleast 2 players should play");
                continue;
            }
            if(num>7){
                System.out.println("WARNING: Atmost 7 players should play");
                continue;
            }
            return num;
        }
    }

    public static List<Player> setPlayers(int numOfPlayers){
        String[] colours={"RED","GREEN","BLUE","YELLOW","PINK","WHITE","BLACK"};
        int idx=0;
        List<Player> players=new ArrayList<>();
        while(idx<numOfPlayers){
            System.out.println("Player " + (idx+1) + " => Colour " + colours[idx]);
            players.add(new Player(Colour.valueOf(colours[idx])));
            idx++;
        }
        return players;
    }

    public static int getBoardSize(){
        System.out.println("The size of the board (SUGGESTED : between 8 to 15)");
        int size=sc.nextInt();
        return size;
    }
}
