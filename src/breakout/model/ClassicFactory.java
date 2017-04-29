package breakout.model;

import breakout.model.entities.Ball;
import breakout.model.entities.Paddle;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

/**
 * Creates classic game objects.
 *
 */
public final class ClassicFactory {

    private enum ClassicConstant {
        /**
         * Classic ball constants.
         */
        BALL_RADIUS(0.005), BALL_SPEED(0.294),

        /**
         * Classic paddle constants.
         */
        PADDLE_SPEED(0.707), PADDLE_WIDTH(0.08), PADDLE_HEIGHT(0.01);

        private double value;

        ClassicConstant(final double value) {
            this.value = value;
        }

        private double value() {
            return this.value;
        }
    }

    /**
     * Private constructor.
     */
    private ClassicFactory() {
    }

    /**
     * 
     * @param position
     *            the ball position
     * @return a classic ball
     */
    public static Ball classicBall(final Point2D position) {
        final Ball ball = new Ball(position, Vector2D.valueOfPolar(ClassicConstant.BALL_SPEED.value(), 90),
                ClassicConstant.BALL_RADIUS.value);
        ball.setBounce(BallBouncer.CLASSIC_BOUNCE);
        return ball;
    }

    /**
     * 
     * @param position
     *            the paddle position
     * @return a classic paddle
     */
    public static Paddle classicPaddle(final Point2D position) {
        return new Paddle(position, ClassicConstant.PADDLE_SPEED.value(), ClassicConstant.PADDLE_WIDTH.value(),
                ClassicConstant.PADDLE_HEIGHT.value());
    }

}
