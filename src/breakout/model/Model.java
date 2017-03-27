package breakout.model;

import breakout.model.GameStatus;

public interface Model {
    
    int getScore();
    
    int getLife();
    
    Bar getBar();
    
    GameStatus getGameStatus();
    
    void updateAll(final double time);

}
