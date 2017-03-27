package breakout.model;

import java.util.ArrayList;

import java.util.List;

import javax.management.timer.Timer;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
public class ClassicMode implements Model {

    private final static int CLASSIC_PLAYER_LIFE = 3;
    private final static int FIRST_STEP = 16;
    
    
    private final Point2D startingPos;
    private int score = 0;
    private int playerLife = CLASSIC_PLAYER_LIFE;
    private Ball ball;
    private Bar bar;
    private List<Brick> brickList;
    private GameStatus gameStatus = GameStatus.Running;
    private Timer timer = new Timer();
    private int step = FIRST_STEP;

    public ClassicMode(final Level lvl , final Point2D ballPos , final Point2D barPos) {
        this.startingPos = ballPos;
        this.ball = new Ball(ballPos, new Point2D(0, 10), new Rectangle2D(ballPos.getX(), ballPos.getY(), 10, 10));
        this.bar = new Bar(barPos, new Point2D(0, 0), new Rectangle2D(barPos.getX(),barPos.getY() , 100, 200));
        if(lvl!=null){
            this.brickList = new ArrayList<>(lvl.getBricks());
        }
        this.timer.start();
    }

    @Override
    public int getScore() {
        return this.score;
    }

    @Override
    public int getLife() {
        return this.playerLife;
    }

    @Override
    public GameStatus getGameStatus() {
        return this.gameStatus;
    }

    @Override
    public void updateAll(final double time) {
        this.ball.update(time);
        if(this.checkFall()){
            this.ball = new Ball(this.startingPos, new Point2D(0, 10), new Rectangle2D(0, 0, 0, 0));           
            this.playerLife--;
        }
        if (this.gameOver()) {
            this.gameStatus = GameStatus.Over;
            
            //
            //
        }
        this.bar.update(time);
        for (Brick b : this.brickList) {
            if (this.ball.intersects(b)) {
                this.ball.bounce();
                b.hit();
            }
            if (!b.isDead()) {
                b.update(time);
            } else {
                this.score += b.getBrickValue();
                this.brickList.remove(b);
            }
        }

        if (this.ball.intersects(this.bar)) {
            this.ball.bounce();
        }

    }

   
    
    private boolean gameOver() {
        return this.playerLife <= 0;
    }

    private boolean checkFall() {
        return (this.ball.getPosition().getY() - this.ball.getRadius() <= 0);
    }

    @Override
    public Bar getBar() {
        return this.bar;
    }

}
