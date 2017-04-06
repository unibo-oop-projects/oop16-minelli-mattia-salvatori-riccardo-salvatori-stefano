package breakout.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * An abstract implementation of the model interface to summarize the main
 * behavior of a generic game.
 *
 */
public abstract class AbstractModel implements Model {

    private final static int BALL_SIZE = 15;
    private final static double BALL_STARTING_ANGLE = -90;
    private final static int STARTING_PLAYER_LIFE = 100;

    private Level lvl;
    private Bar bar;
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
    public AbstractModel(final Level lvl) {
        this.lvl = lvl;
        this.ballList = new ArrayList<>();
        this.ballList.add(new Ball(lvl.getBallStartingPosition().getX(), lvl.getBallStartingPosition().getY(),
                lvl.getBallSpeed(), BALL_STARTING_ANGLE, BALL_SIZE, BALL_SIZE));
        this.bar = new Bar(lvl.getBarStartingPosition().getX(), lvl.getBarStartingPosition().getY(), lvl.getBarSpeed(),
                130, 15);
        this.brickList = new ArrayList<>(lvl.getBricks());
        this.wallList = new ArrayList<>(lvl.getWalls());
        this.score = 0;
        this.playerLife = AbstractModel.STARTING_PLAYER_LIFE;
        this.gameStatus = GameStatus.Running;

    }

    public void updateAll(final double time) {
        this.bar.update(time);
        this.brickList.stream().forEach(b -> b.update(time));
        this.ballList.stream()
                     .peek(b -> b.update(time))
                     .filter(b -> this.checkFall(b)).iterator()
                     .forEachRemaining(b -> this.ballList.remove(b));
        if (this.ballList.isEmpty()) {
            if (!this.gameOver()) {
                this.playerLife--;
                this.ballList.add(new Ball(lvl.getBallStartingPosition().getX(), lvl.getBallStartingPosition().getY(),
                        lvl.getBallSpeed(), BALL_STARTING_ANGLE, BALL_SIZE, BALL_SIZE));
            } else {
                this.gameStatus = GameStatus.Over;
            }
        }
    }

    public void checkCollisions() {
        this.ballList.stream().forEach(ball -> {
            this.brickCollision(ball);
            this.barCollision(ball);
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
                                         this.score += brick.getBrickValue();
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
     * Check if a ball hits the bar. If a collision happens it updates the game
     * and calls the abstract function {@link #gameUpdateOnBarCollision()}.
     * 
     * @param ball
     *            the ball to check
     */
    private void barCollision(final Ball ball) {
        if (ball.collidedWith(this.bar)) {
            ball.bounce(this.bar);
            this.gameUpdateOnBarCollision();
        }
    }

    /**
     * Abstract function that defines the behavior of a particular model when a
     * ball hits the bar
     */
    protected abstract void gameUpdateOnBarCollision();

    /**
     * Check if a ball hits a wall. If a collision happens it updates the game
     * and calls the abstract function {@link #gameUpdateOnWallCollision()}.
     * 
     * @param ball
     */
    private void wallCollision(final Ball ball) {
        this.wallList.stream().filter(w -> w.collidedWith(ball))
                              .findFirst()
                              .ifPresent(w -> ball.bounce(w));
    }

    /**
     * Abstract function that defines the behavior of a particular model when a
     * ball hits a wall
     */
    protected abstract void gameUpdateOnWallCollision();

    private boolean checkFall(final Ball ball) {
        return (ball.getPosition().getY() > this.bar.getPosition().getY() + this.bar.getBounds().getHeight());
    }

    private boolean gameOver() {
        return this.playerLife <= 0;
    }

    public Level getLevel() {
        return this.lvl;
    }

    public void setLevel(final Level lvl) {
        this.lvl = lvl;
        this.brickList = this.lvl.getBricks();
        this.wallList = this.lvl.getWalls();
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

    public Bar getBar() {
        return this.bar;
    }

    public List<Ball> getBalls() {
        return Collections.unmodifiableList(this.ballList);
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

}
