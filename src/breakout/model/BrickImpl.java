package breakout.model;

import javafx.geometry.BoundingBox;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public abstract class BrickImpl extends Sprite implements Brick {

    private int remainingLife;
    private BrickType brickType;
    private Color color;
    
    public BrickImpl(BrickType brickType, Point2D position, double brickWidth, double brickHeight, final Color color) {
        super(position, Vector2D.ZERO, new BoundingBox(position.getX(), position.getY(), brickWidth, brickHeight));
        this.brickType = brickType;
        this.remainingLife = this.brickType.getLife();
        this.color = color;
    }

    public int getRemainingLife() {
        return this.remainingLife;
    }


    public void hit() {
        this.remainingLife = this.remainingLife - this.decLife();
     }
    
    public abstract int decLife();
    

    public boolean isDead() {
        return this.remainingLife == 0;
    }


    public int getBrickValue() {
        return this.brickType.getValue();
    }
    
    public BrickType getBrickType(){
        return this.brickType;
    }
    
    public Color getBrickColor(){
        return this.color;
    }
    

    public void render(final GraphicsContext gc) {
        gc.setFill(this.color);
        gc.fillRect(getPosition().getX(),getPosition().getY(),getBounds().getWidth(), getBounds().getHeight());
        /*gc.setFill(Color.BLACK);
        gc.strokeRect(getPosition().getX(),getPosition().getY(),getBounds().getWidth(), getBounds().getHeight());*/
    }

}
