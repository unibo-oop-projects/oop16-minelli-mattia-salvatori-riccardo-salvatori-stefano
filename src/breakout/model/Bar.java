package breakout.model;

import java.util.List;

import breakout.model.phisycs.BoundingBox;
import breakout.model.phisycs.Vector2D;
import breakout.view.Colors;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

/**
 * A simple class to define the paddle used by the player.
 *
 */
public class Bar extends Sprite {
    




    private int movementSpeed;
    private Point2D lastCheckedPos;

    /**
     * Constructor that create a {@link Sprite} for the Bar. The angle is
     * automatically set to 0 so that the paddle is always perpendicular to the
     * x-axis
     * 
     * @param posX
     *            the x coordinate of the upperleft corner of it's rectangular
     *            bounds
     * @param posY
     *            the y coordinate of the upperleft corner of it's rectangular
     *            bounds
     * @param speed
     *            the speed with which the bar moves
     * @param width
     *            the width of the reactangular bounding box
     * @param height
     *            the height of the reactangular bounding box
     */
    public Bar(final double posX, final double posY, final int speed, final double width, final double height) {
        super(new Point2D(posX, posY), new Vector2D(speed, 0), new BoundingBox(posX, posY, width, height));
        this.movementSpeed = speed;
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

    /**
     * Update the bar object.
     * If the bar collides with a wall , the paddle is replaced in the last known position with no collisions with that wall.
     * Then the velocity is setted to zero.
     * @param time the elapsed time
     * @param wallList the list of walls 
     */
    public void update(final double time, final List<Wall> wallList) {
        super.update(time);
        for (Wall w : wallList) {
            if (this.collidedWith(w)) {
                this.setPosition(lastCheckedPos.getX(), lastCheckedPos.getY());
            }
        }
        this.lastCheckedPos = this.getPosition();
        this.setVelocity(Point2D.ZERO.getX(), Point2D.ZERO.getY());
    }

    @Override
    protected void defaultRender(GraphicsContext gc) {
        gc.setFill(Colors.CLASSIC_RED.get());
        gc.fillRect(getPosition().getX(), getPosition().getY(), getBounds().getWidth(), getBounds().getHeight()); 
    }

}
