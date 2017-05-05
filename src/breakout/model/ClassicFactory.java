package breakout.model;

import breakout.model.entities.Ball;
import breakout.model.entities.Paddle;
import breakout.model.entities.Wall;
import breakout.model.physics.Vector2D;
import javafx.geometry.Point2D;

/**
 * Creates classic game objects.
 *
 */
public class ClassicFactory implements GameFactory {

    private enum ClassicConstant {
        /**
         * Classic ball constants.
         */
        BALL_RADIUS(8), BALL_SPEED(550), BALL_STARTING_ANGLE(90), BALL_POSITION_X(720), BALL_POSITION_Y(450),

        /**
         * Classic paddle constants.
         */
        PADDLE_SPEED(1000), PADDLE_WIDTH(500), PADDLE_HEIGHT(16), PADDLE_POSITION_X(470), PADDLE_POSITION_Y(700),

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

  //MEMO autogenereted constructor.

    /**
     * [{@inheritDoc}.
     */
    public Ball createBall() {
        final Ball ball = new Ball(new Point2D(ClassicConstant.BALL_POSITION_X.value(), ClassicConstant.BALL_POSITION_Y.value()),
                                   Vector2D.valueOfPolar(ClassicConstant.BALL_SPEED.value(), ClassicConstant.BALL_STARTING_ANGLE.value()),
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


    //TODO brick method

    @Override
    public Wall createWall() {
        // TODO Auto-generated method stub
        return null;
    }

}
