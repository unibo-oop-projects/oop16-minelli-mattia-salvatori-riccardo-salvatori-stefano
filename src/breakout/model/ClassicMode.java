package breakout.model;

import breakout.view.ClassicColors;

/**
 * Implementation of the Classic BreakOut game
 * 
 */
public class ClassicMode extends AbstractModel {

    private int hitsCounter; /* Counts the bricks hitted by the ball */
    private boolean redBrickHit = false;

    public ClassicMode(final Level lvl) {
        super(lvl);
        this.hitsCounter = 0;

    }

    @Override
    protected void gameUpdateOnBrickCollision(final Brick brick) {
        this.hitsCounter++;
        if (this.hitsCounter == 4 || this.hitsCounter == 12) {
            this.getBalls().stream().forEach(b -> b.incSpeed(100));
        }
        if (brick.getBrickColor().equals(ClassicColors.CLASSIC_RED.get()) && !redBrickHit) {
            this.getBalls().stream().forEach(b -> b.incSpeed(100));
        }
    }

    @Override
    protected void gameUpdateOnBarCollision() {
    }

    @Override
    protected void gameUpdateOnWallCollision() {
    }
}
