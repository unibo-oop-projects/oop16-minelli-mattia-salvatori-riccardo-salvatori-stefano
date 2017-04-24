package breakout.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

import javafx.geometry.Point2D;
/**
 * Advance game.
 */
public class AdvancedMode extends AbstractModel {

    // Power up
    private final List<PowerUp> puList;
    private final PowerUpGenerator puGenerator;
    private final List<PowerUpType> activePowerUp;

    // Player Bullet
    private static final int MUNITIONS = 10;
    private final List<Projectile> bullets;

    /**
     * 
     * @param lvlList
     * @param screenWidth
     * @param screenHeight
     * @param fps
     */
    public AdvancedMode(final List<Level> lvlList, final double screenWidth, final double screenHeight,
            final float fps) {
        super(lvlList, screenWidth, screenHeight, fps);
        this.puList = new ArrayList<>();
        this.puGenerator = new PowerUpGenerator(lvlList.get(0).getPowerUpSpawnProbability());
        this.activePowerUp = new ArrayList<>();
        this.bullets = new ArrayList<>();
        //this.getBalls().forEach(b -> b.setBounce(BallBouncer.ADVANCED_BOUNCE));
    }

    @Override
    public void updateAll(final double time) {
        super.updateAll(time);

        // Power up update
        if (this.getGameStatus().equals(GameStatus.Stopped) || this.getGameStatus().equals(GameStatus.Won)) {
            this.clearPowerUp();
        }
        if (!this.puList.isEmpty()) {
            super.updateAndRemove(this.puList, time);
        }

    }

    private void clearPowerUp() {
        this.puList.clear();
        this.activePowerUp.stream().forEach(p -> p.clearTime());
        this.activePowerUp.clear();
    }

    @Override
    public void checkCollisions() {
        super.checkCollisions();

        // Check if paddle hits power up
        if (!this.puList.isEmpty()) {
            this.puList.stream().filter(pu -> pu.collidedWith(this.getPaddle())).findAny().ifPresent(pu -> {
                if (!this.activePowerUp.contains(pu.getType())) {  //You cannot apply the action of a power up type that is already effecting the game
                    pu.apply(this);
                    this.activePowerUp.add(pu.getType());
                }
                this.puList.remove(pu);
            });
        }

        // Check for bullets hitting bricks
        //TODO controllare concurrent modification exception. rimuove brick mentre fa stream89
        if (!this.bullets.isEmpty()) {
            this.bullets.stream().forEach(projectile -> {
                this.getBricks().stream().filter(brick -> projectile.collidedWith(brick)).findAny()
                        .ifPresent(brick -> {
                            brick.hit();
                            if (brick.isDead()) {
                                this.setScore(this.getScore() + brick.getBrickValue());
                                this.removeBrick(brick);
                                this.bullets.remove(projectile);
                            }
                        });
            });
        }

    }

    @Override
    protected void gameUpdateOnBrickCollision(final Brick brick) {
        //Randomly generate a power up after a brick destruction
        if (brick.isDead()) {
            final Optional<PowerUp> p = this.puGenerator.generateFrom(brick.getPosition());
            if (p.isPresent()) {
                this.puList.add(p.get());
            }
        }

    }

    @Override
    protected void gameUpdateOnPaddleCollision() {

    }

    @Override
    protected void gameUpdateOnWallCollision(final Wall wall) {
    }

    // TODO migliorare
    public void addBall() {
        Ball b = this.getBalls().get(0);
        b.getVelocity().setAngle(-(b.getVelocity().getAngle() + new Random().ints(30, 150).findAny().getAsInt()));
        /*Ball newBall = new Ball(b.getPosition().getX(), b.getPosition().getY(), (int) b.getSpeed(),
                -(b.getVelocity().getAngle() + new Random().ints(30, 150).findAny().getAsInt()), b.getRadius());*/
        this.addBall(b);
    }



    /**
     * Activate the paddle's bullets.
     */
    public void paddleShoot() {
        final Timer t = new Timer();
        t.schedule(new TimerTask() {
            @Override
            public void run() {
                bulletSpawn();
            }
        }, 1000, MUNITIONS);
    }

    /**
     * Creates projectiles at paddle's sides.
     */
    private void bulletSpawn() {
        this.bullets.addAll(Arrays.asList(Projectile.instaciate(this.getPaddle().getPosition()),
                Projectile.instaciate(new Point2D(this.getPaddle().getPosition().getX() + this.getPaddle().getWidth(),
                        this.getPaddle().getPosition().getY()))));
    }

    /**
     * Getter for all the power up on the game space.
     * 
     * @return a list of power up
     */
    public List<PowerUp> getPowerUps() {
        return Collections.unmodifiableList(this.puList);
    }

    /**
     * Deactivate a power up.
     * 
     * @param p
     *            the power up to deactivate
     */
    public void removeActivePowerUp(final PowerUpType p) {
        this.activePowerUp.remove(p);

    }

}
