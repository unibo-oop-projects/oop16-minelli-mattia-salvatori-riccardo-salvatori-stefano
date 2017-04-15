package breakout.model;

import javafx.geometry.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import breakout.view.Colors;
import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.util.Pair;

public class LevelImpl implements Level {
    
    private List<Pair<Brick,Colors>> bricks = new ArrayList<>();
    private List<Pair<Wall,Colors>> walls = new ArrayList<>();
    private int ballSpeed = 500;
    private int barSpeed = 900;
    private Rectangle2D worldBoundaries;
    private int prob = 20;
    private Image background;
    
    public LevelImpl(final Rectangle2D worldBoundaries){  
        this.worldBoundaries = worldBoundaries;
    }
    
    public void addBrick(final Brick brick, final Colors color){
        this.bricks.add(new Pair<>(brick, color));
    }
    
    public void removeBrick(final Brick b) {    
        this.bricks.remove(this.bricks.stream().filter(p -> p.getKey().equals(b)).findFirst().orElse(null));      
    }
    
    public List<Brick> getBricks() {
        return  new ArrayList<>(this.bricks.stream().map(p -> p.getKey()).collect(Collectors.toList()));
    }

    public List<Pair<Brick, Colors>> getBricksWithColors() {
        return  new ArrayList<>(this.bricks);
    }
     
    public List<Wall> getWalls() {
        return  new ArrayList<>(this.walls.stream().map(p -> p.getKey()).collect(Collectors.toList()));
    }
    
    public List<Pair<Wall, Colors>> getWallsWithColors() {
        return new ArrayList<>(this.walls);
    }
    
    public void setBackground(final Image background){
        this.background = background;
    }

    public Image getBackground() {
        return this.background;
    }
    
    public void addWall(final Wall wall, final Colors color){
        this.walls.add(new Pair<>(wall, color));
    }
    
    public void removeWall(final Wall wall) {    
        this.walls.remove(this.walls.stream().filter(p -> p.getKey().equals(wall)).findFirst().orElse(null));      
    }
    
    public int getBallSpeed() {
        return this.ballSpeed;
    }

    public int getPaddleSpeed() {
        return this.barSpeed;
    }

    @Override
    public Point2D getBallStartingPosition() {
        return new Point2D(this.worldBoundaries.getWidth()/2, this.worldBoundaries.getHeight()/2);
    }

    @Override
    public Point2D getPaddleStartingPosition() {
        return new Point2D(this.worldBoundaries.getWidth()/2 -75, this.worldBoundaries.getHeight()-200);
    }

    @Override
    public int getPowerUpSpawnProbability() {
        // TODO Auto-generated method stub
        return this.prob;
    }

}
