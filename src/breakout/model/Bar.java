package breakout.model;

import breakout.view.ClassicColors;
import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

/**
 * A simple class to define the paddle used by the player.
 *
 */
public class Bar extends Sprite {
    
    private int movementSpeed; 
    
    /**
     * Constructor that create a {@link Sprite} for the Bar.
     * The angle is automatically set to 0 so that the paddle is always perpendicular to the x-axis
     * 
     * @param posX the x coordinate of the upperleft corner of it's rectangular bounds
     * @param posY the y coordinate of the upperleft corner of it's rectangular bounds
     * @param speed the speed with which the bar moves
     * @param width the width of the reactangular bounding box
     * @param height the height of the reactangular bounding box
     */
    public Bar(final double posX, final double posY, final int speed, final double width,
            final double height) {
        super(new Point2D(posX, posY), new Vector2D(speed, 0),
                new BoundingBox(posX, posY, width, height));
        this.movementSpeed=speed;
    }

    /**
     * Move the bar left along the x-axis
     */
   public void moveLeft() {
       this.setVelocity(-this.movementSpeed, 0);
    }

   /**
    * Move the bar right along the x-axis
    */
    public void moveRight() {
        this.setVelocity(this.movementSpeed, 0);
    }
    
    @Override
    public void render(final GraphicsContext gc) {
        gc.setFill(ClassicColors.CLASSIC_RED.get());
        gc.fillRect(getPosition().getX(),getPosition().getY(),getBounds().getWidth(), getBounds().getHeight());
    }

    /**
     * {@inheritDoc} then stops the bar
     */
    @Override
    public void update(final double time) {
        super.update(time);
        this.setVelocity(Point2D.ZERO.getX(), Point2D.ZERO.getY());
    }

}
