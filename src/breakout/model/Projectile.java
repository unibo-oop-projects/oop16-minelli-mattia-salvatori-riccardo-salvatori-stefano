package breakout.model;

import breakout.model.physics.BoundingBox;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

/**
 * Projectile
 *
 */
public final class Projectile extends AbstractGameObject {

    /**
     * 
     */
    private final static int HEIGHT = 50;

    /**
     * 
     */
    private final static int WIDTH = 10;

    private Projectile(final Point2D pos) {
        super(pos, Vector2D.valueOfPolar(200, -90), new BoundingBox(pos.getX(), pos.getY(), WIDTH, HEIGHT));
    }

    /**
     * Create a new projectile
     * 
     * @param pos
     *            the position of the new projectile
     * @return a new projectile
     */
    public static Projectile instaciate(final Point2D pos) {
        return new Projectile(pos);
    }

}
