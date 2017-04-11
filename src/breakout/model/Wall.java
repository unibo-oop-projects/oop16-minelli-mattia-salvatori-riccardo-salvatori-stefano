package breakout.model;

import breakout.model.phisycs.BoundingBox;
import breakout.model.phisycs.Vector2D;
import breakout.view.Colors;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

/**
 * A class that describes an uncrossable and undestroyable object with no speed.
 *
 */
public class Wall extends Sprite {
    

    /**
     * Constructor to create a {@link Sprite} for a Wall.
     * The velocity of this object is always set to 0.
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
        gc.setFill(Colors.CLASSIC_GREY.get());
        gc.fillRect(this.getPosition().getX(), this.getPosition().getY(), this.getBounds().getWidth(),
                this.getBounds().getHeight());
    }

    @Override
    protected void defaultRender(final GraphicsContext gc) {
        
    }
    

}
