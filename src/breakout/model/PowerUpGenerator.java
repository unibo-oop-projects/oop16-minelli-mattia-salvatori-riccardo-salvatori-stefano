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

    /**
     * Constructor for a power up generator
     * 
     * @param probability
     *            the probability(0-100) to generate a power up 
     */
    public PowerUpGenerator(final int probability) throws IllegalArgumentException  {
        if(probability<0 || probability>100){
            throw new IllegalArgumentException();
        }
        this.types = new ArrayList<>(Arrays.asList(
                PowerUpType.SpeedUP,
                PowerUpType.SpeedDown,
                PowerUpType.FireBall,
                PowerUpType.LifePlusOne,
                PowerUpType.LongBar,
                PowerUpType.ShortBar,
                PowerUpType.ThreeBall));
        this.probability = probability;
        System.out.println(types);
    }

    /**
     * Randomly generates a power up in the given position from all the possible power up
     * 
     * @param pos
     *            The position where the power up must spawn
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
