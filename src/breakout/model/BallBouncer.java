package breakout.model;

import breakout.model.BrickType.BrickStructure;
import breakout.model.physics.BounceHandler;
import breakout.model.physics.GameObject;
import breakout.view.ViewScaler;

/**
 * Enum that defines different types of bounce performed by the ball.
 */
public enum BallBouncer implements BounceHandler<Ball> {

    /**
     * Provides a classic bounce behaviour against game objects.<br/>
     * The collision with the paddle is handled by
     * {@link PaddleBounce#classicPaddleBounce(Ball, Paddle)}
     */
    CLASSIC_BOUNCE((ball, which) -> {
        if (which instanceof Paddle) {
            PaddleBounce.classicPaddleBounce(ball, (Paddle) which);
        } else {
            if (Math.abs(ball.getBounds().overlapX(which.getBounds())) < Math
                    .abs(ball.getBounds().overlapY(which.getBounds()))) {
                ball.invertVelocityX();
            } else {
                ball.invertVelocityY();
            }
        }
    }),

    /**
     * Provides a classic bounce behaviour against game objects.<br/>
     * The collision with the paddle is handled by
     * {@link PaddleBounce#advancedPaddleBounce(Ball, Paddle)}
     */
    ADVANCED_BOUNCE((ball, which) -> {
        if (which instanceof Paddle) {
            PaddleBounce.advancedPaddleBounce(ball, (Paddle) which);
        } else {
            if (Math.abs(ball.getBounds().overlapX(which.getBounds())) < Math
                    .abs(ball.getBounds().overlapY(which.getBounds()))) {
                ball.invertVelocityX();
            } else {
                ball.invertVelocityY();
            }
        }
    }),

    /**
     * The ball bounces only against paddles,walls and UNBREAKABLE Bricks.
     */
    FIRE_BOUNCE((ball, which) -> {
        if (which instanceof Paddle) {
            PaddleBounce.advancedPaddleBounce(ball, (Paddle) which);
        } else if (which instanceof Wall// TODO Migliorare
                || (which instanceof Brick
                        && ((Brick) which).getBrickType().getStructure().equals(BrickStructure.UNBREAKABLE))) {
            if (Math.abs(ball.getBounds().overlapX(which.getBounds())) < Math
                    .abs(ball.getBounds().overlapY(which.getBounds()))) {
                ball.invertVelocityX();
            } else {
                ball.invertVelocityY();
            }
        }
    }),

    /**
     * 
     */
    RANDOM_BOUNCE((ball, which) -> {
    });

    private BounceHandler<Ball> b;

    /**
     * Constructor for a bouncer
     * 
     * @param b
     *            The bounce handler to compute bounces
     */
    BallBouncer(final BounceHandler<Ball> b) {
        this.b = b;
    }

    /**
     * Function that calculate bounce effect on the ball.
     * 
     * @param ball
     *            the ball that is bouncing
     * @param which
     *            the object that the ball is hitting
     */
    public void computeBounce(final Ball ball, final GameObject which) {
        this.b.computeBounce(ball, which);

    }

    /**
     * Defines some functions used in the enum
     */
    private static final class PaddleBounce {

        private static final int CLASSIC_SEPARATION = 4;
        private static final int CLASSIC_MAX_ANGLE = -150;
        private static final int CLASSIC_ANGLE = CLASSIC_MAX_ANGLE / CLASSIC_SEPARATION;
        private static final int ADVANCED_SEPARATION = 3;
        private static final double VIRTUAL_POINT_Y_OFFSET = ViewScaler.heightScaledToScreen(30);

        /**
         * Private constructor
         */
        private PaddleBounce() {
        }

        /**
         * Each point generates a different angle.<br/> 
         * This function determines the bounce angle by creating a virtual point under the paddle and then
         * calculating the slope of the line that links it with the collision
         * point. In order to have a better gameplay, the Y coordinate of the
         * virtual point is higher if the ball hits the paddle near the center.
         */
        public static void advancedPaddleBounce(final Ball ball, final Paddle paddle) {
            final double collisionPointX = ball.getPosition().getX() + ball.getRadius();
            final double collisionPointY = ball.getBounds().getMaxY();

            // Ball collided near the center?
            final boolean isNearCenter = collisionPointX > paddle.getBounds().getMinX()
                    + paddle.getWidth() / ADVANCED_SEPARATION
                    && collisionPointX < paddle.getBounds().getMinX()
                            + (ADVANCED_SEPARATION - 1) * paddle.getWidth() / ADVANCED_SEPARATION;
            final double virtualPointX = paddle.getPosition().getX() + paddle.getWidth() / 2;
            final double virtualPointY = paddle.getBounds().getMaxY() + (isNearCenter ? VIRTUAL_POINT_Y_OFFSET : 0);

            final double angle = Math.atan((virtualPointY - collisionPointY) / (virtualPointX - collisionPointX));
            ball.getVelocity().setAngle(Math.toDegrees(angle - (collisionPointX < virtualPointX ? 2 * Math.PI : 0)));
        }

        /**
         * The paddle is logically divided into {@link #CLASSIC_SEPARATION}
         * parts.<br/>
         * Each part generate a different bouncing angle
         */
        public static void classicPaddleBounce(final Ball ball, final Paddle paddle) {
            double paddleDivisionSize = paddle.getPosition().getX();
            for (int i = 0; i < PaddleBounce.CLASSIC_SEPARATION; i++) {
                paddleDivisionSize += paddle.getBounds().getWidth() / PaddleBounce.CLASSIC_SEPARATION;
                if (ball.getPosition().getX() < paddleDivisionSize) {
                    ball.getVelocity().setAngle((PaddleBounce.CLASSIC_SEPARATION - i) * PaddleBounce.CLASSIC_ANGLE);
                    break;
                }
            }
        }
    }
}
