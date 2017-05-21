package breakout.controller.levels;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import breakout.model.levels.DecoratedLevel;
import breakout.model.levels.LevelEditorImpl;

public final class LevelManager {

    private static final String LEVELS_DIR = System.getProperty("user.home") + File.separator + ".breakout";
    private final File dir = new File(LEVELS_DIR);
    private final List<DecoratedLevel> availableLevels = new ArrayList<>();

    public LevelManager() {
        if (!this.dir.exists()) {
            this.dir.mkdir();

        }
        for (final String file : dir.list()) {
            try {
                this.availableLevels.add(this.loadLevel(file));
            } catch (ClassNotFoundException | IOException e) {
                System.out.println("error while reading file from levels folder (user/.breakout/)");
            }
        }
    }

    public void saveLevel(final DecoratedLevel level) throws IOException {
        final File file = new File(LEVELS_DIR + File.separator + level.getName());
        final ObjectOutputStream levelWriter = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(file)));
        levelWriter.writeObject(level);
        levelWriter.flush();
        levelWriter.close();
        this.availableLevels.add(level);
    }

    public LevelEditorImpl loadLevel(final String fileName) throws IOException, ClassNotFoundException {
        final File file = new File(LEVELS_DIR + File.separator + fileName);
        final ObjectInputStream levelReader = new ObjectInputStream(new BufferedInputStream(new FileInputStream(file)));
        final LevelEditorImpl level = (LevelEditorImpl) levelReader.readObject();
        levelReader.close();
        return level;
    }

    public void deleteLevel(final String fileName) {
        final File file = new File(LEVELS_DIR + File.separator + fileName);
        this.availableLevels.stream().filter(level -> level.getName().equals(fileName)).findFirst()
                .ifPresent(level -> this.availableLevels.remove(level));
        file.delete();
    }

    public List<DecoratedLevel> getAvailableLevels() {
        return Collections.unmodifiableList(this.availableLevels);
    }

}
