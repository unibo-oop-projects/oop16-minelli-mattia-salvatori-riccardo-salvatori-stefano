package breakout.model;

import java.util.List;

import breakout.model.GameStatus;

public interface Model {
    
    int getScore();
    
    int getLife();
    
    Bar getBar();
    
    Ball getBall();
    
    List<Brick> getBricks();
    
    GameStatus getGameStatus();
    
    void updateAll(final double time);
    
    void checkCollisions();

}
