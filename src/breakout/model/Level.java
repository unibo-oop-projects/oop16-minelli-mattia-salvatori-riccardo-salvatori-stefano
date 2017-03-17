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
   
    void addBrick(final Brick b);
    
    void removeBrick(final Brick b);
    
    void setBackground(final Image img);
    
    Image getBackground(); 

}
