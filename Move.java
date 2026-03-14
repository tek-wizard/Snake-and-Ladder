public class Move {
    Board board;

    Move(Board board){
        this.board=board;
    }

    public void run(Player player,int diceNum){
        if(aboveMax(player,diceNum)) return;

        player.position+=diceNum;

        if(atSnakeMouth(player)){
            System.out.println("||  BITTEN BY SNAKE  ||");
            player.position=board.snakeMouth.get(player.position);
        }
        if(atLadderFeet(player)){
            System.out.println("||  CLIMBED UP A LADDER  ||");
            player.position=board.ladderFeet.get(player.position);
        }
    }



    //Rules

    // 1.Will the player go above hundred after this move
    public Boolean aboveMax(Player player,int diceNum){
        return player.position+diceNum > board.size*board.size;
    }

    // 2.Is player at snake's mouth
    public Boolean atSnakeMouth(Player player){
        return board.snakeMouth.containsKey(player.position);
    }

    // 3.Is player at ladder's feet
    public Boolean atLadderFeet(Player player){
        return board.ladderFeet.containsKey(player.position);
    }
}
