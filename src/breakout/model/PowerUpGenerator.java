package breakout.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import javafx.geometry.Point2D;

/**
 * Class that handle power up spawns during the game
 *
 */
public class PowerUpGenerator {
    
    private List<PowerUpType> types;
    private int probability;
    
    public PowerUpGenerator(final int probability){
            this.types = new ArrayList<>(Arrays.asList(PowerUpType.LongBar , PowerUpType.SpeedDown));
            this.probability = probability;
            System.out.println(types);
    }
    
    
    
    /**
     * Randomly generates a power up in the given position 
     * @param brick The destoyed brick 
     * @return A spefic power up 
     */
    public Optional<PowerUp> generateFrom(final Point2D pos){
        Random r = new Random();
        int i = r.nextInt(100);
        if(this.probability > i ){
            return Optional.of(new PowerUp(this.types.get(r.nextInt(this.types.size())), pos));
        } else {
            return Optional.empty();
        }
        
    }
    
    

}
