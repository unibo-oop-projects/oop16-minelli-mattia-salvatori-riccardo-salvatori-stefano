package breakout.model.entities;

import java.util.Optional;

import breakout.model.BallBouncer;
import breakout.model.physics.BounceHandler;
import breakout.model.physics.GameObject;
import breakout.model.physics.MyBoundingBox;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

/**
 * Defines the game object of the ball. 
 */
public class Ball extends AbstractGameObject {

    private Optional<GameObject> lastCollidedWith = Optional.empty();
    private BounceHandler<Ball> bouncer;

    /**
     * Constructor to create a Ball.
     *
     * @param x
     *            the x coordinate of the upperleft corner of it's rectangular
     *            bounds
     * @param y
     *            the y coordinate of the upperleft corner of it's rectangular
     *            bounds
     * @param speed
     *            the magnitude of the velocity vector
     * @param angle
     *            the angle of the velocity vector
     * @param radius
     *            the ball's radius
     */
    public Ball(final double x, final double y, final double speed, final double angle, final double radius) {
        super(new Point2D(x, y), Vector2D.valueOfPolar(speed, angle), new MyBoundingBox(x, y, radius * 2, radius * 2));
    }

    /**
     * Constructor.
     * 
     * @param p
     *            the position
     * @param v
     *            the velocity
     * @param radius
     *            the radius
     */
    public Ball(final Point2D p, final Vector2D v, final double radius) {
        super(p, v, new MyBoundingBox(p.getX(), p.getY(), radius * 2, radius * 2));
        this.bouncer =  BallBouncer.ADVANCED_BOUNCE;
    }

    /**
     * The function to be called when the ball hits any object.
     * 
     * @param collided
     *            the object on which the ball is bouncing
     */
    public void bounce(final GameObject collided) {
        if (!this.lastCollidedWith.equals(Optional.of(collided)) || !this.lastCollidedWith.isPresent()) {
            this.bouncer.computeBounce(this, collided);
            this.lastCollidedWith = Optional.of(collided);
        }
    }
    /**
     * @return true if this ball is on fire.<br/>
     *         false otherwise
     */
    public boolean isOnFire() {
        return this.bouncer.equals(BallBouncer.FIRE_BOUNCE);
    }

    /**
     * Set this ball with a particular bounce property defined in
     * {@link BallBouncer}.
     * 
     * @param bouncer
     *            the type of bounce to be set
     */
    public void setBounce(final BallBouncer bouncer) {
        this.bouncer = bouncer;
    }

    /**
     * Getter for the radius of the ball.
     * 
     * @return the radius of the ball
     */
    public double getRadius() {
        return this.getWidth() / 2;
    }



    @Override
    public String toString() {
        return super.toString() + (isOnFire() ? "IS ON FIRE" : "NORMAL");

    }


}