package breakout.controller;

import java.util.List;
import java.util.stream.Collectors;

import breakout.model.ClassicMode;
import breakout.model.GameStatus;
import breakout.model.entities.Brick;
import breakout.view.GameScene;
import breakout.view.graphics.Colors;
import breakout.view.graphics.Images;
import breakout.view.utils.ViewUtils;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.util.Pair;

/**
 * 
 *
 */
public class ClassicGameLoop extends AnimationTimer {

    private static ClassicGameLoop gameloop;
    private static final float TIME_STEP = 0.01667f;

    private final GameScene gameScene;
    private final ClassicMode model;
    private float lastTime;
    private float accumulatedTime;
    private boolean running = true;
    private final List<Pair<Brick, Image>> bricks;
    private final Image ball = Images.BALL.getImage(Colors.CLASSICRED);
    private final Image paddle = Images.PADDLE.getImage(Colors.CLASSICRED);
    private final Image wall = Images.SIMPLE_BRICK.getImage(Colors.CLASSICGREY);

    /**
     * Classic Game Loop.
     * @param model
     *          the model of the game
     * @param gameScene
     *          scene of the view
     */
    public ClassicGameLoop(final ClassicMode model, final GameScene gameScene) {
        super();
        this.model = model;
        this.lastTime = 0;
        this.gameScene = gameScene;
        gameloop = this;
        this.bricks = model.getCurrentLevel().getBricksWithColors()
                                             .stream()
                                             .map(p -> new Pair<>(p.getKey(), Images.SIMPLE_BRICK.getImage(p.getValue())))
                                             .collect(Collectors.toList());
    }

    /**
     * @param now
     *          current time
     */
    public void handle(final long now) {
        if (!this.gameScene.getInputs().isEmpty()) {
            switch (this.gameScene.getInputs().get(0)) {
            case RIGHT:
                this.model.getPaddle().moveRight();
                this.model.setGameStatus(GameStatus.Running);
                break;
            case LEFT:
                this.model.getPaddle().moveLeft();
                this.model.setGameStatus(GameStatus.Running);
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
                gameScene.getCanvas().getGraphicsContext2D().clearRect(0, 0,
                        gameScene.getCanvas().getScene().getWidth(), gameScene.getCanvas().getScene().getHeight());

                gameScene.getCanvas().getGraphicsContext2D().setFill(Colors.CLASSICRED.get());
                gameScene.getCanvas().getGraphicsContext2D().fillRect(ViewUtils.widthScaledToScreen(0.9514),
                        ViewUtils.heightScaledToScreen(0.835), ViewUtils.widthScaledToScreen(0.0486),
                        ViewUtils.heightScaledToScreen(0.0333));
                gameScene.getCanvas().getGraphicsContext2D().setFill(Colors.CLASSICLIGHTBLUE.get());
                gameScene.getCanvas().getGraphicsContext2D().fillRect(0, ViewUtils.heightScaledToScreen(0.835),
                        ViewUtils.widthScaledToScreen(0.0486), ViewUtils.heightScaledToScreen(0.0333));
                model.getBricks()
                        .forEach(b -> gameScene.getCanvas().getGraphicsContext2D().drawImage(
                                bricks.stream().filter(p -> p.getKey().equals(b)).map(p -> p.getValue()).findAny()
                                        .get(),
                                b.getPosition().getX(), b.getPosition().getY(), b.getBounds().getWidth(),
                                b.getBounds().getHeight()));
                model.getBalls()
                        .forEach(b -> gameScene.getCanvas().getGraphicsContext2D().drawImage(ball,
                                b.getPosition().getX(), b.getPosition().getY(), b.getBounds().getWidth(),
                                b.getBounds().getHeight()));
                gameScene.getCanvas().getGraphicsContext2D().drawImage(paddle, model.getPaddle().getPosition().getX(),
                        model.getPaddle().getPosition().getY(), model.getPaddle().getBounds().getWidth(),
                        model.getPaddle().getBounds().getHeight());
                model.getWalls()
                        .forEach(w -> gameScene.getCanvas().getGraphicsContext2D().drawImage(wall,
                                w.getPosition().getX(), w.getPosition().getY(), w.getBounds().getWidth(),
                                w.getBounds().getHeight()));

                // gameScene.draw(model.getBalls());

                // gameScene.draw(model.getBricks());
                /*
                 * gameScene.draw(model.getWalls());
                 * 
                 * gameScene.draw(Arrays.asList(model.getBar()));
                 */
                gameScene.updateScore(model.getScore());
                gameScene.updateLife(model.getLife());
                gameScene.updateLevel("1");
            }
        };
        Platform.runLater(render);
    }

    /**
     * 
     * @return
     *          true if the loop is running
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
     * @return
     *          This gameloop
     */
    public static ClassicGameLoop getCurrentGameLoop(){
        return gameloop;
    }

}