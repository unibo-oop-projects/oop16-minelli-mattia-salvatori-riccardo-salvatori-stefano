package breakout.model;

import java.util.List;

import javafx.scene.image.Image;

/**
 * An interface that defines the property of a Level.
 * @author Ste
 *
 */

public interface Level {
    
    List<Brick> getBricks();
    
    List<Wall>  getWalls();
    
    void addBrick(final Brick b);
    
    void removeBrick(final Brick b);
    
    void addWall(final Wall w);
    
    void removeWall(final Wall w);
    
    void setBackground(final Image img);
    
    Image getBackground(); 

}
