package breakout.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import breakout.model.entities.Ball;
import breakout.model.entities.Brick;
import breakout.model.entities.Paddle;
import breakout.model.entities.Wall;
import breakout.model.entities.BrickType.BrickStructure;
import breakout.model.physics.GameObject;

/**
 * An abstract implementation of the model interface to summarize the main
 * behavior of a generic game.
 *
 */
public abstract class AbstractModel implements Model {

    private static final int PLAYER_LIFE = 4;

    // Level
    private Level currentLvl;
    private Iterator<Level> lvlIterator;

    // Entity
    private Paddle paddle;
    private List<Ball> ballList;
    private List<Brick> brickList;
    private List<Wall> wallList;

    // Player
    private int score;
    private int playerLife;

    // Game status
    private GameStatus gameStatus;

    /**
     * An abstract model constructor to initialize the game with the features of
     * the given level.
     * 
     * @param lvlList
     *            The list of levels to be played
     * @throws IllegalArgumentException
     *             if level list is empty
     */
    public AbstractModel(final List<Level> lvlList) throws IllegalArgumentException {
        if (!lvlList.isEmpty()) {

            // Level init
            this.lvlIterator = lvlList.iterator();
            this.currentLvl = this.lvlIterator.next();

            // Entity init
            this.ballList = new ArrayList<>(Arrays.asList(this.mainBall()));
            this.brickList = this.currentLvl.getBricks();
            this.wallList = this.currentLvl.getWalls();
            this.paddle = this.mainPaddle();

            // Player init
            this.score = 0;
            this.playerLife = PLAYER_LIFE;

            this.gameStatus = GameStatus.Running;
        } else {
            throw new IllegalArgumentException("You cannot play a game with no level");

        }

    }


    /**
     * {@inheritDoc}.
     */
    public void updateAll(final double time) {
        if (this.gameStatus.equals(GameStatus.Running)) {
            this.paddle.update(time, this.wallList);
            this.updateAndRemove(this.ballList, time, ball -> this.checkFall(ball));
            this.updateAndRemove(this.brickList, time, brick -> brick.isDead());

            if (this.ballList.isEmpty()) {
                if (!this.gameOver()) {
                    this.playerLife--;
                    this.ballList.add(this.mainBall());
                    this.paddle = this.mainPaddle();
                    this.gameStatus = GameStatus.Dead;
                } else {
                    this.gameStatus = GameStatus.Over;
                }
            }

            // If player win
            if (this.getBreakableBricks().isEmpty()) { 
                if (this.lvlIterator.hasNext()) {
                    this.setLevel(this.lvlIterator.next());
                } else {
                    //You play always the last level
                    this.setLevel(this.currentLvl);
                }
                this.gameStatus = GameStatus.Won;
            }
        }
    }

    private List<Brick> getBreakableBricks() {
        return Collections.unmodifiableList(this.brickList.stream()
                .filter(brick -> !brick.getType().getStructure().equals(BrickStructure.UNBREAKABLE))
                .collect(Collectors.toList()));
    }

    /**
     * Update the objects in the given list.<br/>
     * It also removes from that list the objects that has to be removed after
     * the update according to the given predicate.
     * 
     * @param list
     *            the list to be update
     * @param time
     *            the elapsed time
     * @param toRemove
     *            the function that determines if an object must be removed
     * @param <T>
     *            the type of the given objects
     */
    // TODO consider removing this
    protected <T extends GameObject> void updateAndRemove(final List<T> list, final double time,
            final Predicate<T> toRemove) {
        if (!list.isEmpty()) {
            list.stream().forEach(o -> o.update(time));
            list.removeAll(list.stream().filter(toRemove).collect(Collectors.toList()));
        }
    }

    /**
     * {@inheritDoc}.
     */
    public void checkCollisions() {
        this.ballList.stream().forEach(ball -> {
            this.brickCollision(ball);
            this.paddleCollision(ball);
            this.wallCollision(ball);
        });
    }

    /**
     * Check if a ball hits any of the remaining bricks. If a brick has been hit
     * it updates the game and calls the abstract function
     * {@link #gameUpdateOnBrickCollision()}.
     * 
     * @param ball
     *            the ball to check
     */
    private void brickCollision(final Ball ball) {
        this.getBricks().stream().filter(brick -> ball.collidedWith(brick)).findFirst().ifPresent(brick -> {
            ball.bounce(brick);
            brick.hit();
            this.gameUpdateOnBrickCollision(brick);
            if (brick.isDead()) {
                this.score += brick.getBrickValue() * this.ballList.size();
            }
        });
    }

    /**
     * Check if a ball hits the paddle. If a collision happens it updates the
     * game and calls the abstract function
     * {@link #gameUpdateOnPaddleCollision()}.
     * 
     * @param ball
     *            the ball to check
     */
    private void paddleCollision(final Ball ball) {
        if (ball.collidedWith(this.paddle)) {
            ball.bounce(this.paddle);
            this.gameUpdateOnPaddleCollision();
        }
    }

