package breakout.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import breakout.model.AdvancedMode;
import breakout.model.GameStatus;
import breakout.model.Level;
import breakout.model.entities.Brick;
import breakout.model.entities.PowerUpType;
import breakout.view.GameScene;
import breakout.view.graphics.Colors;
import breakout.view.utils.ViewUtils;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.image.Image;
import breakout.view.graphics.Images;
import breakout.model.entities.BrickType;

/**
 */
public class AdvancedGameLoop extends AnimationTimer {

    private static AdvancedGameLoop gameLoop = null;
    private static final float TIME_STEP = 0.008334f;

    private final GameScene gameScene;
    private final AdvancedMode model;
    private float lastTime;
    private float accumulatedTime;
    private boolean running = true;
    private final List<Image> powerUpsImages = new ArrayList<>(Arrays.asList(
            new Image(ViewUtils.getPath("Images/PowerUps/FIREBALL.png")),
            new Image(ViewUtils.getPath("Images/PowerUps/LIFE_UP.png")),
            new Image(ViewUtils.getPath("Images/PowerUps/LONG_PADDLE.png")),
            new Image(ViewUtils.getPath("Images/PowerUps/SHORT_PADDLE.png")),
            new Image(ViewUtils.getPath("Images/PowerUps/THREE_BALL.png")),
            new Image(ViewUtils.getPath("Images/PowerUps/SPEED_DOWN.png")),
            new Image(ViewUtils.getPath("Images/PowerUps/SPEED_UP.png")),
            new Image(ViewUtils.getPath("Images/PowerUps/BULLETS.png"))));
    private final Map<Brick, List<Image>> bricks = new HashMap<>();
    private final Image ball = Images.BALL.getImage(Colors.DARKBLUE);
    private final Image ballFire = Images.BALL.getImage(Colors.FIRE);
    private final Image paddle = Images.PADDLE.getImage(Colors.GREEN);
    private final Image wall = Images.SIMPLE_BRICK.getImage(Colors.BLACK);
    private final Image projectile = new Image(ViewUtils.getPath("Images/PowerUps/Projectile.png"));
    private Level currentLevel;

