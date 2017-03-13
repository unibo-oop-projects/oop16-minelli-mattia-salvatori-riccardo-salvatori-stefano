package breakout.model;

import java.util.List;

public class ClassicMode implements Model {

    private final static int CLASSIC_PLAYER_LIFE = 3;

    private int score = 0;
    private int playerLife = CLASSIC_PLAYER_LIFE;
    private Ball ball;
    private Bar bar;
    private List<Brick> brickList;
    private GameStatus gameStatus = GameStatus.Running;

    public ClassicMode(final List<Brick> brickList) {
        this.brickList = brickList;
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
        for (Brick b : this.brickList) {
            if (this.ball.intersects(b)) {
                this.ball.bounce();
                b.hit();
            }
            if (!b.isDead()) {
                b.update(time);
            } else {
                this.brickList.remove(b);
            }
        }
        this.bar.update(time);
        if (this.ball.intersects(this.bar)) {
            this.ball.bounce();
        }

    }

}
