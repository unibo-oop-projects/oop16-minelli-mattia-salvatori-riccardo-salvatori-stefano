package breakout.view;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import breakout.controller.AdvancedGameLoop;
import breakout.controller.ClassicGameLoop;
import javafx.application.Platform;
import javafx.geometry.Point2D;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;

/**
 * This is an implementation of an abstract GameScene. Contains all the features
 * that Classical and Advanced scenes have in common
 */
public abstract class AbstractGameScene extends Scene implements GameScene {
    protected static final double SCREEN_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
    protected static final double SCREEN_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
    private static final String CSS = "stylesheet.css";
    
    
    private final Stage mainStage;
    private final BorderPane mainPane = new BorderPane();
    private final Text centerText = new Text();
    private final AnchorPane statsContainer = new AnchorPane();
    private final Canvas canvas = new Canvas();
    private final AnchorPane centerPane = new AnchorPane(canvas,centerText);
    private final List<KeyCode> inputs = new ArrayList<>();

    /**
     * A constructor for a generic GameScene
     * 
     * @param width
     *            Width of the Scene
     * @param height
     *            Height of the Scene
     */
    public AbstractGameScene(final Stage mainStage) {
        super(new StackPane(), mainStage.getWidth(), mainStage.getHeight());
        this.mainStage = mainStage;
        this.mainPane.setTop(statsContainer);
        this.centerText.setFont(this.getFont());
        this.centerText.setId(this.getTextStyle());
        this.centerText.setVisible(false);
        this.centerText.relocate(this.getWidth() / 2 - this.centerText.getLayoutBounds().getWidth() / 2,
                this.getHeight() / 2 - this.centerText.getLayoutBounds().getHeight());
        this.canvas.setHeight(this.getHeight() - this.statsContainer.getHeight());
        this.canvas.setWidth(this.getWidth());
        this.mainPane.setCenter(this.centerPane);
        this.mainPane.setId("classic_screen");
        this.setRoot(mainPane);
        this.getStylesheets().add(CSS);

        // Inputs
        this.setOnKeyPressed(e -> {
            if (e.getCode().equals(KeyCode.ESCAPE)) {
                this.pause();
            } else if (!this.inputs.contains(e.getCode())) {
                this.inputs.add(e.getCode());
            }
        });
        this.setOnKeyReleased(e -> {
            this.inputs.remove(e.getCode());
        });
    }

    public List<KeyCode> getInputs() {
        return Collections.unmodifiableList(this.inputs);
    }

    public Canvas getCanvas() {
        return this.canvas;
    }    

    public void draw(final Image image, final Point2D position) {
        getCanvas().getGraphicsContext2D().drawImage(image, position.getX(), position.getY(), 65, 30);
    }

    public void showText(final String text, final long time) {
        final Timer timer = new Timer();
        this.centerText.setText(text);
        this.centerText.setVisible(true);
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                Platform.runLater(() -> {
                    timer.cancel();
                    centerText.setVisible(false);
                });
            }
        }, time, 1);
    }

    public Stage getStage() {
        return this.mainStage;
    }

    public void pause() {
        if (AdvancedGameLoop.getCurrentGameLoop() != null && AdvancedGameLoop.getCurrentGameLoop().isRunning()) {
            AdvancedGameLoop.getCurrentGameLoop().stop();
        } else {
            if (AdvancedGameLoop.getCurrentGameLoop() != null) {
                AdvancedGameLoop.getCurrentGameLoop().start();
            }
        }
        if (ClassicGameLoop.getCurrentGameLoop() != null && ClassicGameLoop.getCurrentGameLoop().isRunning()) {
            ClassicGameLoop.getCurrentGameLoop().stop();
        } else {
            if (ClassicGameLoop.getCurrentGameLoop() != null) {
                ClassicGameLoop.getCurrentGameLoop().start();
            }
        }
    }

    protected void setStage() {
        this.mainStage.setWidth(Screen.getPrimary().getBounds().getWidth());
        this.mainStage.setHeight(Screen.getPrimary().getBounds().getHeight());
        this.mainStage.setMaximized(true);
    }

    /**
     * @return The top box that contains score,life and level values
     */
    protected AnchorPane getStatsContainer() {
        return this.statsContainer;
    }

    /**
     * @return The center pane of the scene
     */
    protected AnchorPane getCenterPane() {
        return this.centerPane;
    }
    /**
     * @return the font to be used for texts
     */
    protected abstract Font getFont();

    /**
     * @return the style of texts as a string representing a css-id
     */
    protected abstract String getTextStyle();

    /**
     * @return the style of the panel as a string representing a css-id
     */
    protected abstract String getSceneStyle();
    
    

}
