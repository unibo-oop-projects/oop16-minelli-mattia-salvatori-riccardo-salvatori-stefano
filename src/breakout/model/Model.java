package breakout.model;

import breakout.model.GameStatus;

public interface Model {
    
    int getScore();
    
    int getLife();
    
    GameStatus getGameStatus();
    
    void updateAll(final double time);

}
