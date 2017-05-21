package breakout.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import breakout.model.AdvancedMode;
import breakout.model.entities.Brick;
import breakout.model.levels.DecoratedLevel;
import breakout.model.physics.GameObject;
import breakout.view.AdvancedGameScene;
import breakout.view.graphics.Colors;
import breakout.view.graphics.Images;
import breakout.view.graphics.Images.ColoredEntities;
import breakout.view.utils.ViewUtils;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.image.Image;
import breakout.model.Model;

/**
 */
public class AdvancedGameLoop extends AnimationTimer implements GameLoop {

    private static final float TIME_STEP = 0.008334f;

    private final AdvancedGameScene gameScene;
    private final AdvancedMode model;
    private float lastTime;
    private float accumulatedTime;
    private boolean running;
    //private boolean gameStarted;
    private final Map<Brick, List<Image>> bricks = new HashMap<>();
    private final Image ball;
    private final Image ballFire = Images.getImages().getColoredImage(ColoredEntities.BALLS, Colors.FIRE);
    private final Image paddle;
    private final Image projectile = new Image(ViewUtils.getPath("/Images/PowerUps/Projectile.png"));
    private final Iterator<DecoratedLevel> levels;
    private DecoratedLevel currentLevel;

    /**
     * 
     * @param gameScene
     *            the view where the loop has to run
     */
    public AdvancedGameLoop(final AdvancedGameScene gameScene) {
        super();
        this.model = Model.createAdvancedGame(new ArrayList<>(Controller.get().getLevelsToPlay()));
        this.lastTime = 0;
        this.gameScene = gameScene;
        this.levels = Controller.get().getLevelsToPlay().iterator();
        this.ball = Controller.get().getBallImage();
        this.paddle = Controller.get().getPaddleImage();
        this.currentLevel = this.levels.next();
        this.loadBrickImages();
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
                break;
            case LEFT:
                this.model.getPaddle().moveLeft();
                break;
            case D:
                this.model.getPaddle().moveRight();
                break;
            case A:
                this.model.getPaddle().moveLeft();
                break;
            case SPACE:
                this.model.start();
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
        final List<GameObject> collisions = new ArrayList<>();
        while (accumulatedTime >= TIME_STEP) {
            collisions.addAll(model.checkCollisions());
            model.updateAll(TIME_STEP);
            accumulatedTime -= TIME_STEP;
        }
        if (!this.model.getCurrentLevel().equals(this.currentLevel) && this.levels.hasNext()) {
            this.currentLevel = this.levels.next();
            this.loadBrickImages();
        }
        final Thread render = new Thread() {
            public void run() {

                // Clear the canvas and draw the background image of the level
                gameScene.clearCanvas(currentLevel.getBackgroundImage());

                collisions.clear();

                // Draw all bricks still present in the level
                model.getBricks().forEach(b -> {
                    if (bricks.containsKey(b)) {
                        final List<Image> toDraw = bricks.get(b);
                        gameScene.draw(toDraw.get(toDraw.size() - b.getRemainingLife()), b.getPosition().getX(),
                                b.getPosition().getY(), b.getBounds().getWidth(), b.getBounds().getHeight());
                    }
                });

                // Draw all the balls
                model.getBalls().forEach(b -> {
                    gameScene.draw(b.isOnFire() ? ballFire : ball, b.getPosition().getX(), b.getPosition().getY(),
                            b.getWidth(), b.getHeight());
                });

                // Draw the paddle
                gameScene.draw(paddle, model.getPaddle().getPosition().getX(), model.getPaddle().getPosition().getY(),
                        model.getPaddle().getWidth(), model.getPaddle().getHeight());

                // Draw the powerups
                model.getPowerUps().forEach(p -> {
                    final Image powerUpImage = Images.getImages().getPowerUpImage(p.getEffectType());
                    gameScene.draw(powerUpImage, p.getPosition().getX(), p.getPosition().getY(),
                            powerUpImage.getWidth(), powerUpImage.getHeight());
                });

                // Draw the buillets
                model.getBullets().forEach(p -> gameScene.draw(projectile, p.getPosition().getX(),
                        p.getPosition().getY(), projectile.getWidth(), projectile.getHeight()));

                // Update the active powerups list in the scene
                gameScene.updatePowerUp(
                        model.getActivePowerUps().stream().map(p -> Images.getImages().getPowerUpImage(p))
                             .collect(Collectors.toList()));

                gameScene.updateScore(model.getScore());
                gameScene.updateLife(model.getLife());
                gameScene.updateLevel(currentLevel.getName());
                /*if (!gameStarted) {
                    gameScene.showText("Press Space to Start", 2000);
                    gameStarted = true;

                }*/
            }
        };
        Platform.runLater(render);
    }

    /**
     * @return true if the gameloop is running
     */
    public boolean isRunning() {
        return this.running;
    }

    @Override
    public synchronized void stop() {
        if (this.running) {
            this.model.pause();
            this.running = false;
            this.lastTime = 0;
            this.accumulatedTime = 0;
            super.stop();
        }
    }

    @Override
    public void start() {
        this.model.start();
        this.running = true;
        super.start();
    }

    /*
     * Load the brick images according to the level that has to be played
     */
    private void loadBrickImages() {
        this.bricks.clear();
        this.currentLevel.getBricksWithColors().stream().forEach(p -> {
            final Brick brick = p.getKey();
            final Colors color = p.getValue();
            final List<Image> images = new ArrayList<>();
            switch (brick.getType()) {
            case UNBREAKABLE_ADVANCED:
                images.addAll(
                        Arrays.asList(Images.getImages().getColoredImage(ColoredEntities.UNBREAKABLE_BRICKS, color)));
                break;
            case HARD_ADVANCED:
                images.addAll(Arrays.asList(
                        Images.getImages().getColoredImageWithDamage(ColoredEntities.HARD_BRICKS, color, 0),
                        Images.getImages().getColoredImageWithDamage(ColoredEntities.HARD_BRICKS, color, 1),
                        Images.getImages().getColoredImageWithDamage(ColoredEntities.HARD_BRICKS, color, 2)));
                break;
            case SIMPLE_ADVANCED:
                images.addAll(Arrays.asList(Images.getImages().getColoredImage(ColoredEntities.SIMPLE_BRICKS, color)));
                break;
            case ONE_CLASSIC:
                images.addAll(
                        Arrays.asList(Images.getImages().getColoredImage(ColoredEntities.UNBREAKABLE_BRICKS, color)));
                break;
            default:
                break;
            }
            this.bricks.put(brick, images);
        });
    }

}