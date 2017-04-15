package breakout.model;

import breakout.model.physics.BoundingBox;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

public class BrickImpl extends GameObjectImpl implements Brick {

    private int remainingLife;
    private BrickType brickType;
    
    public BrickImpl(BrickType brickType, Point2D position, double brickWidth, double brickHeight) {
        super(position, Vector2D.ZERO, new BoundingBox(position.getX(), position.getY(), brickWidth, brickHeight));
        this.brickType = brickType;
        this.remainingLife = this.brickType.getLife();
    }

    public int getRemainingLife() {
        return this.remainingLife;
    }


    public void hit() {
        this.remainingLife = this.remainingLife - this.brickType.decLife();
     }
    

    public boolean isDead() {
        return this.remainingLife <= 0;
    }


    public int getBrickValue() {
        return this.brickType.getValue();
    }
    
    public BrickType getBrickType(){
        return this.brickType;
    }
}
