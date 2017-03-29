package breakout.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javafx.scene.image.Image;

public class LevelImpl implements Level {
    
    private final List<Brick> bricks;
    private final List<Wall> walls;
    private Image background;
    
    public LevelImpl(){       
        this.bricks = new ArrayList<>(Collections.emptyList());
        this.walls = new ArrayList<>(Collections.emptyList());
        
    }
    
    public void addBrick(final Brick brick){
        this.bricks.add(brick);
    }
    
    public void removeBrick(final Brick b) {    
        this.bricks.remove(b);
        
    }

    public List<Brick> getBricks() {
        return Collections.unmodifiableList(this.bricks);
    }
     
    
    public void setBackground(final Image background){
        this.background = background;
    }

    public Image getBackground() {
        return this.background;
    }
    
    public void addWall(final Wall wall){
        this.walls.add(wall);
    }
    
    public void removeWall(final Wall wall) {    
        this.walls.remove(wall);
    }
        

    public List<Wall> getWalls() {
        return this.walls;
    }

}
