package breakout.model;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Wall extends Sprite {

    public Wall(final double x, final double y, final double width, final double height) {
        super(new Point2D(x, y), new Point2D(0, 0), new Rectangle2D(x, y, width, height));
    }
    
    @Override
    public void setVelocity(double x, double y) {
        super.setVelocity(0, 0);
    }

    @Override
    public void render(GraphicsContext gc) {
        gc.setFill(Color.rgb(142, 142, 142));
        gc.fillRect(this.getPosition().getX(), this.getPosition().getY(), this.getBounds().getWidth(),
                this.getBounds().getHeight());
    }

}
