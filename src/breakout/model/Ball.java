package breakout.model;

import java.util.Optional;

import breakout.model.physics.BounceHandler;
import breakout.model.physics.BoundingBox;
import breakout.model.physics.GameObject;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

public class Ball extends GameObjectImpl {

    private Optional<GameObject> lastCollidedWith = Optional.empty();
    private BounceHandler<Ball> bouncer = BallBouncer.STANDARD_BOUNCE;
        


    /**
     * A user friendly constructor to create a {@link GameObjectImpl} for a Ball.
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
        super(new Point2D(x, y), Vector2D.valueOfPolar(speed, angle), new BoundingBox(x, y, width, height));

    }

    /**
     * The function to be called when the ball hits any object
     * 
     * @param the object on which the ball has to bounce
     */
    public void bounce(final GameObject collided) {
        if (!this.lastCollidedWith.equals(Optional.of(collided)) || !this.lastCollidedWith.isPresent()) {
            this.bouncer.computeBounce(this, collided);
            this.lastCollidedWith = Optional.of(collided);
        }
    }
    
    public boolean isOnFire(){
      return this.bouncer.equals(BallBouncer.FIRE_BOUNCE);
    }
    
    public void setBounce(final BallBouncer b){
        this.bouncer = b;
    }



}
