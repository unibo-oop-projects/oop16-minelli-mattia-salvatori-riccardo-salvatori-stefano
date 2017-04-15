package breakout.model;

import breakout.model.physics.BoundingBox;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class PowerUp extends GameObjectImpl {
    
    private final static int PU_SPEED = 200;
    private final static int PU_WIDTH = 20;
    private final static int PU_HEIGHT = 20;
    
    private PowerUpType puType;

    public PowerUp(final PowerUpType type,final Point2D position) {
        super(position, Vector2D.valueOfPolar(PU_SPEED, 90), new BoundingBox(position.getX(), position.getY(), PU_WIDTH, PU_HEIGHT));
        this.puType = type;
    }

    public void defaultRender(GraphicsContext gc) {
       gc.setFill(Color.GOLD);
       gc.fillRoundRect(this.getPosition().getX(), this.getPosition().getY(), PU_WIDTH, PU_HEIGHT, 5, 5);

    }
    
    public void apply(final AdvancedMode m){
        this.puType.apply(m);        
    }
    
    public PowerUpType getType(){
        return this.puType;
    }
    

}
