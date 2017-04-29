package breakout.model;

import breakout.model.physics.BoundingBox;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * Defines a {@link GameObjectImpl} for a power up.
 *
 */
public class PowerUp extends GameObjectImpl {
    
    private final static int PU_SPEED = 200;
    private final static int PU_WIDTH = 20;
    private final static int PU_HEIGHT = 20;
    
    private PowerUpType puType;

    /**
     * Creates a PowerUp object of a given type in the given position. This object
     * will always fall in the direction of the player's paddle
     * 
     * @param type
     *            A powerup type defined in the enum {@link PowerUpType}
     * @param position
     *            The starting position of the powerUp
     */
    public PowerUp(final PowerUpType type,final Point2D position) {
        super(position, Vector2D.valueOfPolar(PU_SPEED, 90), new BoundingBox(position.getX(), position.getY(), PU_WIDTH, PU_HEIGHT));
        this.puType = type;
    }

    /**
     * Apply the function of this power up type to the given model 
     * @param m
     */
    public void apply(final AdvancedMode m){
        this.puType.action(m);        
    }
    
    /**
     * @return the type of this power kup
     */
    public PowerUpType getType(){
        return this.puType;
    }
    

}
