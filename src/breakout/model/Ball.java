package breakout.model;

import java.util.Optional;

import breakout.view.ClassicColors;
import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

public class Ball extends Sprite {

    private BounceHandler bouncer = new BounceHandler(this);
    private Optional<GameObject> lastCollidedWith = Optional.empty();

    /**
     * A user friendly constructor to create a {@link Sprite} for a Ball.
     *
     * @param x the x coordinate of the upperleft corner of it's rectangular bounds
     * @param y the y coordinate of the upperleft corner of it's rectangular bounds
     * @param speed the magnitude of the velocity vector
     * @param angle the vector angle relatively to the x-axis
     * @param width the width of the rectangular box that contains the ball
     * @param height the height of the rectangular box that contains the ball
     */
    public Ball(final double x, final double y, final int speed, final double angle, final double width,
            final double height) {
        super(new Point2D(x, y),
                new Vector2D(speed, angle),
                new BoundingBox(x, y, width, height));

    }

    /**
     * The function to be called when the ball hits any object
     * 
     * @param the object on which the ball has to bounce
     */
    public void bounce(final GameObject o) {
        if (!this.lastCollidedWith.equals(Optional.of(o)) || !this.lastCollidedWith.isPresent()) {
            this.bouncer.computeBounce(o);
            this.lastCollidedWith = Optional.of(o);
        }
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

    @Override
    public void render(final GraphicsContext gc) {
        gc.setFill(ClassicColors.CLASSIC_RED.get());
        gc.fillRect(getPosition().getX(), getPosition().getY(), getBounds().getWidth(), getBounds().getHeight());
    }

    public String toString() {
        String s = "Pos:" + this.getPosition() + "\nVel:" + this.getVelocity() + "\nAngle:" + this.getVelocity().getAngle()
                + "\nSpeed:" + this.getVelocity().getMagnitude();
        return s;
    }

}
