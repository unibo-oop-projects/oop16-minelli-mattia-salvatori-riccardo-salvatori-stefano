package breakout.model;

/**
 * Functional interface for powerup effect.
 */
public interface PowerUpFunction {
    
    /**
     * This method that determines the function of the powerup on the game
     * 
     * @param model
     *            the model in which apply this function
     */
    void action(final AdvancedMode model);
}
