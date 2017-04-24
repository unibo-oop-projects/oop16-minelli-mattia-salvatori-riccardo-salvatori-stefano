package breakout.model;

import java.util.Arrays;
import java.util.Optional;

/**
 * Implementation of the Classic BreakOut game.
 * 
 */
public class ClassicMode extends AbstractModel {

    private static final int FIRST_STEP_SPEED = 4;
    private static final int SECOND_STEP_SPEED = 12;

    private int hitsCounter; // Counts the ball's hit on bricks 
    private boolean fivePointHit = false;
    private boolean sevenPointHit = false;
    private boolean topWallhit = false;

    /**
     * Constructor for a classic model.
     * @param lvl
     * @param screenWidth
     * @param screenHeight
     * @param fps
     */
    public ClassicMode(final Level lvl, final double screenWidth, final double screenHeight, final float fps) {
        super(Arrays.asList(lvl), screenWidth, screenHeight, fps);
        this.hitsCounter = 0;
    }

    @Override
    public void updateAll(final double time) {
        super.updateAll(time);
        if (this.getGameStatus().equals(GameStatus.Stopped)) {
            this.hitsCounter = 0;
            this.topWallhit = false;
        }
    }

    @Override
    protected void gameUpdateOnBrickCollision(final Brick brick) {
        this.hitsCounter++;
        if (this.hitsCounter == FIRST_STEP_SPEED || this.hitsCounter == SECOND_STEP_SPEED) {
            this.speedUP();
        }
        if (brick.getBrickType().equals(BrickType.FIVE_CLASSIC) && !this.fivePointHit
                || this.getBricks().equals(BrickType.SEVEN_CLASSIC) && !this.sevenPointHit) {
            this.speedUP();
            this.fivePointHit = true;
            this.sevenPointHit = true;
        }
    }

    // TODO modify this; change the way to get the upper wall
    @Override
    protected void gameUpdateOnWallCollision(final Wall wall) {
        final Optional<Wall> top = this.getWalls().stream().max((a, b) -> (int) a.getWidth() - (int) b.getWidth());
        if (top.get().equals(wall) && !this.topWallhit) {
            this.halfPaddle();
            this.topWallhit = true;
        }
    }

    /**
     * Increases the speed of a quarter of the current speed.
     */
    private void speedUP() {
        this.getBalls().stream().forEach(b -> b.incSpeed(this.getBalls().get(0).getSpeed() / 4));
    }

    /**
     * D  ecreases by a quarter the paddle.
     */
    private void halfPaddle() {
        this.getPaddle().setBounds(this.getPaddle().getWidth() - this.getPaddle().getWidth() / 4,
                this.getPaddle().getHeight());
    }

    @Override
    protected void gameUpdateOnPaddleCollision() {
    }
}
