
package breakout.test;

import static org.junit.Assert.assertSame;

import breakout.model.physics.MyBoundingBox;

/**
 * Test bounding box.
 *
 */
public class BoundingBoxTest {

    /**
     * Test.
     */
    public void boundingBoxTest() {
        final MyBoundingBox b1 = new MyBoundingBox(0, 9, 7, 1);
        final MyBoundingBox b2 = new MyBoundingBox(5, 0, 3, 10);
        assertSame(b1.getWidth(), 7);
        assertSame(b2.getHeight(), 10);
        assertSame(b1.overlapX(b2), 2);
        assertSame(b1.overlapY(b2), 1);
        assertSame(b1.overlapX(b2), b2.overlapX(b1));
    }

}
