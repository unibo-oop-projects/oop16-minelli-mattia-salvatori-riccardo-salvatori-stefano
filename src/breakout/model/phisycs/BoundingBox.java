package breakout.model.phisycs;

import javafx.geometry.Point2D;

public class BoundingBox extends javafx.geometry.BoundingBox {

    public BoundingBox(double minX, double minY, double width, double height) {
        super(minX, minY, width, height);
    }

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

    public double overlapY(final GameObject collided) {
        final Point2D upLeft = new Point2D(this.getMinX(), this.getMinY());
        final Point2D upRight = new Point2D(upLeft.getX() + this.getWidth(), upLeft.getY());
        final Point2D bottomRight = new Point2D(this.getMaxX(), this.getMaxY());

        if (collided.getBounds().contains(upRight) || collided.getBounds().contains(upLeft)) {
            return upRight.getY() - collided.getBounds().getMaxY();
        } else if (collided.getBounds().contains(bottomRight)) {
            return bottomRight.getY() - collided.getBounds().getMinY();
        } else {
            return upLeft.getY() - collided.getBounds().getMinY();
        }
    }

}
