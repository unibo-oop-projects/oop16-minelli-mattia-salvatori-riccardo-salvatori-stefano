package breakout.model;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Bar extends Sprite {
    
    private double speed = 500;

    public Bar(final double posX, final double posY, final double velX, final double velY, final double width,
            final double height) {
        super(new Point2D(posX, posY), new Point2D(velX, velY),
                new Rectangle2D(posX, posY, width, height));
    }

   public void moveLeft() {
       this.setVelocity(-this.speed, 0);
    }

    public void moveRight() {
        this.setVelocity(this.speed, 0);
    }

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
