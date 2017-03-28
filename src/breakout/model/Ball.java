package breakout.model;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Ball extends Sprite {
    
    private double radius = this.getBounds().getWidth()/2;

    public Ball(final Point2D position, final Point2D velocity, final Rectangle2D bounds) {
        super(position, velocity, bounds);
    }

    public void bounce() {
        /*if (this.getPosition().getX() - this.radius <= 0) {
            setVelocity(new Point2D(-getVelocity().getX(), getVelocity().getY()));
        }
        if (this.getPosition().getY() - this.radius <= 0) {
            setVelocity(new Point2D(getVelocity().getX(), -getVelocity().getY()));
        }*/
        
       super.setVelocity(new Point2D(getVelocity().getX(),-getVelocity().getY() ));
    }
    
    public double getRadius(){
        return this.radius;
    }
    @Override
    public void render(final GraphicsContext gc) {
        gc.setFill(Color.rgb(234, 78, 89));
        gc.fillRect(getPosition().getX(), getPosition().getY(),getBounds().getWidth(), getBounds().getHeight());

    }
    
}
