package breakout.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;

public class ClassicMode implements Model {

    private final static int CLASSIC_PLAYER_LIFE = 3;
    private final static int INIT_VEL_X = 0;
    private final static int INIT_VEL_Y = 350;
    //private final static int FIRST_STEP = 16;

    private final Point2D ballStartingPos;
    private int score = 0;
    private int playerLife = CLASSIC_PLAYER_LIFE;
    private Ball ball;
    private Bar bar;
    private List<Brick> brickList = Collections.emptyList();
    private List<Wall> wallList ;
    private GameStatus gameStatus = GameStatus.Running;
    private final Rectangle2D worldBoundaries;

    public ClassicMode(final Rectangle2D worldBoundaries, final Level lvl) {
        this.worldBoundaries = worldBoundaries;
        final Point2D barStartingPos = new Point2D(this.worldBoundaries.getWidth() / 2,
                this.worldBoundaries.getHeight() - 200);
        this.ballStartingPos = new Point2D(this.worldBoundaries.getWidth() / 2, this.worldBoundaries.getHeight() - 400);
        this.ball = new Ball(this.ballStartingPos.getX(), this.ballStartingPos.getY(), INIT_VEL_X, INIT_VEL_Y, 15, 15);
        this.bar = new Bar(barStartingPos.getX(), barStartingPos.getY(), 0, 0, 130, 15);
        this.brickList = new ArrayList<>(lvl.getBricks());
        this.wallList = new ArrayList<>(lvl.getWalls());
    }
    
    public Bar getBar() {
        return this.bar;
    }

    public Ball getBall() {
        return this.ball;
    }

    public List<Brick> getBricks() {
        return this.brickList;
    }

    public int getScore() {
        return this.score;
    }

    public int getLife() {
        return this.playerLife;
    }

    public GameStatus getGameStatus() {
        return this.gameStatus;
    }

    public void updateAll(final double time) {
        this.ball.update(time);
        this.bar.update(time);
        if (this.checkFall()) {
            System.out.println("FALLen");
            this.ball = new Ball(this.ballStartingPos.getX(),this.ballStartingPos.getY(),0,350, 15 , 15);
            this.playerLife--;
        }
        if (this.gameOver()) {
            this.gameStatus = GameStatus.Over;
            // TODO fare altra roba
            //
        }

        for (Brick b : this.brickList) {
            b.update(time);
        }
    }

    public void checkCollisions() {
        this.brickCollision();
        this.barCollision();
        this.wallCollision();
    }
    
    private void brickCollision(){
        final Iterator<Brick> iter = brickList.iterator();
        int f = 0; //TODO da cambiare
        while (iter.hasNext() && f==0) {
            final Brick b = iter.next();
            if (this.ball.intersects(b)) {
                this.ball.bounce(b);
                b.hit();
                if (b.isDead()) {
                    this.score += b.getBrickValue();
                    iter.remove();
                }
                f=1;
            }
        }
    }
    
    private void barCollision(){
        if (this.ball.intersects(this.bar)) {
            this.ball.bounce(this.bar);
        }
        for(final Wall w : this.wallList){
            if(this.bar.intersects(w)){
                this.bar.setPosition(this.bar.getPosition().getX(),this.bar.getPosition().getY());
            }
        }
    }
    
    private void wallCollision() {
        for (final Wall w : this.wallList) {
            if (this.ball.intersects(w)) {
                this.ball.bounce(w);
            }
        }
    }

    private boolean gameOver() {
        return this.playerLife <= 0;
    }

    private boolean checkFall() {
       /* System.out.println(this.ball.getPosition().getY());
        System.out.println(this.worldBoundaries.getHeight());*/
        return (this.ball.getPosition().getY() >= this.worldBoundaries.getHeight());
    }



}
