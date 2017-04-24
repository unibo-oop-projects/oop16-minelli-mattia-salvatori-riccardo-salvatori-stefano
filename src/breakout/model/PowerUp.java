package breakout.model;

import breakout.model.physics.BoundingBox;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

/**
 * Defines a power up game object. A power up is an object
 * that modifies the status of the game for a certain amount of time then it
 * ends is effect.
 */
public class PowerUp extends AbstractGameObject {

    private static final int PU_SPEED = 200;
    private static final int PU_WIDTH = 20;
    private static final int PU_HEIGHT = 20;

    private final PowerUpType puType;

    /**
     * Creates a PowerUp object of a given type in the given position. This
     * object will always fall in the direction of the player's paddle
     * 
     * @param type
     *            A powerup type defined in the enum {@link PowerUpType}
     * @param position
     *            The starting position of the power up
     */
    public PowerUp(final PowerUpType type, final Point2D position) {
        super(position, Vector2D.valueOfPolar(PU_SPEED, 90),
                new BoundingBox(position.getX(), position.getY(), PU_WIDTH, PU_HEIGHT));
        this.puType = type;
    }

    /**
     * Apply the function of this power up type to the given model.
     * 
     * @param m
     *            the model where to apply the action of the power up
     */
    public void apply(final AdvancedMode m) {
        this.puType.action(m);
    }

    /**
     * @return the type of this power up.
     */
    public PowerUpType getType() {
        return this.puType;
    }

}
