package breakout.model;

import breakout.model.physics.BoundingBox;
import breakout.model.physics.GameObject;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

/**
 * An abstract class that defines a particular game object with position,
 * velocity and bounds in a 2D game space.
 * 
 */
public abstract class GameObjectImpl implements GameObject {

    private Point2D position;
    private Vector2D velocity;
    private BoundingBox bounds;

    /**
     * Constructor for an object living in the 2D space The coordinates are
     * associated with a standard Cartesian system (x , y).
     * 
     * @param position
     *            a position specified by Casrtesian coordinates (x , y)
     * @param velocity
     *            a vector specified by his x anf y component
     * @param bounds
     *            a rectangular bounds that describes the area occupied by the
     *            object
     */
    public GameObjectImpl(final Point2D position, final Vector2D velocity, final BoundingBox bounds) {
        this.position = position;
        this.velocity = velocity;
        this.bounds = bounds;
    }


    public void setPosition(final double x, final double y) {
        this.position = new Point2D(x, y);

    }

    public Point2D getPosition() {
        return this.position;
    }

    public void setVelocity(final double x, final double y) {
        this.velocity = Vector2D.valueOfCartesian(x, y);
    }

    public Vector2D getVelocity() {
        return this.velocity;
    }

    /**
     * @return the magnitude of the velocity vector
     */
    public double getSpeed() {
        return this.getVelocity().getMagnitude();
    }

    /**
     * Increse the magnitude of the velocity vector
     * 
     * @param inc
     *            the increment
     */
    public void incSpeed(final double inc) {
        this.getVelocity().setMagnitude(this.getSpeed() + inc);
    }
    
    /**
     * Set the magnitude of the velocity vector
     * @param s the new speed
     */
    public void setSpeed(final double s){
        this.getVelocity().setMagnitude(s);
    }

    /**
     * Changes the direction of the vertical component int the velocity vector
     */
    public void invertVelocityY() {
        this.setVelocity(this.getVelocity().getX(), -this.getVelocity().getY());
    }

    /**
     * Changes the direction of the horizontal component in the velocity vector
     */
    public void invertVelocityX() {
        this.setVelocity(-this.getVelocity().getX(), this.getVelocity().getY());
    }

    public void setBounds(final double width, final double height) {
        if (width < 0 || height < 0) {
            throw new IllegalArgumentException();
        } else {
            this.bounds = new BoundingBox(this.position.getX(), this.position.getY(), width, height);
        }
    }

    public BoundingBox getBounds() {
        return this.bounds;
    }
    
    /**
     * @return the width of the bounding box of this object
     */
    public double getWidth(){
        return this.getBounds().getWidth();
    }
    
    /**
     * @return the height of the bounding box of this object
     */
    public double getHeight(){
        return this.getBounds().getHeight();
    }

    public void update(final double time) {
        this.updatePosition(time);
        this.setBounds(getBounds().getWidth(), getBounds().getHeight());
    }

    /**
     * Update the position as a function of time
     * 
     * @param time
     *            time elapsed from the previous update
     */
    private void updatePosition(final double time) {
        this.setPosition(this.getPosition().getX() + this.getVelocity().getX() * time,
                this.getPosition().getY() + this.getVelocity().getY() * time);
    }

    public boolean collidedWith(final GameObject object) {
        return this.getBounds().intersects(object.getBounds());
    }

    public String toString() {
        return this.getClass().getName().substring(15).toUpperCase() + "\nPos:" + "(" + this.getPosition().getX() + ","
                + this.getPosition().getY() + ")" + "\nVel:" + this.getVelocity() + "\n";

    }

}
