    package breakout.model;

import breakout.model.physics.GameObject;

/**
 * An Interface that describes a Brick and it's behavior
 *
 */

public interface Brick extends GameObject {
    
    /**
     * @return the brick's life minus the number of hits taken
     */
    int getRemainingLife();
    
    /**
     * @return the point given by the destruction of the brick
     */
    int getBrickValue();
    
    /**
     * @return a brick type specified in the enum {@link BrickType}
     */
    BrickType getBrickType();
    
    /**
     * A method that must be called when the ball collide with a brick
     */
    void hit();
    
    /**
     * A method that tells you if the brick is destroyed or not
     * @return true if the brick is destoryed.<br/>
     *         false otherwise
     */
    boolean isDead();
    
}
