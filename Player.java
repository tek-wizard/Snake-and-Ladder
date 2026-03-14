public class Player {
    Colour colour;
    int position;
    int rank;

    Player(Colour colour){
        this.colour=colour;
        position=0;
        rank=0;
    }

    public Colour getColour(){
        return colour;
    }
}
