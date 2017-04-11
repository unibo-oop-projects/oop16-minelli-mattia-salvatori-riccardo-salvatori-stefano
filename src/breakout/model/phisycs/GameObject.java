package breakout.model.phisycs;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

/**
 * The main interface that defines default methods for all the objects in the
 * game.
 */

public interface GameObject {

    /**
     * Set the position of the object
     * 
     * @param x
     *            the x coordinate
     * @param y
     *            the y coordinate
     */

    void setPosition(final double x, final double y);

    /**
     * Getter for the position
     * 
     * @return Point2D
     */
    Point2D getPosition();

    /**
     * Set the velocity of the object
     * 
     * @param x
     *            the x component of the vector
     * @param y
     *            the y component of the vector
     */
    void setVelocity(final double x, final double y);

    /**
     * Getter for the velocity
     * 
     * @return A Vector2D rappresenting the velocity vector
     */
    Vector2D getVelocity();

    /**
     * Getter for the bounding box
     * 
     * @return BoundingBox
     */
    BoundingBox getBounds();

    /**
     * Set a bounding box
     * 
     * @param bounds
     */
    void setBounds(final double width, final double height);

    /**
     * Update the object as a function of time
     * 
     * @param time
     *            time elapsed from a previous update
     */
    void update(final double time);

    /**
     * Check if two object collide with eachother
     * 
     * @param object
     * @return true if the two objects collide false otherwise
     */
    boolean collidedWith(final GameObject object);

    /**
     * 
     * @param gc
     */
    void render(final GraphicsContext gc);

}
