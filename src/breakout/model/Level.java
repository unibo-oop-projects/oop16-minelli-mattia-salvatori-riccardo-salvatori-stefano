package breakout.model;

import java.util.List;

import breakout.view.Colors;
import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.util.Pair;

/**
 * An interface that defines the property of a Level.
 * 
 * @author Ste
 *
 */

public interface Level {

    void addBrick(final Brick b, final Colors color);

    void removeBrick(final Brick b);

    void addWall(final Wall w, final Colors color);

    void removeWall(final Wall w);

    void setBackground(final Image img);
    
    /**
     * @return the list of Bricks in the level
     */
    List<Brick> getBricks();
    
    /**
     * @return the list of Bricks in the level with their respective color
     */
    List<Pair<Brick,Colors>> getBricksWithColors();
    
    /**
     * 
     * @return the list of Walls in the level
     */
    List<Wall> getWalls();
    

    /**
     * @return the list of Walls in the level with their respective color
     */
    List<Pair<Wall,Colors>> getWallsWithColors();

    /**
     * 
     * @return the starting speed of the Ball
     */
    int getBallSpeed();

    /**
     * 
     * @return the starting speed of the Bar
     */
    int getPaddleSpeed();
    
    /**
     * 
     * @return the starting position of the Ball
     */
    Point2D getBallStartingPosition();
    
    /**
     * 
     * @return the starting position of the Bar
     */
    Point2D getPaddleStartingPosition();
    
    /**
     * @return an integer between 0 and 100 that defines the probabilty to generate a powerup when a brick is destroyed
     */
    int getPowerUpSpawnProbability();

    
    Image getBackground();
}
