package breakout.model;

import javafx.geometry.Rectangle2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javafx.geometry.Point2D;
import javafx.scene.image.Image;

public class LevelImpl implements Level {
    
    private List<Brick> bricks = new ArrayList<>(Collections.emptyList());
    private List<Wall> walls = new ArrayList<>(Collections.emptyList());
    private int ballSpeed = 800;
    private int barSpeed = 900;
    private Rectangle2D worldBoundaries;
    private Image background;
    
    public LevelImpl(final Rectangle2D worldBoundaries){  
        this.worldBoundaries = worldBoundaries;
    }
    
    public void addBrick(final Brick brick){
        this.bricks.add(brick);
    }
    
    public void removeBrick(final Brick b) {    
        this.bricks.remove(b);      
    }

    public List<Brick> getBricks() {
        final List<Brick> bricksCopy = new ArrayList<>(this.bricks);
        return bricksCopy;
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
    
    public int getBallSpeed() {
        return this.ballSpeed;
    }

    public int getBarSpeed() {
        return this.barSpeed;
    }

    @Override
    public Point2D getBallStartingPosition() {
        return new Point2D(this.worldBoundaries.getWidth()/2, this.worldBoundaries.getHeight()/2);
    }

    @Override
    public Point2D getBarStartingPosition() {
        return new Point2D(this.worldBoundaries.getWidth()/2 - 50, this.worldBoundaries.getHeight()-200);
    }

}
