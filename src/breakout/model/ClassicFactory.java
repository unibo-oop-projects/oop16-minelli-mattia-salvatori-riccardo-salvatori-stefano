package breakout.model;

import breakout.model.entities.Ball;
import breakout.model.entities.Brick;
import breakout.model.entities.BrickImpl;
import breakout.model.entities.BrickType;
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
        BALL_RADIUS(8), BALL_SPEED(550), BALL_STARTING_ANGLE(90),

        /**
         * Classic paddle constants.
         */
        PADDLE_SPEED(1000), PADDLE_WIDTH(500), PADDLE_HEIGHT(16),
        /**
         * Classic brick constants.
         */
        BRICK_WIDTH(65), BRICK_HEIGHT(30);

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
    public static Ball createBall(final Point2D position) {
        final Ball ball = new Ball(position,
                Vector2D.valueOfPolar(ClassicConstant.BALL_SPEED.value(), ClassicConstant.BALL_STARTING_ANGLE.value()),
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
    public static Paddle createPaddle(final Point2D position) {
        return new Paddle(position, ClassicConstant.PADDLE_SPEED.value(), ClassicConstant.PADDLE_WIDTH.value(),
                ClassicConstant.PADDLE_HEIGHT.value());
    }

    /**
     * @param position
     *            the brick position
     * @return a classic brick
     */
    public static Brick createBrick(final BrickType type, final Point2D position) {
        return new BrickImpl(type, position, ClassicConstant.BRICK_WIDTH.value(), ClassicConstant.BRICK_HEIGHT.value());
    }

}
