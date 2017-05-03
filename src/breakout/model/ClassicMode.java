package breakout.model;

import java.util.Arrays;
import java.util.Optional;

import breakout.model.entities.Ball;
import breakout.model.entities.Brick;
import breakout.model.entities.BrickType;
import breakout.model.entities.Paddle;
import breakout.model.entities.Wall;

/**
 * Implementation of the Classic BreakOut game.
 * 
 */
public class ClassicMode extends AbstractModel {

    private static final int FIRST_STEP_SPEED = 4;
    private static final int SECOND_STEP_SPEED = 12;

    private int hitsCounter; // Counts the ball's hit on bricks
    private boolean fivePointHit;
    private boolean sevenPointHit;
    private boolean topWallhit;

    /**
     * Constructor for a classic model.
     * 
     * @param lvl
     *            lvl
     */
    public ClassicMode(final Level lvl) {
        super(Arrays.asList(lvl));
        this.hitsCounter = 0;
        this.fivePointHit = false;
        this.sevenPointHit = false;
        this.topWallhit = false;
    }

    @Override
    public void updateAll(final double time) {
        super.updateAll(time);
        if (this.getGameStatus().equals(GameStatus.Dead)) {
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
        if (brick.getType().equals(BrickType.FIVE_CLASSIC) && !this.fivePointHit
                || brick.getType().equals(BrickType.SEVEN_CLASSIC) && !this.sevenPointHit) {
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
            this.shortPaddle();
            this.topWallhit = true;
        }
    }

    @Override
    protected void gameUpdateOnPaddleCollision() {
    }

    /**
     * Increases the speed of a quarter of the current speed.
     */
    private void speedUP() {
        final double currentSpeed = this.getBalls().get(0).getSpeed();
        this.getBalls().stream().forEach(b -> b.setSpeed(currentSpeed + currentSpeed / 4));
    }

    /**
     * Decreases by a quarter the paddle.
     */
    private void shortPaddle() {
        final double currentWidth = this.getPaddle().getWidth();
        this.getPaddle().setBounds(currentWidth - currentWidth / 4, this.getPaddle().getHeight());
    }

    @Override
    protected Ball mainBall() {
        return ClassicFactory.createBall(getCurrentLevel().getBallStartingPosition());
    }

    @Override
    protected Paddle mainPaddle() {
        return ClassicFactory.createPaddle(getCurrentLevel().getPaddleStartingPosition());
    }
}
