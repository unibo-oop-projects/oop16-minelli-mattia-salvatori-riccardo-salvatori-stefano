package breakout.model.entities;

import breakout.model.physics.MyBoundingBox;
import javafx.geometry.Point2D;
import breakout.model.physics.Vector2D;

/**
 * Implementation of the {@link Brick} interface.
 */
public class BrickImpl extends AbstractGameObject implements Brick {

    private int remainingLife;
    private final BrickType brickType;

    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#hashCode()
     */
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((brickType == null) ? 0 : brickType.hashCode());
        result = prime * result + remainingLife;
        return result;
    }

    /**
     * Override equals. Two bricks can be equal even if they have different
     * remaining life.
     */
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BrickImpl)) {
            return false;
        }
        final BrickImpl other = (BrickImpl) obj;
        if (!this.getPosition().equals(other.getPosition())) {
            return false;
        }
        return brickType == other.brickType;
    }

    /**
     * Brick constructor.
     * 
     * @param brickType
     *            a brick type specifide in the enum {@link BrickType}
     * @param position
     *            a position specified by Cartesian coordinates (x , y)
     * @param brickWidth
     *            the brick's width
     * @param brickHeight
     *            the brick height
     */
    public BrickImpl(final BrickType brickType, final Point2D position, final double brickWidth,
            final double brickHeight) {
        // Velocity setted to ZERO.
        super(position, Vector2D.ZERO, new MyBoundingBox(position.getX(), position.getY(), brickWidth, brickHeight));
        this.brickType = brickType;
        this.remainingLife = this.brickType.getStartingLife();
    }

    /**
     * {@inheritDoc}.
     */
    public int getRemainingLife() {
        return this.remainingLife;
    }

    /**
     * {@inheritDoc}.
     */
    public void hit() {
        this.remainingLife = this.brickType.decrementLife().apply(remainingLife);
    }

    /**
     * {@inheritDoc}.
     */
    public boolean isDead() {
        return this.remainingLife <= 0;
    }

    /**
     * {@inheritDoc}.
     */
    public int getBrickValue() {
        return this.brickType.getValue();
    }

    /**
     * {@inheritDoc}.
     */
    public BrickType getType() {
        return this.brickType;
    }

    @Override
    public String toString() {
        return "Type: " + this.brickType + " Life: " + this.remainingLife;
    }
}
