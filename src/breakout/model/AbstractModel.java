package breakout.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import breakout.model.physics.GameObject;
import breakout.view.ViewScaler;

/**
 * An abstract implementation of the model interface to summarize the main
 * behavior of a generic game.
 *
 */
public abstract class AbstractModel implements Model {

    private static final double BALL_STARTING_ANGLE = 90;
    private static final int PLAYER_LIFE = 25;
    private static final int BALL_RADIUS = 10;
    private static final int BALL_SPEED = 500;
    private static final int PADDLE_SPEED = 1200;

    private final int ballRadius;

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
    private int ballSpeed;
    private int paddleSpeed;

    // Game status
    private GameStatus gameStatus;

    /**
     * An abstract model constructor to initialize the game with the features of
     * the given level.
     * 
     * @param lvlList
     *            The list of levels to be playaed
     * @param screenWidth
     *            width
     * @param screenHeight
     *            height
     * @param fps
     *            frame rate
     * @throws IllegalArgumentException
     *             if level list is empty
     */
    public AbstractModel(final List<Level> lvlList, final double screenWidth, final double screenHeight,
            final float fps) throws IllegalArgumentException {
        if (!lvlList.isEmpty()) {
            this.ballRadius = (int) ViewScaler.sizeScaledToScreen(BALL_RADIUS);
            this.ballSpeed = (int) ViewScaler.sizeScaledToScreen(BALL_SPEED);
            this.paddleSpeed = (int) ViewScaler.sizeScaledToScreen(PADDLE_SPEED);

            // Level init
            this.lvlIterator = lvlList.iterator();
            this.currentLvl = this.lvlIterator.next();

            // Entity init
            this.ballList = new ArrayList<>();
            this.ballList.add(new Ball(this.currentLvl.getBallStartingPosition().getX(),
                    this.currentLvl.getBallStartingPosition().getY(), this.ballSpeed, BALL_STARTING_ANGLE, ballRadius));

            this.paddle = new Paddle(this.currentLvl.getPaddleStartingPosition().getX(),
                    this.currentLvl.getPaddleStartingPosition().getY(), this.paddleSpeed, 7 * ballRadius * 2,
                    ballRadius * 2); // Paddle's size is in function of the ball

            this.brickList = this.currentLvl.getBricks();
            this.wallList = this.currentLvl.getWalls();

            // Player init
            this.score = 0;
            this.playerLife = AbstractModel.PLAYER_LIFE;

            this.gameStatus = GameStatus.Stopped;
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
            this.brickList.stream().forEach(b -> b.update(time)); // If bricks
                                                                  // can move
                                                                  // they need
                                                                  // update
                                                                  // (currently
                                                                  // not needed)
            this.updateAndRemove(this.ballList, time);
            if (this.ballList.isEmpty()) {
                if (!this.gameOver()) {
                    this.playerLife--;
                    this.ballList.add(new Ball(this.currentLvl.getBallStartingPosition().getX(),
                            this.currentLvl.getBallStartingPosition().getY(), this.ballSpeed, BALL_STARTING_ANGLE,
                            ballRadius));
                    this.paddle = new Paddle(this.currentLvl.getPaddleStartingPosition().getX(),
                            this.currentLvl.getPaddleStartingPosition().getY(), this.paddleSpeed, 7 * ballRadius * 2,
                            ballRadius * 2); // Paddle's size is in function of
                                             // the ball
                    this.gameStatus = GameStatus.Stopped;
                } else {
                    this.gameStatus = GameStatus.Over;
                }
            }

            // If player win
            if (this.getBreakableBricks().isEmpty()) { // player wins if he
                                                       // destorys all breakable
                                                       // bricks
                if (this.lvlIterator.hasNext()) {
                    this.setLevel(this.lvlIterator.next());
                } else {
                    this.setLevel(this.currentLvl); // If there are no more
                                                    // levels
                                                    // you play always the last
                                                    // one

                }
                this.gameStatus = GameStatus.Won;
            }
        }
    }

    /**
     * @return the list of all breakable bricks by the player
     */
    private List<Brick> getBreakableBricks() {
        return Collections.unmodifiableList(
                this.brickList.stream().filter(brick -> !brick.getBrickType().equals(BrickType.UNBREAKABLE_ADVANCED))
                        .collect(Collectors.toList()));
    }

    /**
     * Update the objects in the given list.<br/>
     * It also removes from that list the objects that has to be removed after
     * the update according to the method {@link #checkFall()}.
     * 
     * @param list
     *            the list to be update
     * @param time
     *            the elapsed time
     */
    // TODO consider removing this
    protected void updateAndRemove(final List<? extends GameObject> list, final double time) {
        if (!list.isEmpty()) {
            list.stream().forEach(o -> o.update(time));
            list.removeAll(list.stream().filter(o -> this.checkFall(o)).collect(Collectors.toList()));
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
                this.brickList.remove(brick);
            }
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
     * Abstract function that defines the behavior of a particular model when a
     * ball hits the paddle.
     */
    protected abstract void gameUpdateOnPaddleCollision();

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
        this.ballList.add(new Ball(this.currentLvl.getBallStartingPosition().getX(),
                this.currentLvl.getBallStartingPosition().getY(), this.ballSpeed, BALL_STARTING_ANGLE, ballRadius));
        this.paddle = new Paddle(this.currentLvl.getPaddleStartingPosition().getX(),
                this.currentLvl.getPaddleStartingPosition().getY(), this.paddleSpeed, 7 * ballRadius * 2,
                ballRadius * 2); // Paddle's size is in function of the ball
        this.gameStatus = GameStatus.Stopped;
        // TODO other things when updating lvl
        //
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
            throw new IllegalArgumentException();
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
            throw new IllegalArgumentException();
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
    public List<Ball> getBalls() {
        return Collections.unmodifiableList(this.ballList);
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
    public List<Wall> getWalls() {
        return Collections.unmodifiableList(this.wallList);
    }
    
    // TODO consider removing this
    protected void removeBrick(final Brick brick) {
        this.brickList.remove(brick);
    }

    // TODO consider removing this
    protected void addBall(final Ball ball) {
        this.ballList.add(ball);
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

}
