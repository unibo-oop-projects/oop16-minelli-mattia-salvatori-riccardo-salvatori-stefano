package breakout.model;

import javafx.scene.paint.Color;

/**
 * An Interface that describes a Brick and it's behavior
 *
 */

public interface Brick extends GameObject {
    
    /**
     * 
     * @return the brick's life minus the number of hits taken
     */
    int getRemainingLife();
    
    /**
     * 
     * @return the point given by the destruction of the brick
     */
    int getBrickValue();
    
    /**
     * 
     * @return a brick type specified in the enum {@link BrickType}
     */
    BrickType getBrickType();
    
    /**
     * 
     * @return the specific color of that brick
     */
    Color getBrickColor();
    
    /**
     * A function that must be called when the ball collide with a brick
     */
    void hit();
    
    /**
     * 
     * @return whether the brick is destroyed or not
     */
    boolean isDead();
    
}
