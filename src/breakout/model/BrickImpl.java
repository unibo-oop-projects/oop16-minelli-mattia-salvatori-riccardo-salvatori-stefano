package breakout.model;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;

public abstract class BrickImpl extends Sprite implements Brick {

    private int life;
    private BrickType brickType;

    public BrickImpl(BrickType brickType ,Point2D position, Point2D velocity, Rectangle2D bounds) {
        super(position, velocity, bounds);
        this.brickType = brickType;
        this.life = this.brickType.getLife();
    }

    public int getRemainingLife() {
        return this.life;
    }

    @Override
    public void hit() {
        this.decLife();
     }
    
    public abstract void decLife();
    
    @Override
    public boolean isDead() {
        return this.life == 0;
    }

    @Override
    public int getBrickValue() {
        return this.brickType.getValue();
    }

}
