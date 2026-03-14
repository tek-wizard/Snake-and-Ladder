import java.util.List;
import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        //Board
        int size=Setup.getBoardSize();
        Board board=new Board(size);
        
        //Dice
        Dice dice=new Dice(1,6);
        
        //Move
        Move move=new Move(board);
        
        //Player
        int numOfPlayers=Setup.getNumOfPlayers();
        List<Player> players=Setup.setPlayers(numOfPlayers);
        
        // Scanner for input
        Scanner sc=new Scanner(System.in);

        int currentOpenRank=1;

        while(currentOpenRank<numOfPlayers){
            for(Player player:players){
                // if has already won then go to next player
                if(player.rank!=0) continue;

                System.out.print("\n"+player.getColour()+"'s turn. Press enter to roll the dice\n>");
                sc.nextLine();

                int value=dice.roll();
                System.out.println("Dice rolled to "+value);
                move.run(player,value);

                System.out.println(player.getColour()+" moved to =>" + player.position);

                if(player.position==size*size){
                    player.rank=currentOpenRank++;
                    System.out.println("\n !! "+player.getColour()+" won !! (Rank: " + player.rank + ")");
                }

                if(currentOpenRank==numOfPlayers){
                    break;
                }
            }
        }

        System.out.println("\n----- Results -----\n");
        for(Player player:players){
            if(player.rank==0) player.rank=currentOpenRank;
            System.out.println(player.getColour()+": RANK "+player.rank);
        }
    }
}
