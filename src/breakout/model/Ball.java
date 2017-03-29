package breakout.model;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Ball extends Sprite {

    public Ball(final double posX, final double posY, final double velX, final double velY, final double width,
            final double height) {
        super(new Point2D(posX, posY), new Point2D(velX, velY), new Rectangle2D(posX, posY, width, height));
    }

    public void bounce(final GameObject o) {
        final Point2D upLeft = this.getPosition();
        final Point2D bottomLeft = new Point2D(upLeft.getX(), upLeft.getY() + this.getBounds().getHeight());
        final Point2D upRight = new Point2D(upLeft.getX() + this.getBounds().getWidth(), upLeft.getY());
        final Point2D bottomRight = new Point2D(upLeft.getX() + this.getBounds().getWidth(),
                upLeft.getY() + this.getBounds().getHeight());
        if (o instanceof Bar) {
            double dist = this.getPosition().getX() - o.getPosition().getX();
            if (dist < o.getBounds().getWidth() / 2) {
                this.setVelocity(-(getVelocity().getX()), -getVelocity().getY());
            } else {
                this.setVelocity(getVelocity().getX(), -getVelocity().getY());
            }
        } else if (o instanceof Wall) {
            if (o.getBounds().contains(upRight) && o.getBounds().contains(upLeft)
                    || (o.getBounds().contains(bottomLeft) && o.getBounds().contains(bottomRight))) {
                this.setVelocity(this.getVelocity().getX(), -this.getVelocity().getY());
            } else if ((o.getBounds().contains(upLeft) && o.getBounds().contains(bottomLeft))
                    || (o.getBounds().contains(upRight) && o.getBounds().contains(bottomRight))) {
                this.setVelocity(-this.getVelocity().getX(), this.getVelocity().getY());
            }

        } else if (o instanceof Brick) {
            if (o.getBounds().contains(upRight) || o.getBounds().contains(upLeft)
                    || (o.getBounds().contains(bottomLeft) || o.getBounds().contains(bottomRight))) {
                this.setVelocity(this.getVelocity().getX(), -this.getVelocity().getY());
            } else if ((o.getBounds().contains(upLeft) || o.getBounds().contains(bottomLeft))
                    || (o.getBounds().contains(upRight) || o.getBounds().contains(bottomRight))) {
                this.setVelocity(-this.getVelocity().getX(), this.getVelocity().getY());
            }
        }

    }

    public double getAngle() {
        return Math.atan(getVelocity().getX() / getVelocity().getY());
    }

    public double getSpeed() {
        double velX = getVelocity().getX();
        double velY = getVelocity().getY();
        double a = this.getAngle();
        return Math.sqrt(Math.pow((velX) * (Math.sin(a)), 2) + Math.pow((velY) * (Math.cos(a)), 2));
    }

    @Override
    public void render(final GraphicsContext gc) {
        gc.setFill(Color.rgb(234, 78, 89));
        gc.fillRect(getPosition().getX(), getPosition().getY(), getBounds().getWidth(), getBounds().getHeight());
    }

}
