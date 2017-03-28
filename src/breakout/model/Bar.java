package breakout.model;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Bar extends Sprite {
    
    private double speed = 500;

    public Bar(final Point2D position, final Point2D velocity, final Rectangle2D bounds) {
        super(position, velocity, bounds);
    }

   /*public void moveLeft(final double time) {
        setPosition(new Point2D(this.getPosition().getX() - this.speed * time, getPosition().getY()));
        this.setBounds(new Rectangle2D(getPosition().getX(), getPosition().getY(), getBounds().getWidth(),
                getBounds().getHeight()));
    }

    public void moveRight(final double time) {
        setPosition(new Point2D(this.getPosition().getX() + this.speed * time, getPosition().getY()));
        this.setBounds(new Rectangle2D(getPosition().getX(), getPosition().getY(), getBounds().getWidth(),
                getBounds().getHeight()));
    }*/
    
    public void incSpeed(final double d){
        this.speed += d;
    }
    
    public double getSpeed(){
        return this.speed;
    }

    @Override
    public void render(final GraphicsContext gc) {
        gc.setFill(Color.rgb(234, 78, 89));
        gc.fillRect(getPosition().getX(),getPosition().getY(),getBounds().getWidth(), getBounds().getHeight());
    }

}
