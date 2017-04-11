package breakout.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * An abstract implementation of the model interface to summarize the main
 * behavior of a generic game.
 *
 */
public abstract class AbstractModel implements Model {

    private final static int BALL_RADIUS = 20;
    private final static double BALL_STARTING_ANGLE = 90;
    private final static int BAR_WIDTH = 130;
    private final static int BAR_HEIGHT = 15;
    private final static int PLAYER_LIFE = 100;

    private Level currentLvl;
    private Iterator<Level> lvlIterator;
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
    public AbstractModel(final List<Level> lvlList) {       
        this.lvlIterator = lvlList.iterator();
        this.currentLvl = this.lvlIterator.next();
        this.ballList = new ArrayList<>();
        this.ballList.add(new Ball(this.currentLvl.getBallStartingPosition().getX(),
                this.currentLvl.getBallStartingPosition().getY(), this.currentLvl.getBallSpeed(), BALL_STARTING_ANGLE,
                BALL_RADIUS, BALL_RADIUS));
        this.bar = new Bar(this.currentLvl.getBarStartingPosition().getX(),
                this.currentLvl.getBarStartingPosition().getY(), this.currentLvl.getBarSpeed(), BAR_WIDTH, BAR_HEIGHT);
        this.brickList = new ArrayList<>(this.currentLvl.getBricks());
        this.wallList = new ArrayList<>(this.currentLvl.getWalls());
        this.score = 0;
        this.playerLife = AbstractModel.PLAYER_LIFE;
        this.gameStatus = GameStatus.Running;

    }

    public void updateAll(final double time) {
        this.bar.update(time , this.wallList);
        this.brickList.stream().forEach(b -> b.update(time));
        this.ballList.stream()
                     .peek(b -> b.update(time))
                     .filter(b -> this.checkFall(b))
                     .iterator()
                     .forEachRemaining(b -> this.ballList.remove(b));
        if (this.ballList.isEmpty()) {
            if (!this.gameOver()) {
                this.playerLife--;
                this.ballList.add(new Ball(this.currentLvl.getBallStartingPosition().getX(),
                        this.currentLvl.getBallStartingPosition().getY(), this.currentLvl.getBallSpeed(),
                        BALL_STARTING_ANGLE, BALL_RADIUS, BALL_RADIUS));
            } else {
                this.gameStatus = GameStatus.Over;
            }
        }
        if (this.brickList.isEmpty()) {
            if (this.lvlIterator.hasNext()) {
                this.setLevel(this.lvlIterator.next());
            } else {
                this.setLevel(this.currentLvl); // If there are no more levels
                                                // you play always the last one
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
                                     System.out.println("Brick collision");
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
            System.out.println("Bar collision");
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
                              .ifPresent(w ->{
                                  System.out.println("Wall collision");
                                  System.out.println(this.ballList.get(0).getVelocity());
                                  ball.bounce(w);
                                  System.out.println(this.ballList.get(0).getVelocity());
                                  this.gameUpdateOnWallCollision(w);
                                  System.out.println(this.ballList.get(0).getVelocity());
                              });
    }

    /**
     * Abstract function that defines the behavior of a particular model when a
     * ball hits a wall
     */
    protected abstract void gameUpdateOnWallCollision(final Wall wall);

    private boolean checkFall(final Ball ball) {
        return (ball.getPosition().getY() > this.bar.getPosition().getY() + this.bar.getBounds().getHeight());
    }

    /**
     * A function to check if the game is over because of the player losing all his lives.
     * @return true if the player has no remaining lives.
     *         false otherwise.
     */
    private boolean gameOver() {
        return this.playerLife <= 0;
    }

    public Level getLevel() {
        return this.currentLvl;
    }

    private void setLevel(final Level lvl) {
        this.currentLvl = lvl;
        this.brickList = this.currentLvl.getBricks();
        this.wallList = this.currentLvl.getWalls();
        this.ballList = new ArrayList<>();
        this.ballList.add(new Ball(this.currentLvl.getBallStartingPosition().getX(),
                this.currentLvl.getBallStartingPosition().getY(), this.currentLvl.getBallSpeed(), BALL_STARTING_ANGLE,
                BALL_RADIUS, BALL_RADIUS));
        this.gameStatus = GameStatus.Running;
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
