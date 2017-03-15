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
   
    void addBrick(Brick b);
    
    void removeBrick(Brick b);
    
    void setBackground(Image img);
    
    Image getBackground(); 

}
