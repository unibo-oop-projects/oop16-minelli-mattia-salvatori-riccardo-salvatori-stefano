package breakout.model;

import breakout.model.entities.Ball;
import breakout.model.entities.Paddle;
import breakout.model.entities.Wall;

/**
 * Factory.
 *
 */
public interface GameFactory {

    /**
     * @return a ball.
     */
    Ball createBall();

    /**
     * @return a paddle.
     */
    Paddle createPaddle();

    /**
     * @return a paddle.
     */
    Wall createWall();

}
