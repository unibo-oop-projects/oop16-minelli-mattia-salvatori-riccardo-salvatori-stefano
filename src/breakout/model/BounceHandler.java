package breakout.model;

import javafx.geometry.Point2D;

/**
 * A utiliy class that handle the collsion between a ball and a generic game
 * object
 *
 */
public class BounceHandler {

    private Ball ball;
    private GameObject collided;

    public BounceHandler(Ball ball) {
        this.ball = ball;
    };

    /**
     * Computes a ball bounce on a game object. If the colliding object is a bar
     * it changes the velocity vector of the ball according to the method
     * {@link #barBounce()}
     * 
     * @param ball
     *            the bouncing ball
     * @param collided
     *            the object colliding with the ball
     */
    public void computeBounce(final GameObject collided) {
        this.collided = collided;
        if (collided instanceof Bar) {
            this.barBounce();
        } else {
            if (Math.abs(this.overlapX(ball, collided)) < Math.abs(this.overlapY(ball, collided))) {
                ball.invertVelocityX();
            } else {
                ball.invertVelocityY();
            }
        }
    }

    /**
     * Defines the function that modifies the velocity vector of a ball
     * colliding with a bar
     */
    private void barBounce() {
        final double dist = this.ball.getPosition().getX()
                - (this.collided.getPosition().getX() + this.collided.getBounds().getWidth() / 2);
        double exitAngle;
        if (Math.abs(dist) < 16.25) {
            exitAngle = dist < 0 ? Math.toRadians(71.25) : Math.toRadians(108.75);
        } else if (Math.abs(dist) < 32.5) {
            exitAngle = dist < 0 ? Math.toRadians(52.5) : Math.toRadians(127.5);
        } else if (Math.abs(dist) < 48.75) {
            exitAngle = dist < 0 ? Math.toRadians(33.75) : Math.toRadians(146.25);
        } else {
            exitAngle = dist < 0 ? Math.toRadians(15) : Math.toRadians(165);
        }
        this.ball.getVelocity().setAngle(exitAngle);
        this.ball.setVelocity(-(this.ball.getSpeed() * Math.cos(exitAngle)),
                -(this.ball.getSpeed() * Math.sin(exitAngle)));
    }

    /**
     * 
     * @param b
     * @param o
     * @return
     */
    private double overlapX(final Ball b, final GameObject o) {
        final Point2D upLeft = b.getPosition();
        final Point2D upRight = new Point2D(upLeft.getX() + b.getBounds().getWidth(), upLeft.getY());
        final Point2D bottomRight = new Point2D(b.getBounds().getMaxX(), b.getBounds().getMaxY());
        if (o.getBounds().contains(upRight) || o.getBounds().contains(bottomRight)) {
            return upRight.getX() - o.getBounds().getMinX();
        } else {
            return o.getBounds().getMaxX() - upLeft.getX();
        }
    }

    /**
     * 
     * @param b
     * @param o
     * @return
     */
    private double overlapY(final Ball b, final GameObject o) {
        final Point2D upLeft = b.getPosition();
        final Point2D upRight = new Point2D(upLeft.getX() + b.getBounds().getWidth(), upLeft.getY());
        final Point2D bottomRight = new Point2D(b.getBounds().getMaxX(), b.getBounds().getMaxY());
        if (o.getBounds().contains(upRight) || o.getBounds().contains(upLeft)) {
            return upRight.getY() - o.getBounds().getMaxY();
        } else if (o.getBounds().contains(bottomRight)) {
            return bottomRight.getY() - o.getBounds().getMinY();
        } else {
            return upLeft.getY() - o.getBounds().getMinY();
        }
    }

}
