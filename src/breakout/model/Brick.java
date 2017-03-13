package breakout.model;

public interface Brick extends GameObject {

    int getRemainingLife();
    
    int getBrickValue();
    
    void hit();
    
    boolean isDead();
    
}
