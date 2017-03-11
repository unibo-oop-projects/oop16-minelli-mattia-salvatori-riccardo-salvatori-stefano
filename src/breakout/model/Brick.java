package breakout.model;

public interface Brick extends GameObject {
    
    BrickType getType();
    
    void setType(final BrickType type);
    
    int getRemainingLife();
    
}
