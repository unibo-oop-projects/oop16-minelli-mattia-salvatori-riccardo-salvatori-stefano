package breakout.model;

import java.util.Arrays;
import java.util.Optional;

import breakout.view.Colors;
import javafx.scene.paint.Color;

/**
 * Implementation of the Classic BreakOut game
 * 
 */
public class ClassicMode extends AbstractModel {
   
    private final static int FIRST_STEP_SPEED = 4;
    private final static int SECOND_STEP_SPEED = 12;
    

    private int hitsCounter; /* Counts the bricks hit by the ball */
    private boolean redBrickHit = false;
    private boolean orangeBrickHit = false;
    private boolean topWallhit = false;

    public ClassicMode(final Level lvl) {
        super(Arrays.asList(lvl));
        this.hitsCounter = 0;
    }

    @Override
    protected void gameUpdateOnBrickCollision(final Brick brick) {
        this.hitsCounter++;
        if (this.hitsCounter == FIRST_STEP_SPEED || this.hitsCounter == SECOND_STEP_SPEED) {
            this.getBalls().stream().forEach(b -> b.incSpeed(100));
        }
        if (this.checkColor(brick, Colors.CLASSIC_RED.get()) && !this.redBrickHit
                || this.checkColor(brick, Colors.CLASSIC_ORANGE.get()) && !this.orangeBrickHit) {
            this.getBalls().stream().forEach(b -> b.incSpeed(100));
            this.redBrickHit = true;
            this.orangeBrickHit = true;
        }
    }

    //TODO modify this; change the way to get the upper wall
    @Override
    protected void gameUpdateOnWallCollision(final Wall wall) {
        final Optional<Wall> top = this.getWalls().stream()
                                                  .max((a, b) -> (int)a.getBounds().getWidth() - (int)b.getBounds().getWidth());
        if (top.get().equals(wall) && !this.topWallhit) {
            this.getBalls().stream().forEach(b -> b.incSpeed(50));
            this.topWallhit = true;
        }
    }
    
    @Override
    protected void gameUpdateOnBarCollision() {
    }    

    private boolean checkColor(final Brick brick , final Color color){
        return (brick.getBrickColor().equals(color));
    }   
}