    /**
     * Check if a ball hits a wall. If a collision happens it updates the game
     * and calls the abstract function {@link #gameUpdateOnWallCollision()}.
     * 
     * @param ball
     *            the ball to be check
     */
    private void wallCollision(final Ball ball) {
        this.wallList.stream().filter(w -> w.collidedWith(ball)).findFirst().ifPresent(w -> {
            ball.bounce(w);
            this.gameUpdateOnWallCollision(w);
        });
    }

    /**
     * Abstract function that defines the behavior of a particular model when a
     * brick has been hit.
     * 
     * @param brick
     *            the brick hit
     */
    protected abstract void gameUpdateOnBrickCollision(final Brick brick);

    /**
     * Abstract function that defines the behavior of a particular model when
     * the paddle has been hit.
     */
    protected abstract void gameUpdateOnPaddleCollision();

    /**
     * Abstract function that defines the behavior of a particular model when a
     * ball hits a wall.
     * 
     * @param wall
     *            the colliding wall
     */
    protected abstract void gameUpdateOnWallCollision(final Wall wall);

    /**
     * Check if an object is fallen.<br/>
     * <b>note</b>: A "fallen" object is an object that is under the player's
     * paddle.
     * 
     * @param obj
     *            the object to check
     * @return true if the object is under the paddle. <br/>
     *         false otherwise.
     */
    protected boolean checkFall(final GameObject obj) {
        return (obj.getPosition().getY() > this.paddle.getPosition().getY() + this.paddle.getHeight());
    }

    /**
     * Check if the game is over because of the player losing all his lives.
     * 
     * @return true if the player has no remaining lives.<br/>
     *         false otherwise.
     */
    private boolean gameOver() {
        return this.playerLife <= 0;
    }

    /**
     * @return the currently played Level.
     */
    public Level getCurrentLevel() {
        return this.currentLvl;
    }

    /**
     * Set the game for a new Level
     * 
     * @param lvl
     *            the level to be played
     */
    private void setLevel(final Level lvl) {
        this.currentLvl = lvl;
        this.brickList = this.currentLvl.getBricks();
        this.wallList = this.currentLvl.getWalls();
        this.ballList = new ArrayList<>();
        this.ballList.add(this.mainBall());
        this.paddle = this.mainPaddle();
        this.gameStatus = GameStatus.Dead;
        // TODO other things when updating lvl
    }

    /**
     * {@inheritDoc}.
     */
    public int getScore() {
        return this.score;
    }

    /**
     * Set the player's score.
     * 
     * @param newScore
     *            the nwe score
     * @throws IllegalArgumentException
     *             if the score is negative
     */
    public void setScore(final int newScore) throws IllegalArgumentException {
        if (newScore >= 0) {
            this.score = newScore;
        } else {
            throw new IllegalArgumentException("The score is to be greater or equal to 0");
        }
    }

    /**
     * {@inheritDoc}.
     */
    public int getLife() {
        return this.playerLife;
    }

    /**
     * Set the player's life.
     * 
     * @param newLife
     *            the new life
     * @throws IllegalArgumentException
     *             if thew new life is negative
     */
    public void setLife(final int newLife) throws IllegalArgumentException {
        if (newLife >= 0) {
            this.playerLife = newLife;
        } else {
            throw new IllegalArgumentException("The life is to be greater or equal to 0");
        }
    }

    /**
     * {@inheritDoc}.
     */
    public Paddle getPaddle() {
        return this.paddle;
    }


    /**
     * {@inheritDoc}.
     */
    public List<Brick> getBricks() {
        return Collections.unmodifiableList(this.brickList);
    }

    /**
     * {@inheritDoc}.
     */
    public List<Ball> getBalls() {
        return Collections.unmodifiableList(this.ballList);
    }

    /**
     * {@inheritDoc}.
     */
    public List<Wall> getWalls() {
        return Collections.unmodifiableList(this.wallList);
    }


    /**
     * {@inheritDoc}.
     */
    public GameStatus getGameStatus() {
        return this.gameStatus;
    }

    /**
     * Set the status of the game to one of the possible status :
     * {@link GameStatus}.
     * 
     * @param newGameStatus
     *            the new status
     */
    public void setGameStatus(final GameStatus newGameStatus) {
        this.gameStatus = newGameStatus;
    }

    /** 
     * @return the main ball of the game.
     */
    protected abstract Ball mainBall();

    /** 
     * @return the main ball of the game.
     */
    protected abstract Paddle mainPaddle();

    /**
     * Adds a ball to the ball list.
     * @param ball
     *          the ball to add.
     */
    // TODO consider removing this
    protected void addBall(final Ball ball) {
        this.ballList.add(ball);
    }


    /**
     * Pause the game.
     */
    public void pause() {
        this.setGameStatus(GameStatus.Pause);
    }

    /**
     * Unpause the game.
     */
    public void unPause() {
        this.setGameStatus(GameStatus.Running);
    }


}
