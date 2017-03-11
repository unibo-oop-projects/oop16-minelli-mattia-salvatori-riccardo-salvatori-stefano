package breakout.model;


import java.util.List;

public class ClassicMode implements Model {
    
    private int score;
    private int playerLife;
    private GameObject ball;
    private GameObject bar;
    private List<Brick> brickList;
    private GameStatus gameStatus;
    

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
        // TODO Auto-generated method stub
        return null;
    }

}
