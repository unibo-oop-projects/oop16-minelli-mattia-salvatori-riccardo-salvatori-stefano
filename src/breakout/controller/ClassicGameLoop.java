package breakout.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import breakout.model.ClassicMode;
import breakout.model.GameStatus;
import breakout.model.Model;
import breakout.model.entities.Brick;
import breakout.model.entities.Paddle;
import breakout.model.entities.Wall;
import breakout.model.levels.DecoratedLevel;
import breakout.model.physics.GameObject;
import breakout.view.ClassicGameScene;
import breakout.view.graphics.Colors;
import breakout.view.graphics.Images;
import breakout.view.graphics.Images.ColoredEntities;
import javafx.application.Platform;
import javafx.scene.image.Image;

/**
 * 
 *
 */
public final class ClassicGameLoop extends Thread implements GameLoop {
    private static final int TARGET_FPS = 60;
    private static final long OPTIMAL = (long) (1000 / ((double) TARGET_FPS));
    private static final boolean DEBUG = true;

    private final ClassicGameScene gameScene;
    private final ClassicMode model;
    private long lastTime;
    private int frameSinceLastFpsUpdate;
    private float secondsSinceLastFpsUpdate;
    private boolean running;
    private boolean paused;
    private final Map<Brick, Image> bricks = new HashMap<>();
    private final Image ball = Images.getImages().getColoredImage(ColoredEntities.BALLS, Colors.CLASSICRED);
    private final Image paddle = Images.getImages().getColoredImage(ColoredEntities.PADDLES, Colors.CLASSICRED);
    private final Image wall = Images.getImages().getColoredImage(ColoredEntities.SIMPLE_BRICKS, Colors.CLASSICGREY);

    // Input
    private final InputHandler inputHandler;

    // Sounds
    private final SoundManager soundManager;

    /**
     * 
     * @param gameScene
     *            the scene where the loop has to run
     * @param level
     *            the level
     */
    public ClassicGameLoop(final ClassicGameScene gameScene, final DecoratedLevel level) {
        super();
        this.setDaemon(true);
        this.model = Model.createClassicGame(level);
        this.lastTime = 0;
        this.gameScene = gameScene;
        level.getBricksWithColors().forEach(pair -> {
            final Brick brick = pair.getKey();
            final Colors color = pair.getValue();
            bricks.put(brick, Images.getImages().getColoredImage(ColoredEntities.SIMPLE_BRICKS, color));
        });

        // Input
        this.inputHandler = input -> {
            switch (input) {
            case RIGHT:
                this.model.getPaddle().moveRight();
                break;
            case LEFT:
                this.model.getPaddle().moveLeft();
                break;
            case START:
                this.model.start();
                break;
            default:
                break;
            }
        };

        this.soundManager = object -> {
            if (object instanceof Brick) {
                Sounds.get().getSound(Sounds.AvailableSounds.CLASSIC_BRICK_HIT).play();
            } else if (object instanceof Paddle || object instanceof Wall) {
                Sounds.get().getSound(Sounds.AvailableSounds.CLASSIC_PADDLE_HIT).play();
            }
        };

    }

    /**
     */
    public void run() {
        this.running = true;
        this.lastTime = System.currentTimeMillis();
        while (this.running) {
            final long now = System.currentTimeMillis();
            final double elapsed = (now - lastTime) / 1000f;
            lastTime = now;
            inputHandler.resolveAll(gameScene.getInputs());
            if (!this.paused) {
                final List<GameObject> collisions = model.checkCollisions();
                model.updateAll(elapsed);
                if (model.getGameStatus().equals(GameStatus.Over)) {
                    this.pause();
                    gameScene.gameFinished();
                }
                this.handleSounds(collisions);
                this.render();
                if (DEBUG) {
                    this.updateFPS(elapsed);
                }
                this.waitOptimalTime();
            }
        }
        try {
            this.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

    private void render() {
        final Runnable render = () -> {
            gameScene.clearCanvas(null);
            // Draw all bricks still present in the level
            model.getBricks().forEach(b -> {
                if (bricks.containsKey(b)) {
                    final Image toDraw = bricks.get(b);
                    gameScene.draw(toDraw, b.getPosition().getX(), b.getPosition().getY(), b.getBounds().getWidth(),
                            b.getBounds().getHeight());
                }
            });
            model.getBalls().forEach(b -> gameScene.draw(ball, b.getPosition().getX(), b.getPosition().getY(),
                    b.getBounds().getWidth(), b.getBounds().getHeight()));

            gameScene.draw(paddle, model.getPaddle().getPosition().getX(), model.getPaddle().getPosition().getY(),
                    model.getPaddle().getBounds().getWidth(), model.getPaddle().getBounds().getHeight());

            model.getWalls().forEach(w -> gameScene.draw(wall, w.getPosition().getX(), w.getPosition().getY(),
                    w.getBounds().getWidth(), w.getBounds().getHeight()));

            gameScene.updateScore(model.getScore());
            gameScene.updateLife(model.getLife());
            if (!DEBUG) {
                gameScene.updateLevel(String.valueOf(model.getLevelCount()));
            }
        };
        Platform.runLater(render);

    }

    private void handleSounds(final List<GameObject> collisions) {
        this.soundManager.playAll(collisions);
    }

    private void updateFPS(final double elapsed) {
        this.secondsSinceLastFpsUpdate += elapsed;
        this.frameSinceLastFpsUpdate++;
        if (this.secondsSinceLastFpsUpdate > 0.5f) {
            final int fps = Math.round(this.frameSinceLastFpsUpdate / this.secondsSinceLastFpsUpdate);
            gameScene.updateLevel(String.valueOf(fps));
            this.secondsSinceLastFpsUpdate = 0;
            this.frameSinceLastFpsUpdate = 0;
        }

    }

    private void waitOptimalTime() {
        try {
            final long timePassed = System.currentTimeMillis() - this.lastTime;
            if (timePassed < OPTIMAL) {
                Thread.sleep((long) (OPTIMAL - timePassed));
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * @return true if the loop is paused
     */
    public boolean isPaused() {
        return this.paused;
    }

    /**
     * Pause the current gameloop.
     */
    public synchronized void pause() {
        this.paused = true;
    }

    /**
     * resume the current loop.
     */
    @Override
    public synchronized void unPause() {
        this.paused = false;
    }

    /**
     * 
     * @return true if the thread is running.
     */
    public synchronized boolean isRunning() {
        return this.running;
    }
}
