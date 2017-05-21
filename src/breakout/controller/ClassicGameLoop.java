package breakout.controller;

import java.util.HashMap;
import java.util.Map;
import breakout.model.ClassicMode;
import breakout.model.Model;
import breakout.model.entities.Brick;
import breakout.model.levels.DecoratedLevel;
import breakout.view.ClassicGameScene;
import breakout.view.graphics.Colors;
import breakout.view.graphics.Images;
import breakout.view.graphics.Images.ColoredEntities;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.image.Image;

/**
 * 
 *
 */
public class ClassicGameLoop extends AnimationTimer {

    private static ClassicGameLoop gameloop;
    private static final float TIME_STEP = 0.01667f;

    private final ClassicGameScene gameScene;
    private final ClassicMode model;
    private float lastTime;
    private float accumulatedTime;
    private boolean running = true;
    private final Map<Brick, Image> bricks = new HashMap<>();
    private final Image ball = Images.getImages().getColoredImage(ColoredEntities.BALLS, Colors.CLASSICRED);
    private final Image paddle = Images.getImages().getColoredImage(ColoredEntities.PADDLES, Colors.CLASSICRED);
    private final Image wall = Images.getImages().getColoredImage(ColoredEntities.SIMPLE_BRICKS, Colors.CLASSICGREY);

    /**
     * 
     * @param gameScene
     *            the scene where the loop has to run
     * @param level
     *            the level
     */
    public ClassicGameLoop(final ClassicGameScene gameScene, final DecoratedLevel level) {
        super();
        this.model = Model.createClassicGame(level);
        this.lastTime = 0;
        this.gameScene = gameScene;
        gameloop = this;
        level.getBricksWithColors().forEach(pair -> {
            final Brick brick = pair.getKey();
            final Colors color = pair.getValue();
            bricks.put(brick, Images.getImages().getColoredImage(ColoredEntities.SIMPLE_BRICKS, color));
        });
    }

    /**
     * @param now
     *            current time
     */
    public void handle(final long now) {
        if (!this.gameScene.getInputs().isEmpty()) {
            switch (this.gameScene.getInputs().get(0)) {
            case RIGHT:
                this.model.getPaddle().moveRight();
                this.model.start();
                break;
            case LEFT:
                this.model.getPaddle().moveLeft();
                this.model.start();
                break;
            case ESCAPE:
                if (this.running) {
                    this.gameScene.pause();
                    this.stop();
                } else {
                    this.start();
                }
                break;
            default:
                break;
            }
        }
        if (this.lastTime == 0) {
            this.lastTime = now;
            return;
        }

        final float elapsed = (now - this.lastTime) / 1e9f;
        final float secondsElapsedCapped = Math.min(elapsed, Float.MAX_VALUE);
        accumulatedTime += secondsElapsedCapped;
        this.lastTime = now;
        while (accumulatedTime >= TIME_STEP) {
            model.checkCollisions();
            model.updateAll(TIME_STEP);
            accumulatedTime -= TIME_STEP;
        }

        final Thread render = new Thread() {
            public void run() {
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
                gameScene.updateLevel("1");
            }
        };
        Platform.runLater(render);
    }

    /**
     * 
     * @return true if the loop is running
     */
    public boolean isRunning() {
        return this.running;
    }

    @Override
    public void stop() {
        this.running = false;
        this.lastTime = 0;
        this.accumulatedTime = 0;
        super.stop();
    }

    @Override
    public void start() {
        this.running = true;
        super.start();
    }

    /**
     * 
     * @return This gameloop
     */
    public static ClassicGameLoop getCurrentGameLoop() {
        return gameloop;
    }

}