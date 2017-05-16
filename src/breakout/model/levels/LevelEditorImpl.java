package breakout.model.levels;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import breakout.model.entities.Wall;
import breakout.model.AdvancedFactory;
import breakout.model.entities.Brick;
import breakout.model.entities.BrickType;
import breakout.view.graphics.Colors;
import javafx.scene.image.Image;
import javafx.util.Pair;
import breakout.view.graphics.Images;

/**
 * Implementation of a decorated level.
 *
 */
public class LevelEditorImpl implements DecoratedLevel, Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -4909904128628244456L;

    private String name;
    private int spawn;
    private transient Image backgroundImage = null;
    private String imageName;
    private final Map<Pair<Integer, Integer>, Pair<BrickType, Colors>> listaBrick = new HashMap<>();
    private final transient Map<Wall, Colors> walls = new HashMap<>();

    /**
     * 
     * @return the level grid
     */
    public Map<Pair<Integer, Integer>, Pair<BrickType, Colors>> getGrid() {
        return this.listaBrick;
    }

    /**
     * Clear the current level and creates a new one with the list in inpu.
     * 
     * @param listaBrick
     *            the level you want to set
     */
    public void setList(final Map<Pair<Integer, Integer>, Pair<BrickType, Colors>> listaBrick) {
        this.listaBrick.clear();
        listaBrick.forEach((k, v) -> {
            this.addBrick(k, v.getKey(), v.getValue());
        });
    }

    /**
     * Add a brick in the level.
     * 
     * @param position
     *            the position in the grid
     * @param b
     *            the brick type
     * @param c
     *            the color
     */
    public void addBrick(final Pair<Integer, Integer> position, final BrickType b, final Colors c) {
        this.listaBrick.put(position, new Pair<>(b, c));
    }

    /**
     * Set spawn probability of the level.
     * 
     * @param p
     *            the probability of a powerup spawning from a brick
     */
    public void setSpawn(final int p) {
        this.spawn = p;
    }

    /**
     * Set the path of the background image in the level.
     * 
     * @param image
     *            the path to background image
     */
    public void setBackground(final String image) {
        this.imageName = image;
    }

    /**
     * {@inheritDoc}
     */
    public List<Pair<Brick, Colors>> getBricksWithColors() {
        final List<Pair<Brick, Colors>> toReturn = new ArrayList<>();
        this.listaBrick.forEach((position, brick) -> toReturn
                .add(new Pair<>(AdvancedFactory.get().createBrick(brick.getKey(), position), brick.getValue())));
        return toReturn;
    }

    /**
     * {@inheritDoc}
     */
    public List<Brick> getBricks() {
        final List<Brick> toReturn = new ArrayList<>();
        this.listaBrick.forEach(
                (position, brick) -> toReturn.add(AdvancedFactory.get().createBrick(brick.getKey(), position)));
        return toReturn;
    }

    /**
     * {@inheritDoc}
     */
    public List<Wall> getWalls() {
        return new ArrayList<>(this.walls.keySet().stream().collect(Collectors.toList()));
    }

    /**
     * Add a wall to the level.
     * 
     * @param wall
     *            the wall to add
     * @param color
     *            the color of the wall
     */
    public void addWall(final Wall wall, final Colors color) {
        this.walls.put(wall, color);
    }

    /**
     * {@inheritDoc}
     */
    public List<Pair<Wall, Colors>> getWallsWithColors() {
        return this.walls.keySet()
                .stream()
                .map(wall -> new Pair<>(wall, this.walls.get(wall)))
                .collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    public String pathToBackgroundImage() {
        return this.imageName;
    }

    /**
     * Set the name of the level.
     * 
     * @param name
     *            the name
     */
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
    public Image getBackgroundImage() {
        if (Objects.isNull(this.backgroundImage)) {
            this.backgroundImage = Images.BACKGROUNDS.getBackgroundImage(this.imageName);
        }
        return this.backgroundImage;
    }

}
