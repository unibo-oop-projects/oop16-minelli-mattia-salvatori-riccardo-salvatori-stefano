package breakout.model.levels;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import breakout.model.entities.Wall;
import javafx.geometry.Point2D;
import breakout.model.entities.Brick;
import breakout.model.entities.BrickImpl;
import breakout.model.entities.BrickType;
import breakout.model.entities.BrickStructure;
import breakout.view.graphics.Colors;
import javafx.scene.image.Image;
import javafx.util.Pair;

/**
 * Implementation of a decorated level.
 *
 */
public class LevelEditorImpl implements DecoratedLevel, Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -4909904128628244456L;

    private static final double BRICK_WIDTH = 63.5;
    private static final double BRICK_HEIGHT = 25.5;

    private String name;
    private int spawn;
    private Image background;
    private Map<Brick, Colors> listaBrick = new HashMap<>();

    public LevelEditorImpl() {

    }

    public void setList(final Map<Pair<Integer, Integer>, Pair<BrickStructure, Colors>> listaBrick) {
        listaBrick.forEach((k, v) -> {
            this.addBrick(k, v.getKey(), v.getValue());
        });
    }

    public void addBrick(final Pair<Integer, Integer> position, final BrickStructure b, final Colors c) {
        final Brick brick = new BrickImpl(BrickType.SIMPLE_ADVANCED,
                new Point2D(BRICK_WIDTH * position.getKey(), BRICK_HEIGHT * position.getValue()), BRICK_WIDTH,
                BRICK_HEIGHT);
        this.listaBrick.put(brick, c);
    }

    public void removeBrick(final Pair<Integer, Integer> position, final BrickStructure b, final Colors c) {
        final Brick brick = new BrickImpl(BrickType.SIMPLE_ADVANCED,
                new Point2D(BRICK_WIDTH * position.getKey(), BRICK_HEIGHT * position.getValue()), BRICK_WIDTH,
                BRICK_HEIGHT);
        this.listaBrick.remove(brick);
    }

    public void setSpawn(int p) {
        this.spawn = p;
    }

    public void setBackground(Image p) {
        this.background = p;
    }

    public List<Pair<Brick, Colors>> getBricksWithColors() {
        return this.listaBrick.keySet().stream().map(q -> new Pair<>(q, listaBrick.get(q)))
                .collect(Collectors.toList());
    }

    public List<Brick> getBricks() {
        return this.listaBrick.keySet().stream().collect(Collectors.toList());
    }

    public List<Wall> getWalls() {
        return null;
    }

    public List<Pair<Wall, Colors>> getWallsWithColors() {
        return null;

    }

    public void setName(final String name) {
        this.name = name;

    }

    @Override
    public int getSpawnProb() {
        return this.spawn;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Image getBackground() {
        return this.background;
    }
}
