package breakout.model;

import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

/**
 * An abstract class that defines a particular game object with position and velocity in the 2D game space.
 * 
 */
public abstract class Sprite implements GameObject {

    private Point2D position;
    private Vector2D velocity;
    private BoundingBox bounds;

    /**
     * Constructor for an object living in the 2D space
     * The coordinates are associated with a standard Cartesian system (x , y).
     * 
     * @param position a position specified by Casrtesian coordinates (x , y)
     * @param velocity a vector specified by his x anf y component
     * @param bounds a rectangular bounds that describes the area occupied by the object
     */
    public Sprite(final Point2D position, final Vector2D velocity, final BoundingBox bounds) {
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
        this.velocity.setVector(x, y);
    }

    public Vector2D getVelocity() {
        return this.velocity;
    }
    
    /**
     * 
     * @return  the magnitude of the velocity vector
     */
    public double getSpeed(){
        return this.getVelocity().getMagnitude();
    }
    
    public void incSpeed(final int inc){
        this.getVelocity().setMagntude(this.getVelocity().getMagnitude() + inc);
    }


    /**
     * {@inheritDoc} according to the current position
     */
    public void setBounds(final double width, final double height) {
        this.bounds = new BoundingBox(this.position.getX(), this.position.getY(), width, height);
    }
    
    
    /**
     * {@inheritDoc}
     */
    public BoundingBox getBounds() {
        return this.bounds;
    }
    
    /**
     * {@inheritDoc}
     */
    public void update(final double time) {
        this.updatePosition(time);
        this.setBounds(getBounds().getWidth(), getBounds().getHeight());
    }

    /**
     * Update the position as a function of time
     * 
     * @param time time elapsed from the previous update
     */
    private void updatePosition(final double time) {
        this.setPosition(this.getPosition().getX() + this.getVelocity().getX() * time,
                this.getPosition().getY() + this.getVelocity().getY() * time);
    }
    
    /**
     * {@inheritDoc}
     */
    public boolean collidedWith(final GameObject object) {
        return this.getBounds().intersects(object.getBounds());
    }

    public abstract void render(final GraphicsContext gc);
    
    public String toString(){
        String s = " Position = " + this.position + " Velocity = " + this.velocity + " Bounds = " + this.bounds;
        return s;
    }

}
