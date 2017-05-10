package breakout.model;

import breakout.model.entities.Ball;
import breakout.model.entities.Brick;
import breakout.model.entities.BrickImpl;
import breakout.model.entities.BrickType;
import breakout.model.entities.Paddle;
import breakout.model.entities.Wall;
import javafx.geometry.Point2D;
import javafx.util.Pair;
import breakout.model.physics.Vector2D;

/**
 * Creates classic game objects.
 *
 */
public final class ClassicFactory implements GameObjectFactory {

    private enum ClassicConstant {
        /**
         * Classic ball constants.
         */
        BALL_RADIUS(7), BALL_SPEED(450), BALL_STARTING_ANGLE(90), BALL_POSITION_X(635), BALL_POSITION_Y(384),

        /**
         * Classic paddle constants.
         */
        PADDLE_SPEED(800), PADDLE_WIDTH(175), PADDLE_HEIGHT(14), PADDLE_POSITION_X(470), PADDLE_POSITION_Y(590),

        /**
         * Classic brick constants.
         */
        BRICK_WIDTH(63.5), BRICK_HEIGHT(25.5);

        private double value;

        ClassicConstant(final double value) {
            this.value = value;
        }

        private double value() {
            return this.value;
        }
    }

    /**
     * Singleton.
     */
    private static final ClassicFactory CLASSIC_FACTORY = new ClassicFactory();

    /**
     * Private constructor.
     */
    private ClassicFactory() {

    }

   /**
    * @return a classic factory;
    */
    public static ClassicFactory get() {
        return CLASSIC_FACTORY;
    }


    /**
     * [{@inheritDoc}.
     */
    public Ball createBall() {
        final Ball ball = new Ball(new Point2D(ClassicConstant.BALL_POSITION_X.value(), 
                                               ClassicConstant.BALL_POSITION_Y.value()),
                                   Vector2D.valueOfPolar(ClassicConstant.BALL_SPEED.value(), 
                                                         ClassicConstant.BALL_STARTING_ANGLE.value()),
                                   ClassicConstant.BALL_RADIUS.value());
        ball.setBounce(BallBouncer.CLASSIC_BOUNCE);
        return ball;
    }

    /**
     * [{@inheritDoc}.
     */
    public Paddle createPaddle() {
        return new Paddle(new Point2D(ClassicConstant.PADDLE_POSITION_X.value(), ClassicConstant.PADDLE_POSITION_Y.value()), 
                                      ClassicConstant.PADDLE_SPEED.value(), 
                                      ClassicConstant.PADDLE_WIDTH.value(),
                                      ClassicConstant.PADDLE_HEIGHT.value());
    }

    @Override
    public Wall createWall() {
        return null;
    }

    @Override
    public Brick createBrick(final BrickType type, final Pair<Integer, Integer> position) {
        return new BrickImpl(
                type,
                new Point2D(
                        position.getKey() * ClassicConstant.BRICK_WIDTH.value(),
                        position.getValue() * ClassicConstant.BRICK_HEIGHT.value()),
                ClassicConstant.BRICK_WIDTH.value(),
                ClassicConstant.BRICK_HEIGHT.value());
    }



}
