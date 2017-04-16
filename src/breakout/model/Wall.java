package breakout.model;

import breakout.model.physics.BoundingBox;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

/**
 * A class that describes an uncrossable and undestroyable object with no speed.
 *
 */
public class Wall extends GameObjectImpl {
    
    //TODO define wall types
    @SuppressWarnings("unused")
    private enum Position {
        SIDE_WALL,

        UPPER_WALL;
    }
    

    /**
     * Constructor to create a {@link GameObjectImpl} for a Wall.
     * The velocity of this object is always set to 0.
     * 
     * @param x the x coordinate of the upperleft corner of it's rectangular bounds
     * @param y the y coordinate of the upperleft corner of it's rectangular bounds
     * @param width the width of the rectangular box that contains the wall
     * @param height the height of the rectangular box that contains the wall
     */
    public Wall(final double x, final double y, final double width, final double height) {
        super(new Point2D(x, y), Vector2D.ZERO, new BoundingBox(x, y, width, height));
    }


    @Override
    public void setVelocity(double x, double y) {
    }

    @Override
    public void incSpeed(double inc) {
    }


    @Override
    public void setSpeed(double s) {
    }

    @Override
    public void invertVelocityY() {
    }

    @Override
    public void invertVelocityX() {
    }

    

}
