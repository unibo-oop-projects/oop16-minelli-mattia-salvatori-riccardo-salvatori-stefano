package breakout.model;

import breakout.model.entities.Ball;
import breakout.model.entities.Brick;
import breakout.model.entities.BrickImpl;
import breakout.model.entities.BrickType;
import breakout.model.entities.Paddle;
import breakout.model.entities.PowerUp;
import breakout.model.entities.PowerUpType;
import breakout.model.entities.Projectile;
import breakout.model.entities.Wall;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

/**
 * Creates advanced game objects.
 *
 */
public final class AdvancedFactory implements GameFactory {

    private enum AdvancedConstant {
        /**
         * Advanced ball constants.
         */
        BALL_RADIUS(11), BALL_SPEED(700), BALL_STARTING_ANGLE(90), BALL_POSITION_X(720), BALL_POSITION_Y(450),
        /**
         * Advanced paddle constants.
         */
        PADDLE_SPEED(1500), PADDLE_WIDTH(300), PADDLE_HEIGHT(22), PADDLE_POSITION_X(470), PADDLE_POSITION_Y(700),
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

    // MEMO autogenereted constructor.

    /**
     * {@inheritDoc}.
     */
    public Ball createBall() {
        final Ball ball = new Ball(new Point2D(AdvancedConstant.BALL_POSITION_X.value(), AdvancedConstant.BALL_POSITION_Y.value()),
                                   Vector2D.valueOfPolar(AdvancedConstant.BALL_SPEED.value(), 90), 
                                   AdvancedConstant.BALL_RADIUS.value());
        ball.setBounce(BallBouncer.ADVANCED_BOUNCE);
        return ball;
    }

    /**
     * {@inheritDoc}.
     */
    public Paddle createPaddle() {
        return new Paddle(new Point2D(AdvancedConstant.PADDLE_POSITION_X.value(), AdvancedConstant.PADDLE_POSITION_Y.value()),
                          AdvancedConstant.PADDLE_SPEED.value(), 
                          AdvancedConstant.PADDLE_WIDTH.value(),
                          AdvancedConstant.PADDLE_HEIGHT.value());
    }

    @Override
    public Wall createWall() {
        // TODO Auto-generated method stub
        return null;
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
        return new PowerUp(puType, 
                           position, 
                           AdvancedConstant.POWERUP_SPEED.value(),
                           AdvancedConstant.POWERUP_WIDTH.value(), 
                           AdvancedConstant.POWERUP_HEIGHT.value());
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
                             AdvancedConstant.PROJECTILE_WIDTH.value(), 
                             AdvancedConstant.PROJECTILE_HEIGHT.value());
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
