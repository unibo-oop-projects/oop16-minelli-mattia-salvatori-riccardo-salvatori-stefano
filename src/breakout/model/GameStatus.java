package breakout.model;

/**
 * Enumeration to define the status of the Model.
 * 
 */
public enum GameStatus {
    /**
     * Player win if all bricks are destroyed
     */
    Won,
    /**
     * The game is over when the player loose all his lives
     */
    Over,
    /**
     * The game is running.
     */
    Running,
    
    /**
     * 
     */
    Stopped;
}
