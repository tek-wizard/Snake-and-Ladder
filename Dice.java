public class Dice {
    int min;
    int max;

    Dice(int min,int max){
        this.min=min;
        this.max=max;
    }

    public int roll(){
        return (int)(Math.random()*(max-min+1)+min);
    }
}
