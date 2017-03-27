package breakout.model;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;

public class Bar extends Sprite {
    
    private double positionX = this.getPosition().getX();
    private double speed = 10;

    public Bar(final Point2D position, final Point2D velocity, final Rectangle2D bounds) {
        super(position, velocity, bounds);
    }

    public void moveLeft(final double time) {
        this.positionX = this.positionX - this.speed * time;
        this.setBounds(new Rectangle2D(getPosition().getX(), getPosition().getY(), getBounds().getWidth(),
                getBounds().getHeight()));

    }

    public void moveRight(final double time) {
        this.positionX = this.positionX + this.speed * time;
        this.setBounds(new Rectangle2D(getPosition().getX(), getPosition().getY(), getBounds().getWidth(),
                getBounds().getHeight()));
    }
    
    public void incSpeed(final double d){
        this.speed += d;
    }
    
    public double getSpeed(){
        return this.speed;
    }

    @Override
    public void render(GraphicsContext gc) {
        gc.fillRect(getPosition().getX(),getPosition().getY(),getBounds().getHeight(), getBounds().getHeight());
    }

}
