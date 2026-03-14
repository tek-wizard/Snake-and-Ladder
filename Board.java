
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Board {
    Map<Integer, Integer> snakeMouth;
    Map<Integer, Integer> ladderFeet;
    int size;

    public Board(int size) {
        this.size=size;
        snakeMouth=new HashMap<>();
        ladderFeet=new HashMap<>();

        // temporary sets
        Set<Integer> ladderEnd=new HashSet<>();
        Set<Integer> ladderStart=new HashSet<>();

        // ladders
        int numOfLadders=(int)(Math.random()*(10-6+1))+6;  //range- (max-min+1) + min
        while(numOfLadders>0){
            int start,end;
            while(true){
                start=(int)(Math.random()*(size*size-size))+1;

                if(!ladderFeet.containsKey(start)){
                    int row = (start - 1) / size;
                    int minLadderEnd = (row + 1) * size + 1;
                    if(minLadderEnd > size*size) continue;
                    end=(int)(Math.random()*(size*size-1 -minLadderEnd +1))+ minLadderEnd;

                    ladderFeet.put(start, end);

                    // add in sets
                    ladderEnd.add(end);
                    ladderStart.add(start);

                    break;
                }
            }

            numOfLadders--;
        }

        // Snakes
        int numOfSnakes=(int)(Math.random()*(10-6+1))+6;
        while(numOfSnakes>0){
            int start,end;
            while(true){
                start=(int)(Math.random()*(size*size-1 -(size+1) +1))+(size+1);

                if(ladderEnd.contains(start) || ladderStart.contains(start)) continue;

                if(!snakeMouth.containsKey(start)){
                    int maxSnakeEnd=size*(start/size);
                    end=(int)(Math.random()*(maxSnakeEnd))+ 1;

                    if(ladderStart.contains(end)) continue;

                    snakeMouth.put(start, end);

                    break;
                }
            }

            numOfSnakes--;
        }
    }

    
}
