package breakout.model;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public abstract class BrickImpl extends Sprite implements Brick {

    private int life;
    private BrickType brickType;
    private final Color color;

    public BrickImpl(BrickType brickType ,Point2D position, Point2D velocity, Rectangle2D bounds, final Color color) {
        super(position, velocity, bounds);
        this.brickType = brickType;
        this.life = this.brickType.getLife();
        this.color = color;
    }

    public int getRemainingLife() {
        return this.life;
    }

    @Override
    public void hit() {
        this.life = this.life - this.decLife();
     }
    
    public abstract int decLife();
    
    @Override
    public boolean isDead() {
        return this.life == 0;
    }

    @Override
    public int getBrickValue() {
        return this.brickType.getValue();
    }
    @Override
    public void render(final GraphicsContext gc) {
        gc.setFill(this.color);
        gc.fillRect(getPosition().getX(),getPosition().getY(),getBounds().getWidth(), getBounds().getHeight());
    }

}
