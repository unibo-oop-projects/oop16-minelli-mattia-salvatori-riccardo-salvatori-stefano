package breakout.model;


import java.util.List;

public class ClassicMode implements Model {
    
    public static int CLASSIC_PLAYER_LIFE = 3;
    
    private int score = 0;
    private int playerLife = CLASSIC_PLAYER_LIFE;
    private GameObject ball;
    private GameObject bar;
    private List<Brick> brickList;
    private GameStatus gameStatus = GameStatus.Running;
    private double time;
    
    public  ClassicMode(final List<Brick> brickList , final double time) {
        this.brickList = brickList;
        this.time = time;
        
        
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
    public void updateAll() {
        
    }

}
