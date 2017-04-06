package breakout.model;

import java.util.List;

import javafx.geometry.Point2D;
import javafx.scene.image.Image;

/**
 * An interface that defines the property of a Level.
 * 
 * @author Ste
 *
 */

public interface Level {

    void addBrick(final Brick b);

    void removeBrick(final Brick b);

    void addWall(final Wall w);

    void removeWall(final Wall w);

    void setBackground(final Image img);
    
    /**
     * 
     * @return the list of Bricks in the level
     */
    List<Brick> getBricks();
    
    /**
     * 
     * @return the list of Walls in the level
     */
    List<Wall> getWalls();

    /**
     * 
     * @return the starting speed of the Ball
     */
    int getBallSpeed();

    /**
     * 
     * @return the starting speed of the Bar
     */
    int getBarSpeed();
    
    /**
     * 
     * @return the starting position of the Ball
     */
    Point2D getBallStartingPosition();
    
    /**
     * 
     * @return the starting position of the Bar
     */
    Point2D getBarStartingPosition();

    
    Image getBackground();
}
