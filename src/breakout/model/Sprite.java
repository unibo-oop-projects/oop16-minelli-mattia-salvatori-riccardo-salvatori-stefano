package breakout.model;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;

public abstract class Sprite implements GameObject {

    private Point2D position;
    private Point2D velocity;
    private Rectangle2D bounds;

    public Sprite(Point2D position, Point2D velocity, Rectangle2D bounds) {
        this.position = position;
        this.velocity = velocity;
        this.bounds = bounds;
    }

    @Override
    public void setPosition(Point2D position) {
        this.position = position;

    }

    @Override
    public Point2D getPosition() {
        return this.position;
    }

    @Override
    public void setVelocity(Point2D velocity) {
        this.velocity = velocity;

    }

    @Override
    public Point2D getVelocity() {
        return this.velocity;
    }

    public void setBounds(Rectangle2D bounds) {
        this.bounds = bounds;
    }

    public Rectangle2D getBounds() {
        return this.bounds;
    }

    @Override
    public void update(final double time) {
        this.updatePosition(time);
        this.updateBounds(time);
    }
    
    private void updatePosition(final double time){
        this.setPosition(new Point2D(getPosition().getX() + getVelocity().getX() * time,
                getPosition().getY() + getVelocity().getY() * time));
    }
    
    private void updateBounds(final double time){
        this.setBounds(new Rectangle2D(getPosition().getX(), getPosition().getY(), getBounds().getWidth(),
                getBounds().getHeight()));
    }

    public boolean intersects(final GameObject object) {
        return this.getBounds().intersects(object.getBounds());
    }

    @Override
    public void render(GraphicsContext gc) {
        // TODO Auto-generated method stub

    }

}
