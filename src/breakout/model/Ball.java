package breakout.model;

import java.util.Optional;

import breakout.model.physics.BounceHandler;
import breakout.model.physics.BoundingBox;
import breakout.model.physics.GameObject;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

/**
 * Defines the game object of the ball. 
 */
public class Ball extends AbstractGameObject {

    //For better movement management
    private Optional<GameObject> lastCollidedWith = Optional.empty();
    
    private BounceHandler<Ball> bouncer = BallBouncer.CLASSIC_BOUNCE;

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
    public Ball(final double x, final double y, final int speed, final double angle, final double radius) {
        super(new Point2D(x, y), Vector2D.valueOfPolar(speed, angle), new BoundingBox(x, y, radius * 2, radius * 2));

    }

    /**
     * The function to be called when the ball hits any object.
     * 
     * @param collided
     *            the object on which the ball has to bounce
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

}
