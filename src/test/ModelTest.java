package test;

import breakout.model.ClassicFactory;
import breakout.model.entities.Ball;
import breakout.model.entities.Paddle;
import breakout.model.physics.MyBoundingBox;
import javafx.geometry.Point2D;

import static org.junit.Assert.*;
import breakout.*;

/**
 * JUnit test for Model.
 */
public class ModelTest {

    /**
     * JUnit Test for general entities.
     */
    @org.junit.Test
    public void testEntities() {
        Ball cBall = new Ball(0, 0, 1, 90, 0.5);
        Paddle cPaddle = new Paddle(0, 10, 1, 5, 1);

        System.out.println(cBall + "\n");
        System.out.println(cPaddle + "\n");
        assertTrue(cBall.getRadius() == 0.5);
        assertTrue(cPaddle.getWidth() == 5);
        assertTrue(cPaddle.getHeight() == 1);

        cBall.update(10);
        cPaddle.update(10);

        assertTrue(cBall.collidedWith(cPaddle));

    }

    public void boundingBoxTest() {
        MyBoundingBox b1 = new MyBoundingBox(0, 9, 7, 1);
        MyBoundingBox b2 = new MyBoundingBox(5, 0, 3, 10);
        assertSame(b1.getWidth(), 7);
        assertSame(b2.getHeight(), 10);
        assertSame(b1.overlapX(b2), 2);
        assertSame(b1.overlapY(b2), 1);
        assertSame(b1.overlapX(b2), b2.overlapX(b1));

    }

}
