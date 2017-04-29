package breakout.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import breakout.model.entities.Ball;
import breakout.model.entities.Brick;
import breakout.model.entities.Paddle;
import breakout.model.entities.PowerUp;
import breakout.model.entities.PowerUpType;
import breakout.model.entities.Projectile;
import breakout.model.entities.Wall;

/**
 * Advance game.
 */
public class AdvancedMode extends AbstractModel {

    // Power up
    private final List<PowerUp> powerUpList;
    private final PowerUpGenerator generator;
    private final List<PowerUpType> activePowerUp;

    // Player bullets
    private final List<Projectile> bullets;

    /**
     * Creates and advanced game.
     * 
     * @param lvlList
     *            the lis of level to be played
     */
    public AdvancedMode(final List<Level> lvlList) {
        super(lvlList);
        this.powerUpList = new ArrayList<>();
        this.generator = new PowerUpGenerator(lvlList.get(0).getPowerUpSpawnProbability());
        this.activePowerUp = new ArrayList<>();
        this.bullets = new ArrayList<>();
    }


    @Override
    public void updateAll(final double time) {
        super.updateAll(time);
        // Power up update
        if (this.getGameStatus().equals(GameStatus.Dead) || this.getGameStatus().equals(GameStatus.Won)) {
            this.clearPowerUp();
        }
        updateAndRemove(this.powerUpList, time, p -> this.checkFall(p));
        updateAndRemove(this.bullets, time, p -> p.isOutOfBounds());
    }

    private void clearPowerUp() {
        this.powerUpList.clear();
        this.bullets.clear();
        this.activePowerUp.stream().forEach(p -> p.disable(this));
        this.activePowerUp.clear();

    }

    /**
     * Clear bullet list.
     */
    public void clearBullets() {
        this.bullets.clear();
    }

    @Override
    public void checkCollisions() {
        super.checkCollisions();
        // Check if paddle hits power up
        this.powerUpList.stream().filter(pu -> pu.collidedWith(this.getPaddle())).findAny().ifPresent(pu -> {
            if (!this.activePowerUp.contains(pu.getType())) {
                pu.applyTo(this);
                this.activePowerUp.add(pu.getType());
            }
            this.powerUpList.remove(pu);
        });
        // Check bullets hitting bricks

        // TODO la getBricks() e la getBullets() ritornano unmodifiableList,
        //      però con this.bullets.remove(...) o this.brick.remove(...) le
        //      modifichiamo.
        //      Per evitare concurrentModification devo crearmi 2 copie.
        // TODO forse getBricks e getBullets dovrebbero tornare copie difensive
        //      e non collections unmodifiable
        final List<Brick> bricks = new ArrayList<>(this.getBricks());
        final List<Projectile> projectiles = new ArrayList<>(this.getBullets());
        projectiles.forEach(projectile -> {
                      bricks.stream()
                            .filter(brick -> projectile.collidedWith(brick))
                            .findAny()
                            .ifPresent(brick -> {
                                this.bullets.remove(projectile);
                                brick.hit(); 
                                this.gameUpdateOnBrickCollision(brick);
                                if (brick.isDead()) {
                                    this.setScore(this.getScore() + brick.getBrickValue());
                                }
                            });
            });
    }

    @Override
    protected void gameUpdateOnBrickCollision(final Brick brick) {
        if (brick.isDead()) {
            //Randomly generate a power up after a brick destruction
            final Optional<PowerUp> p = this.generator.generateFrom(brick.getPosition());
            if (p.isPresent()) {
                this.powerUpList.add(p.get());
            }
        }

    }

    @Override
    protected void gameUpdateOnPaddleCollision() {

    }

    @Override
    protected void gameUpdateOnWallCollision(final Wall wall) {
    }

 
    /**
     * 
     */
    // TODO migliorare
    public void addBall() {
        final Ball b = this.getBalls().get(0);
        final Ball newBall = new Ball(b.getPosition().getX(), b.getPosition().getY(), (int) b.getSpeed(),
                -(b.getVelocity().getAngle() + new Random().ints(30, 150).findAny().getAsInt()), b.getRadius()); //MEMO magic number here

        this.addBall(newBall);
    }

    /**
     * Creates projectiles at paddle's sides.
     */
    public void bulletSpawn() {
        this.bullets.addAll(Arrays.asList(AdvancedFactory.projectile(this.getPaddle().getPosition()),
                                          AdvancedFactory.projectile(this.getPaddle().getPosition().add(this.getPaddle().getWidth(), 0))));
    }

    /**
     * Getter for all the power up on the game space.
     * 
     * @return a list of power up
     */
    public List<PowerUp> getPowerUps() {
        return Collections.unmodifiableList(this.powerUpList);
    }

    /**
     * Getter for all the active power up affecting the game.
     * 
     * @return a list of all active power up
     */
    public List<PowerUpType> getActivePowerUps() {
        return Collections.unmodifiableList(this.activePowerUp);
    }

    /**
     * Getter for all the projectiles on the game space.
     * 
     * @return a list of projectiles
     */
    public List<Projectile> getBullets() {
        return Collections.unmodifiableList(this.bullets);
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

    @Override
    protected Ball mainBall() {
        return AdvancedFactory.advancedBall(getCurrentLevel().getBallStartingPosition());
    }

    @Override
    protected Paddle mainPaddle() {
        return AdvancedFactory.advancedPaddle(getCurrentLevel().getPaddleStartingPosition());
    }
    


}
