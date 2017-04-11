package breakout.model;

import java.util.Optional;

import breakout.model.phisycs.BounceHandler;
import breakout.model.phisycs.BoundingBox;
import breakout.model.phisycs.GameObject;
import breakout.model.phisycs.Vector2D;
import breakout.view.Colors;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

public class Ball extends Sprite {

    private Optional<GameObject> lastCollidedWith = Optional.empty();
    private BounceHandler<Ball> bouncer = collided -> {
        if (collided instanceof Bar) {
            final double left = collided.getPosition().getX() + collided.getBounds().getWidth() / 4;
            final double mid = collided.getPosition().getX() + 2 * collided.getBounds().getWidth() / 4;
            final double right = collided.getPosition().getX() + 3 * collided.getBounds().getWidth() / 4;

            if (this.getPosition().getX() < left) {
                this.getVelocity().setAngle(-40);
                this.setVelocity(this.getVelocity().getX(), -this.getVelocity().getY());
            } else if (this.getPosition().getX() < mid) {
                this.getVelocity().setAngle(75);
                this.setVelocity(-this.getVelocity().getX(), -this.getVelocity().getY());
            } else if (this.getPosition().getX() < right) {
                this.getVelocity().setAngle(-75);
            } else {
                this.getVelocity().setAngle(40);
                this.setVelocity(-this.getVelocity().getX(), this.getVelocity().getY());
            }

        } else {
            if (Math.abs(this.getBounds().overlapX(collided)) < Math.abs(this.getBounds().overlapY(collided))) {
                this.invertVelocityX();
            } else {
                this.invertVelocityY();
            }
        }
    };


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
    public void bounce(final GameObject collided) {
        if (!this.lastCollidedWith.equals(Optional.of(collided)) || !this.lastCollidedWith.isPresent()) {

            this.bouncer.computeBounce(collided);
            this.lastCollidedWith = Optional.of(collided);
        }
    }


  

    @Override
    /*public void render(final GraphicsContext gc) {
        gc.setFill(ClassicColors.CLASSIC_RED.get());
        gc.fillRect(getPosition().getX(), getPosition().getY(), getBounds().getWidth(), getBounds().getHeight());
    }*/

    public String toString() {
        String s = "Pos:" + this.getPosition() + "\nVel:" + this.getVelocity() + "\nAngle:" + this.getVelocity().getAngle()
                + "\nSpeed:" + this.getVelocity().getMagnitude();
        return s;
    }

    @Override
    protected void defaultRender(GraphicsContext gc) {
        gc.setFill(Colors.CLASSIC_RED.get());
        gc.fillRect(getPosition().getX(), getPosition().getY(), getBounds().getWidth(), getBounds().getHeight());
        
    }

}
