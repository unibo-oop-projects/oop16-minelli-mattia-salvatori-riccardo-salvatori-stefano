package breakout.model;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import breakout.model.physics.GameObject;

/**
 * An abstract implementation of the model interface to summarize the main
 * behavior of a generic game.
 *
 */
public abstract class AbstractModel implements Model {

   
    private static final double SCREEN_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
    private static final double SCREEN_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
    private final static double BALL_STARTING_ANGLE = 90;
    private final static int PLAYER_LIFE = 4;

    private final int ballRadius;
    private final int paddleWidth;
    private Level currentLvl;
    private Iterator<Level> lvlIterator;
    private Paddle paddle;
    private List<Ball> ballList;
    private List<Brick> brickList;
    private List<Wall> wallList;
    private int score;
    private int playerLife;
    private GameStatus gameStatus;

    /**
     * An abstract model constructor to initialize the game with the features of
     * the given level
     * 
     * @param lvl
     *            the level to defines the main features of this model
     */
    public AbstractModel(final List<Level> lvlList , final int ballRadius , final int paddleWidth) {
        this.ballRadius = ballRadius;
        this.paddleWidth = paddleWidth;
        this.lvlIterator = lvlList.iterator();
        this.currentLvl = this.lvlIterator.next();
        this.ballList = new ArrayList<>();
        this.ballList.add(new Ball(this.currentLvl.getBallStartingPosition().getX(),
                this.currentLvl.getBallStartingPosition().getY(), this.currentLvl.getBallSpeed(), BALL_STARTING_ANGLE,
                ballRadius, ballRadius));
        this.paddle = new Paddle(this.currentLvl.getPaddleStartingPosition().getX(),
                this.currentLvl.getPaddleStartingPosition().getY(), this.currentLvl.getPaddleSpeed(), paddleWidth,
                ballRadius);
        this.brickList = this.currentLvl.getBricks();
        this.wallList = this.currentLvl.getWalls();
        this.score = 0;
        this.playerLife = AbstractModel.PLAYER_LIFE;
        this.gameStatus = GameStatus.Stopped;

    }

    public void updateAll(final double time) {
        if (this.gameStatus.equals(GameStatus.Running)) {
            this.paddle.update(time, this.wallList);
            this.brickList.stream().forEach(b -> b.update(time));
            this.updateAndRemove(this.ballList, time);
            if (this.ballList.isEmpty()) {
                if (!this.gameOver()) {
                    this.playerLife--;
                    this.ballList.add(new Ball(this.currentLvl.getBallStartingPosition().getX(),
                            this.currentLvl.getBallStartingPosition().getY(), this.currentLvl.getBallSpeed(),
                            BALL_STARTING_ANGLE, ballRadius, ballRadius));
                    this.paddle = new Paddle(this.currentLvl.getPaddleStartingPosition().getX(),
                            this.currentLvl.getPaddleStartingPosition().getY(), this.currentLvl.getPaddleSpeed(),
                            paddleWidth, ballRadius);
                    this.gameStatus = GameStatus.Stopped;
                } else {
                    this.gameStatus = GameStatus.Over;
                }
            }
            if (this.brickList.isEmpty()) {
                if (this.lvlIterator.hasNext()) {
                    this.setLevel(this.lvlIterator.next());
                } else {
                    this.setLevel(this.currentLvl); // If there are no more
                                                    // levels
                                                    // you play always the last
                                                    // one
                    
                }
            }
        }
    }
    
