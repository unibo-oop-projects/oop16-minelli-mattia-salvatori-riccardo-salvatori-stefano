package breakout.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import breakout.controller.levels.LevelManager;
import breakout.model.ClassicFactory;
import breakout.model.entities.BrickImpl;
import breakout.model.entities.BrickType;
import breakout.model.entities.Wall.WallPos;
import breakout.model.levels.DecoratedLevel;
import breakout.model.levels.LevelEditorImpl;
import breakout.view.AdvancedGameScene;
import breakout.view.ClassicGameScene;
import breakout.view.graphics.Colors;
import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.scene.media.AudioClip;
import javafx.util.Pair;

/**
 * 
 */
public final class Controller {
    private static final int BRICK_PER_ROW = 1;
    private static final int ROWS = 6;
    private static final double WALL_WIDTH = 61;
    private static final double BRICK_WIDTH = 60;
    private static final double BRICK_HEIGHT = 25.5;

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
     * Getter for the singleton.
     * 
     * @return the Controller
     */
    public static Controller get() {
        return SINGLETON;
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

    public void startClassicGame(final ClassicGameScene scene) {
        final LevelEditorImpl classicLevel = new LevelEditorImpl();
        for (int i = 0; i < ROWS; i++) {
            Colors color = null;
            BrickType type = null;
            for (int j = 0; j < BRICK_PER_ROW; j++) {
                switch(i) {
                case 0:
                    color = Colors.CLASSICRED;
                    type = BrickType.SEVEN_CLASSIC;
                    break;
                case 1:
                    color = Colors.CLASSICORANGE;
                    type = BrickType.FIVE_CLASSIC;
                    break;
                case 2:
                    color = Colors.CLASSICBROWN;
                    type = BrickType.THREE_CLASSIC;
                    break;
                case 3:
                    color = Colors.CLASSICYELLOW;
                    type = BrickType.THREE_CLASSIC;
                    break;
                case 4:
                    color = Colors.CLASSICGREEN;
                    type = BrickType.ONE_CLASSIC;
                    break;
                case (ROWS - 1):
                    color = Colors.CLASSICBLUE;
                    type = BrickType.ONE_CLASSIC;
                    break;
                default:
                    color = Colors.CLASSICBLUE;
                    type = BrickType.ONE_CLASSIC;
                }
                new BrickImpl(type, new Point2D((j + 1) * BRICK_WIDTH + WALL_WIDTH, (i + 3) * BRICK_HEIGHT + 128),
                        BRICK_WIDTH, BRICK_HEIGHT);
                classicLevel.addBrick(new Pair<>(i + 3, j + 1), type, color);
            }
        }
        classicLevel.addWall(ClassicFactory.get().createWall(WallPos.UP), Colors.CLASSICGREY);
        classicLevel.addWall(ClassicFactory.get().createWall(WallPos.LEFT), Colors.CLASSICGREY);
        classicLevel.addWall(ClassicFactory.get().createWall(WallPos.RIGHT), Colors.CLASSICGREY);
        this.currentLoop = new ClassicGameLoop(scene, classicLevel);
        this.currentLoop.start();
    }

    /**
     * 
     * @return true if the loop is actually running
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
     *            image of the ball
     * @param paddleImage
     *            imgae of the paddle
     */
    public void setPlayer(final Image ballImage, final Image paddleImage) {
        this.ballImage = ballImage;
        this.paddleImage = paddleImage;
    }

    /**
     * @return the ball image choosen by the user.
     */
    public Image getBallImage() {
        return this.ballImage;
    }

    /**
     * @return the paddle image choosen by the user.
     */
    public Image getPaddleImage() {
        return this.paddleImage;
    }

    /**
     * Play a sound.
     * 
     * @param sound
     *            the sound to be played
     */
    public void playSound(final AudioClip sound) {
        sound.play();
    }


}
