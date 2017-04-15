package breakout.model.physics;

import javafx.geometry.Point2D;

/**
 * A class that defines an AABB bounding box.<br/>
 * It adds some methods to {@link javafx.geometry.BoundingBox} 
 *
 */
public class BoundingBox extends javafx.geometry.BoundingBox {

    public BoundingBox(double minX, double minY, double width, double height) {
        super(minX, minY, width, height);
    }

    /**
     * @param collided the object colliding with this bounding box
     * @return a double rappresenting the width of the rectangle formed by the intersections of the two colliding boundingbox 
     */
    public double overlapX(final GameObject collided) {
        final Point2D upLeft = new Point2D(this.getMinX(), this.getMinY());
        final Point2D upRight = new Point2D(upLeft.getX() + this.getWidth(), upLeft.getY());
        final Point2D bottomRight = new Point2D(this.getMaxX(), this.getMaxY());

        if (collided.getBounds().contains(upRight) || collided.getBounds().contains(bottomRight)) {
            return upRight.getX() - collided.getBounds().getMinX();
        } else {
            return collided.getBounds().getMaxX() - upLeft.getX();
        }
    }

    
    /**
     * @param collided the object colliding with this bounding box
     * @return a double rappresenting the height of the rectangle formed by the intersections of the two colliding boundingbox 
     */
    public double overlapY(final GameObject collided) {
        final Point2D upLeft = new Point2D(this.getMinX(), this.getMinY());
        final Point2D upRight = new Point2D(upLeft.getX() + this.getWidth(), upLeft.getY());
        final Point2D bottomRight = new Point2D(this.getMaxX(), this.getMaxY());

        if (collided.getBounds().contains(upRight) || collided.getBounds().contains(upLeft)) {
            return upRight.getY() - collided.getBounds().getMaxY();
        } else {
            return bottomRight.getY() - collided.getBounds().getMinY();
        }
    }

}
