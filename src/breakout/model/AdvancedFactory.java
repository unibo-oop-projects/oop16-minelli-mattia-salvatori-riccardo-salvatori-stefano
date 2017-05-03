package breakout.model;

import breakout.model.entities.Ball;
import breakout.model.entities.Brick;
import breakout.model.entities.BrickImpl;
import breakout.model.entities.BrickType;
import breakout.model.entities.Paddle;
import breakout.model.entities.PowerUp;
import breakout.model.entities.PowerUpType;
import breakout.model.entities.Projectile;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

/**
 * Creates advanced game objects.
 *
 */
public final class AdvancedFactory {

    private enum AdvancedConstant {
        /**
         * Advanced ball constants.
         */
        BALL_RADIUS(11), BALL_SPEED(700), BALL_STARTING_ANGLE(90),
        /**
         * Advanced paddle constants.
         */
        PADDLE_SPEED(1500), PADDLE_WIDTH(300), PADDLE_HEIGHT(22),
        /**
         * Projectile constants.
         */
        PROJECTILE_SPEED(500), PROJECTILE_ANGLE(-90), PROJECTILE_WIDTH(10), PROJECTILE_HEIGHT(50),

        /**
         * PowerUp constants.
         */
        POWERUP_SPEED(320), POWERUP_WIDTH(20), POWERUP_HEIGHT(20),
        /**
         * Advanced brick constants.
         */
        BRICK_WIDTH(65), BRICK_HEIGHT(30);

        private double value;

        /**
         * Creates a constant.
         * 
         * @param value
         *            the value of the constant
         */
        AdvancedConstant(final double value) {
            this.value = value;
        }

        private double value() {
            return this.value;
        }
    }

    /**
     * Private constructor.
     */
    private AdvancedFactory() {
    }

    /**
     * @param position
     *            the ball position
     * @return an advanced ball
     */
    public static Ball createBall(final Point2D position) {
        final Ball ball = new Ball(position, Vector2D.valueOfPolar(AdvancedConstant.BALL_SPEED.value(), 90),
                AdvancedConstant.BALL_RADIUS.value);
        ball.setBounce(BallBouncer.ADVANCED_BOUNCE);
        return ball;
    }

    /**
     * @param position
     *            the paddle position
     * @return an advanced paddle
     */
    public static Paddle createPaddle(final Point2D position) {
        return new Paddle(position, AdvancedConstant.PADDLE_SPEED.value(), AdvancedConstant.PADDLE_WIDTH.value(),
                AdvancedConstant.PADDLE_HEIGHT.value());
    }

    /**
     * 
     * @param puType
     *            type
     * @param position
     *            position
     * @return a power up object
     */
    public static PowerUp createPowerUp(final PowerUpType puType, final Point2D position) {
        return new PowerUp(puType, position, AdvancedConstant.POWERUP_SPEED.value(),
                AdvancedConstant.POWERUP_WIDTH.value(), AdvancedConstant.POWERUP_HEIGHT.value());
    }

    /**
     * 
     * @param position
     *            the position
     * @return a projeectile
     */
    public static Projectile createProjectile(final Point2D position) {
        return new Projectile(position,
                Vector2D.valueOfPolar(AdvancedConstant.PROJECTILE_SPEED.value(),
                        AdvancedConstant.PROJECTILE_ANGLE.value()),
                AdvancedConstant.PROJECTILE_WIDTH.value(), AdvancedConstant.PROJECTILE_HEIGHT.value());
    }

    /**
     * @param type
     *            the brick type
     * @param position
     *            the brick position
     * @return a classic brick
     */
    public static Brick createBrick(final BrickType type, final Point2D position) {
        return new BrickImpl(type, position, AdvancedConstant.BRICK_WIDTH.value(),
                AdvancedConstant.BRICK_HEIGHT.value());
    }

}
