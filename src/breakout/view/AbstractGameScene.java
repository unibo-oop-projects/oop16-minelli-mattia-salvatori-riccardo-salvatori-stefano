package breakout.view;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import breakout.controller.AdvancedGameLoop;
import breakout.controller.ClassicGameLoop;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * AbstractGameScene contains all the features that Classical and Advanced
 * scenes have in common.
 */
public abstract class AbstractGameScene extends Scene implements GameScene {

    private static final String CSS = "stylesheet.css";

    private final Stage mainStage;
    private final BorderPane mainPane = new BorderPane();
    private final Text centerText = new Text();
    private final GridPane statsContainer = new GridPane();
    private final Canvas canvas = new Canvas();
    private final AnchorPane centerPane = new AnchorPane(canvas, centerText);
    private final List<KeyCode> inputs = new ArrayList<>();

    /**
     * A constructor for a generic GameScene.
     * 
     * @param mainStage
     *            The stage form where the scene is called
     */
    protected AbstractGameScene(final Stage mainStage) {
        super(new StackPane(), mainStage.getWidth(), mainStage.getHeight());
        this.mainStage = mainStage;
        this.mainPane.setTop(statsContainer);
        this.mainPane.setPrefSize(this.mainStage.getWidth(), this.mainStage.getHeight());
        this.centerText.setFont(this.getFont());
        this.centerText.setId(this.getTextStyle());
        this.centerText.setVisible(false);
        this.canvas.setHeight(this.mainStage.getHeight() - this.statsContainer.getHeight());
        this.canvas.setWidth(this.mainStage.getWidth());
        this.mainPane.setCenter(this.centerPane);
        this.mainPane.setId(this.getSceneStyle());
        this.setRoot(mainPane);
        this.getStylesheets().add(CSS);

        // Inputs
        this.setOnKeyPressed(event -> {
            if (event.getCode().equals(KeyCode.ESCAPE) || event.getCode().equals(KeyCode.P)) {
                if (AdvancedGameLoop.getCurrentGameLoop().isRunning() || ClassicGameLoop.getCurrentGameLoop().isRunning()) {
                    this.pause();
                } else {
                    this.unPause();
                }

            } else if (!this.inputs.contains(event.getCode())) {
                this.inputs.add(event.getCode());
            }
        });
        this.setOnKeyReleased(event -> {
            this.inputs.remove(event.getCode());
        });
    }

    /**
     * {@inheritDoc}
     */
    public List<KeyCode> getInputs() {
        return Collections.unmodifiableList(this.inputs);
    }

    /**
     * {@inheritDoc}
     */
    public Canvas getCanvas() {
        return this.canvas;
    }

    /**
     * {@inheritDoc}
     */
    public void draw(final Image image, final double positionX, final double positionY, final double width,
            final double height) {
        this.getCanvas().getGraphicsContext2D().drawImage(image, positionX, positionY, width, height);
    }

    /**
     * {@inheritDoc}
     */
    public void showText(final String text, final long time) {
        final Timer timer = new Timer();
        this.centerText.setText(text);
        this.centerText.relocate(this.mainStage.getWidth() / 2 - this.centerText.getLayoutBounds().getWidth() / 2,
                this.mainStage.getHeight() / 2 - this.centerText.getLayoutBounds().getHeight());
        this.centerText.setVisible(true);
        timer.schedule(new TimerTask() {
            /**
             * {@inheritDoc}
             */
            public void run() {
                Platform.runLater(() -> {
                    timer.cancel();
                    centerText.setVisible(false);
                });
            }
        }, time, 1);
    }

    /**
     * {@inheritDoc}
     */
    public void setController() {
        // TODO Implementare quando ci sarà il controller
    }

    /**
     * {@inheritDoc}
     */
    public abstract void pause();

    /**
     * @return The top box that contains score,life and level values
     */
    protected GridPane getStatsContainer() {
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
