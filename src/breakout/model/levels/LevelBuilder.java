package breakout.model.levels;

import java.util.Objects;

import breakout.model.entities.BrickType;
import breakout.view.graphics.Backgrounds;
import breakout.view.graphics.Colors;
import javafx.util.Pair;

public class LevelBuilder {

    private final LevelEditorImpl level = new LevelEditorImpl();

    public LevelBuilder list(final Grid<Pair<BrickType, Colors>> brickList) throws IllegalArgumentException {
        if (!brickList.isEmpty()) {
            this.level.setList(brickList);
            return this;
        } else {
            throw new IllegalArgumentException("No bricks in the list");
        }
    }

    public LevelBuilder background(final Backgrounds image) throws IllegalArgumentException, NullPointerException {
        this.level.setBackground(image);
        return this;
    }

    public LevelBuilder name(final String name) throws IllegalArgumentException, NullPointerException {
        Objects.requireNonNull(name);
        if (!name.isEmpty()) {
            this.level.setName(name);
            return this;
        } else {
            throw new IllegalArgumentException("Invalid name");
        }
    }

    public LevelBuilder spawnProb(final int prob) throws IllegalArgumentException {
        if (prob > 0 && prob < 100) {
            this.level.setSpawn(prob);
            return this;
        } else {
            throw new IllegalArgumentException("invalid probability");
        }
    }

    public LevelEditorImpl build() {
        return this.level;
    }
}
