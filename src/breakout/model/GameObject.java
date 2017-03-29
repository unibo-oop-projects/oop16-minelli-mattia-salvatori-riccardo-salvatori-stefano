package breakout.model;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;

/**
 * The main interface for every entity. Define default methods for all the
 * objects in the game.
 */

public interface GameObject {

    /**
     * Set the position of the object
     * 
     * @param position
     */

    void setPosition(final double x , final double y);

    /**
     * Getter for the position
     * 
     * @return Point2D
     */
    Point2D getPosition();

    /**
     * Set the velocity of the object
     * 
     * @param velocity
     */
    void setVelocity(final double x , final double y);

    /**
     * Getter for the velocity
     * 
     * @return Point2D
     */
    Point2D getVelocity();

    /**
     * 
     * @return Rectangle2D
     */
    Rectangle2D getBounds();

    /**
     * 
     * @param bounds
     */
    void setBounds(final double width , final double height);

    /**
     * Update the object
     * 
     * @param time
     */
    void update(final double time);

    /**
     * 
     * @param object
     * @return
     */
    boolean intersects(final GameObject object);

    /**
     * 
     * @param gc
     */
    void render(final GraphicsContext gc);

}
