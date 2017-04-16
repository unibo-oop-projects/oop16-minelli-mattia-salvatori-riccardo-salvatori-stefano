package breakout.model;

/**
 * Enumeration to define the status of the Model.
 * 
 */
public enum GameStatus {
    /**
     * Player win if he complets all levels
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
     * The game is stopped
     */
    Stopped;
}