    /**
     * Update the objects in the given list.<br/>
     * It also removes from that list the objects that has to be removed after the update
     * according to the method {@link #checkFall()}.
     * 
     * @param list
     *            the list to be update
     * @param time
     *            the elapsed time
     */
    protected void updateAndRemove(final List<? extends GameObject> list , final double time){
        if(!list.isEmpty()){
            list.stream().forEach(o -> o.update(time));
            list.removeAll(list.stream().filter(o -> this.checkFall(o))
                                        .collect(Collectors.toList()));
        }    
    }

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
        this.getBricks().stream().filter(brick -> ball.collidedWith(brick))
                                 .findFirst()
                                 .ifPresent(brick -> {
                                     ball.bounce(brick);
                                     brick.hit();
                                     this.gameUpdateOnBrickCollision(brick);
                                     if (brick.isDead()) {
                                         this.score += brick.getBrickValue()*this.ballList.size();
                                         this.brickList.remove(brick);
                                     }
                                 });
    }

    /**
     * Abstract function that defines the behavior of a particular model when a
     * brick has been hit
     * 
     * @param brick
     *            the brick hit
     */
    protected abstract void gameUpdateOnBrickCollision(final Brick brick);

    /**
     * Check if a ball hits the paddle. If a collision happens it updates the game
     * and calls the abstract function {@link #gameUpdateOnPaddleCollision()}.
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
     * ball hits the paddle
     */
    protected abstract void gameUpdateOnPaddleCollision();

    /**
     * Check if a ball hits a wall. If a collision happens it updates the game
     * and calls the abstract function {@link #gameUpdateOnWallCollision()}.
     * 
     * @param ball
     */
    private void wallCollision(final Ball ball) {
        this.wallList.stream().filter(w -> w.collidedWith(ball))
                              .findFirst()
                              .ifPresent(w ->{
                                  ball.bounce(w);
                                  this.gameUpdateOnWallCollision(w);
                              });
    }

    /**
     * Abstract function that defines the behavior of a particular model when a
     * ball hits a wall
     */
    protected abstract void gameUpdateOnWallCollision(final Wall wall);

    /**
     * Check if an object is fallen.<br/>
     * A "fallen" object is an object that is under the player's paddle. 
     * @param obj the object to check
     * @return true if the object is under the paddle. <br/>
     *         false otherwise.
     */
    protected boolean checkFall(final GameObject obj) {
        return (obj.getPosition().getY() > this.paddle.getPosition().getY() + this.paddle.getHeight());
    }

    /**
     * Check if the game is over because of the player losing all his lives.
     * @return true if the player has no remaining lives.<br/>
     *         false otherwise.
     */
    private boolean gameOver() {
        return this.playerLife <= 0;
    }

    /**
     * return the currently played Level 
     */
    public Level getCurrentLevel() {
        return this.currentLvl;
    }

    /**
     * Set the game for a new Level
     * 
     * @param lvl the level to be played
     */
    private void setLevel(final Level lvl) {
        this.currentLvl = lvl;
        this.brickList = this.currentLvl.getBricks();
        this.wallList = this.currentLvl.getWalls();
        this.ballList = new ArrayList<>();
        this.ballList.add(new Ball(this.currentLvl.getBallStartingPosition().getX(),
                this.currentLvl.getBallStartingPosition().getY(), this.currentLvl.getBallSpeed(), BALL_STARTING_ANGLE,
                ballRadius, ballRadius));
        this.paddle = new Paddle(this.currentLvl.getPaddleStartingPosition().getX(),
                this.currentLvl.getPaddleStartingPosition().getY(), this.currentLvl.getPaddleSpeed(),
                paddleWidth, ballRadius);
        this.gameStatus = GameStatus.Stopped;
        // TODO
        //
    }

    public int getScore() {
        return this.score;
    }

    public int getLife() {
        return this.playerLife;
    }

    public void setLife(final int lp) {
        this.playerLife = lp;
    }

    public Paddle getPaddle() {
        return this.paddle;
    }

    public List<Ball> getBalls() {
        return this.ballList;
    }

    public List<Brick> getBricks() {
        return Collections.unmodifiableList(this.brickList);
    }

    public List<Wall> getWalls() {
        return Collections.unmodifiableList(this.wallList);
    }

    public GameStatus getGameStatus() {
        return this.gameStatus;
    }
    
    public void setGameStatus(final GameStatus newGameStatus){
        this.gameStatus = newGameStatus;
    }

}
