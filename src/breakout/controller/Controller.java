package breakout.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import breakout.controller.levels.LevelManager;
import breakout.model.levels.DecoratedLevel;
import breakout.view.AdvancedGameScene;
import javafx.scene.image.Image;
import javafx.scene.media.AudioClip;

/**
 * 
 */
public final class Controller {
    private static final Controller SINGLETON = new Controller();

    private final LevelManager levelManager;
    private GameLoop currentLoop;
    private final List<DecoratedLevel> toPlay = new ArrayList<>();
    private Image ballImage;
    private Image paddleImage;

    private Controller() {
        this.levelManager = new LevelManager();

    }

    /**
     * Starts a new AdvancedGame.
     * 
     * @param scene
     *            the scene that where the game has to be played
     */
    public void startAdvancedGame(final AdvancedGameScene scene) {
        this.currentLoop = new AdvancedGameLoop(scene);
        this.currentLoop.start();
    }

    /**
     * Pause the current game.
     */
    public void pause() {
        this.currentLoop.stop();
    }

    /**
     * Resume the current game.
     */
    public void resume() {
        this.currentLoop.start();
    }

    /**
     * Starts a new ClassicGame.
     * 
     * @param scene
     *            the scene that where the game has to be played
     */
    /*
     * public void startClassicGame(final ClassicGameScene scene) {
     * this.currentLoop = new ClassicGameLoop(scene);
     * 
     * }
     */

    public boolean gameIsRunning() {
        return this.currentLoop.isRunning();
    }

    /**
     * Clears the list of levels that has to be played.
     */
    public void clearToPlayList() {
        this.toPlay.clear();
    }

    /**
     * Takes a list of level names in input and adds the to the levels to play.
     * 
     * @param list
     *            the list of level names
     */
    public void addLevelsToPlay(final List<String> list) {
        for (final String name : list) {
            this.toPlay.add(this.levelManager.getAvailableLevels().stream()
                                             .filter(level -> level.getName().equals(name)).findFirst().get());
        }
    }

    /**
     * @return The list of levels that the user has decided to play
     */

    public List<DecoratedLevel> getLevelsToPlay() {
        return Collections.unmodifiableList(this.toPlay);
    }

    /**
     * Set the images that the ball and the paddle will have during the game.
     * 
     * @param ballImage
     * @param paddleImage
     */
    public void setPlayer(final Image ballImage, final Image paddleImage) {
        this.ballImage = ballImage;
        this.paddleImage = paddleImage;
    }

    public Image getBallImage() {
        return this.ballImage;
    }

    public Image getPaddleImage() {
        return this.paddleImage;
    }

    public void playSound(final AudioClip sound) {
        sound.play();
    }

    public static Controller get() {
        return SINGLETON;
    }

}
