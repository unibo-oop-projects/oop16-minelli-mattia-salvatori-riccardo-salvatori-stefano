package breakout.model;

import javafx.geometry.Rectangle2D;

import java.awt.Toolkit;
import java.io.File;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import breakout.model.entities.Brick;
import breakout.model.entities.BrickType;
import breakout.model.entities.Wall;
import breakout.model.levels.DecoratedLevel;
import breakout.view.graphics.Colors;
import javafx.scene.image.Image;
import javafx.util.Pair;

public class LevelImpl implements DecoratedLevel, Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 8273192489019105120L;
    private static final int SPAWN_PROBABILITY = 15;
    private final List<Pair<Brick, Colors>> bricks = new ArrayList<>();
    private final List<Pair<Wall, Colors>> walls = new ArrayList<>();

    private final int prob = SPAWN_PROBABILITY;
    private String name;
    private transient Image background;

    public LevelImpl(final Rectangle2D worldBoundaries) {
    }

    public void addBrick(final Brick brick, final Colors color) {
        this.bricks.add(new Pair<>(brick, color));
    }

    public void removeBrick(final Brick b) {
        this.bricks.remove(this.bricks.stream().filter(p -> p.getKey().equals(b)).findFirst().orElse(null));
    }

    public List<Brick> getBricks() {
        return new ArrayList<>(this.bricks.stream().map(p -> p.getKey()).collect(Collectors.toList()));
    }

    public List<Pair<Brick, Colors>> getBricksWithColors() {
        return new ArrayList<>(this.bricks);
    }

    public List<Wall> getWalls() {
        return new ArrayList<>(this.walls.stream().map(p -> p.getKey()).collect(Collectors.toList()));
    }

    public List<Pair<Wall, Colors>> getWallsWithColors() {
        return new ArrayList<>(this.walls);
    }

    public void setBackground(final Image background) {
        this.background = background;
    }

    public Image getBackground() {
        return this.background;
    }

    public void setName(final String name) {
        this.name = name;
    }

    public void addWall(final Wall wall, final Colors color) {
        this.walls.add(new Pair<>(wall, color));
    }

    public void removeWall(final Wall wall) {
        this.walls.remove(this.walls.stream().filter(p -> p.getKey().equals(wall)).findFirst().orElse(null));
    }

    @Override
    public int getSpawnProb() {
        return this.prob;
    }

    @Override
    public String getName() {
        return this.name;
    }

}
