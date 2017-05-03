package breakout.model;

import javafx.geometry.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import breakout.model.entities.Brick;
import breakout.model.entities.Wall;
import breakout.view.graphics.Colors;
import breakout.view.utils.ViewUtils;
import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.util.Pair;

public class LevelImpl implements Level {

    private static final int SPAWN_PROBABILITY = 60;
    private final List<Pair<Brick, Colors>> bricks = new ArrayList<>();
    private final List<Pair<Wall, Colors>> walls = new ArrayList<>();

    private final Rectangle2D worldBoundaries;
    private final int prob = SPAWN_PROBABILITY;
    private Image background;

    public LevelImpl(final Rectangle2D worldBoundaries) {
        this.worldBoundaries = worldBoundaries;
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

    public void addWall(final Wall wall, final Colors color) {
        this.walls.add(new Pair<>(wall, color));
    }

    public void removeWall(final Wall wall) {
        this.walls.remove(this.walls.stream().filter(p -> p.getKey().equals(wall)).findFirst().orElse(null));
    }

    @Override
    public Point2D getBallStartingPosition() {
        return new Point2D(this.worldBoundaries.getWidth() / 2, this.worldBoundaries.getHeight() / 2);
    }

    @Override
    public Point2D getPaddleStartingPosition() {
        return new Point2D(this.worldBoundaries.getWidth() / 2 - ViewUtils.widthScaledToScreen(0.0521),
                this.worldBoundaries.getHeight() - ViewUtils.heightScaledToScreen(0.2222));
    }

    @Override
    public int getPowerUpSpawnProbability() {
        return this.prob;
    }

}
