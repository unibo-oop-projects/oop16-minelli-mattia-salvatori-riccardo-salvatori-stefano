package breakout.model.entities;

import java.util.Optional;

import breakout.model.BallBouncer;
import breakout.model.physics.BounceHandler;
import breakout.model.physics.GameObject;
import breakout.model.physics.MyBoundingBox;
import javafx.geometry.Point2D;
import breakout.model.physics.Vector2D;

/**
 * Defines the game object of the ball.
 */
public class Ball extends AbstractGameObject {

    private Optional<GameObject> lastCollidedWith = Optional.empty();
    private BounceHandler<Ball> bouncer = BallBouncer.CLASSIC_BOUNCE;

    public Ball(final double x, final double y, final double speed, final double angle, final double radius) {
        super(new Point2D(x, y), Vector2D.valueOfPolar(speed, angle), new MyBoundingBox(x, y, radius * 2, radius * 2));
    } //TODO remove this constructor, only used in tests;

    /**
     * Constructor.
     * 
     * @param position
     *            the position where to create the ball
     * @param velocity
     *            the velocity vector of the ball
     * @param radius
     *            the balls's radius
     */
    public Ball(final Point2D position, final Vector2D velocity, final double radius) {
        super(position, velocity, new MyBoundingBox(position.getX(), position.getY(), radius * 2, radius * 2));
    }

    /**
     * The function to be called when the ball hits any object.
     * Compute the collision and update ball's position and velocity.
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
     * Tells if the ball is on fire.
     * @return true if this ball's boune type is {@link BallBouncer.FIRE_BOUNCE}.<br/>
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