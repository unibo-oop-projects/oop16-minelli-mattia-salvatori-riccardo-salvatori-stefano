package breakout.model;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;

public abstract class Sprite implements GameObject {

    private Point2D position;
    private Point2D velocity;
    private Rectangle2D bounds;

    public Sprite(final Point2D position, final Point2D velocity, final Rectangle2D bounds) {
        this.position = position;
        this.velocity = velocity;
        this.bounds = bounds;
    }

    public void setPosition(final double x, final double y) {
        this.position = new Point2D(x, y);

    }

    public Point2D getPosition() {
        return this.position;
    }

    public void setVelocity(final double x, final double y) {
        this.velocity = new Point2D(x, y);

    }

    public Point2D getVelocity() {
        return this.velocity;
    }

    public void setBounds(final double width, final double height) {
        this.bounds = new Rectangle2D(this.position.getX(), this.position.getY(), width, height);
    }

    public Rectangle2D getBounds() {
        return this.bounds;
    }

    public void update(final double time) {
        this.updatePosition(time);
        this.updateBounds(time);
    }

    private void updatePosition(final double time) {
        this.setPosition(getPosition().getX() + getVelocity().getX() * time,
                getPosition().getY() + getVelocity().getY() * time);
    }

    private void updateBounds(final double time) {
        this.setBounds(getBounds().getWidth(), getBounds().getHeight());
    }

    public boolean intersects(final GameObject object) {
        return this.getBounds().intersects(object.getBounds());
    }

    public abstract void render(GraphicsContext gc);

}
