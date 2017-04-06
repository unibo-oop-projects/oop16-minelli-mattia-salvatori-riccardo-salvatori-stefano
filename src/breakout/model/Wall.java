package breakout.model;

import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * A class that describes a uncrossable and undestroyable object with no speed.
 *
 */
public class Wall extends Sprite {

    /**
     * Constructor to create a {@link Sprite} for a Wall.
     * The velocity of this object is automatically set to 0.
     * 
     * @param x the x coordinate of the upperleft corner of it's rectangular bounds
     * @param y the y coordinate of the upperleft corner of it's rectangular bounds
     * @param width the width of the rectangular box that contains the wall
     * @param height the height of the rectangular box that contains the wall
     */
    public Wall(final double x, final double y, final double width, final double height) {
        super(new Point2D(x, y), Vector2D.ZERO, new BoundingBox(x, y, width, height));
    }
    
    @Override
    public void render(GraphicsContext gc) {
        gc.setFill(Color.rgb(142, 142, 142));
        gc.fillRect(this.getPosition().getX(), this.getPosition().getY(), this.getBounds().getWidth(),
                this.getBounds().getHeight());
    }

}