    /**
     * 
     * @param model the model
     * @param gameScene the view
     */
    public AdvancedGameLoop(final AdvancedMode model, final GameScene gameScene) {
        super();
        this.model = model;
        this.lastTime = 0;
        this.gameScene = gameScene;
        gameLoop = this;
        this.currentLevel = model.getCurrentLevel();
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
                this.model.setGameStatus(GameStatus.Running);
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
        if (!this.currentLevel.equals(this.model.getCurrentLevel())) {
            this.currentLevel = this.model.getCurrentLevel();
            this.loadBrickImages();
        }
        final Thread render = new Thread() {
            public void run() {
                gameScene.getCanvas().getGraphicsContext2D().clearRect(0, 0,
                        gameScene.getCanvas().getScene().getWidth(), gameScene.getCanvas().getScene().getHeight());

                gameScene.draw(model.getCurrentLevel().getBackground(), 0, 0, gameScene.getCanvas().getWidth(),
                        gameScene.getCanvas().getHeight());

                model.getBricks().forEach(b -> gameScene.draw(
                        (Image) bricks.keySet().stream().filter(p -> p.equals(b))
                                .map(p -> bricks.get(p)
                                        .get(p.getType().equals(BrickType.HARD_ADVANCED)
                                                ? (bricks.get(p).size() - p.getRemainingLife()) : 0))
                                .findFirst().get(),
                        b.getPosition().getX(), b.getPosition().getY(), b.getBounds().getWidth(),
                        b.getBounds().getHeight()));

                model.getBalls().forEach(b -> gameScene.draw(b.isOnFire() ? ballFire : ball, b.getPosition().getX(),
                        b.getPosition().getY(), b.getWidth(), b.getHeight()));

                model.getWalls()
                        .forEach(w -> gameScene.draw(wall,
                                w.getPosition().getX(), w.getPosition().getY(), w.getWidth(),
                                w.getHeight()));

                gameScene.draw(paddle, model.getPaddle().getPosition().getX(),
                        model.getPaddle().getPosition().getY(), model.getPaddle().getWidth(),
                        model.getPaddle().getHeight());

                model.getPowerUps().forEach(p -> {
                    if (p.getType().equals(PowerUpType.FIREBALL)) {
                        gameScene.draw(powerUpsImages.get(0), p.getPosition().getX(), p.getPosition().getY(),
                                ViewUtils.widthScaledToScreen(powerUpsImages.get(0).getWidth()/1440),
                                ViewUtils.heightScaledToScreen(powerUpsImages.get(0).getHeight()/900));
                    } else if (p.getType().equals(PowerUpType.LIFE_UP)) {
                        gameScene.draw(powerUpsImages.get(1), p.getPosition().getX(), p.getPosition().getY(),
                                ViewUtils.widthScaledToScreen(powerUpsImages.get(1).getWidth()/1440),
                                ViewUtils.heightScaledToScreen(powerUpsImages.get(1).getHeight()/900));
                    } else if (p.getType().equals(PowerUpType.LONG_PADDLE)) {
                        gameScene.draw(powerUpsImages.get(2), p.getPosition().getX(), p.getPosition().getY(),
                                ViewUtils.widthScaledToScreen(powerUpsImages.get(2).getWidth()/1440),
                                ViewUtils.heightScaledToScreen(powerUpsImages.get(2).getHeight()/900));
                    } else if (p.getType().equals(PowerUpType.SHORT_PADDLE)) {
                        gameScene.draw(powerUpsImages.get(3), p.getPosition().getX(), p.getPosition().getY(),
                                ViewUtils.widthScaledToScreen(powerUpsImages.get(3).getWidth()/1440),
                                ViewUtils.heightScaledToScreen(powerUpsImages.get(3).getHeight()/900));
                    } else if (p.getType().equals(PowerUpType.THREE_BALL)) {
                        gameScene.draw(powerUpsImages.get(4), p.getPosition().getX(), p.getPosition().getY(),
                                ViewUtils.widthScaledToScreen(powerUpsImages.get(4).getWidth()/1440),
                                ViewUtils.heightScaledToScreen(powerUpsImages.get(4).getHeight()/900));
                    } else if (p.getType().equals(PowerUpType.SPEED_DOWN)) {
                        gameScene.draw(powerUpsImages.get(5), p.getPosition().getX(), p.getPosition().getY(),
                                ViewUtils.widthScaledToScreen(powerUpsImages.get(5).getWidth()/1440),
                                ViewUtils.heightScaledToScreen(powerUpsImages.get(5).getHeight()/900));
                    } else if (p.getType().equals(PowerUpType.SPEED_UP)) {
                        gameScene.draw(powerUpsImages.get(6), p.getPosition().getX(), p.getPosition().getY(),
                                ViewUtils.widthScaledToScreen(powerUpsImages.get(6).getWidth()/1440),
                                ViewUtils.heightScaledToScreen(powerUpsImages.get(6).getHeight()/900));
                    } else if (p.getType().equals(PowerUpType.BULLETS)) {
                        gameScene.draw(powerUpsImages.get(7), p.getPosition().getX(), p.getPosition().getY(),
                                ViewUtils.widthScaledToScreen(powerUpsImages.get(7).getWidth()/1440),
                                ViewUtils.heightScaledToScreen(powerUpsImages.get(7).getHeight()/900));
                    }
                });
                model.getBullets()
                        .forEach(p -> gameScene.draw(projectile, p.getPosition().getX(), p.getPosition().getY(),
                                ViewUtils.widthScaledToScreen(projectile.getWidth() / 1440),
                                ViewUtils.heightScaledToScreen(projectile.getHeight() / 900)));

                gameScene.updateScore(model.getScore());
                gameScene.updateLife(model.getLife());
                gameScene.updateLevel("Space");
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
        this.model.unPause();
        this.running = true;
        super.start();
    }

    /**
     * 
     * @return the current gameloop
     */
    public static AdvancedGameLoop getCurrentGameLoop() {
        return gameLoop;
    }

    private void loadBrickImages() {
        this.bricks.clear();
        model.getCurrentLevel().getBricksWithColors().stream().forEach(p -> {
            this.bricks.put(p.getKey(), p.getKey().getType().equals(BrickType.UNBREAKABLE_ADVANCED)
                    ? Arrays.asList(Images.UNBREAKABLE_BRICK.getImage(p.getValue()))
                    : (p.getKey().getType().equals(BrickType.HARD_ADVANCED)
                            ? Arrays.asList(Images.HARD_BRICK.getDamagedImage(p.getValue(), 0),
                                    Images.HARD_BRICK.getDamagedImage(p.getValue(), 1),
                                    Images.HARD_BRICK.getDamagedImage(p.getValue(), 2))
                            : Arrays.asList(Images.SIMPLE_BRICK.getImage(p.getValue()))));
        });
    }
}