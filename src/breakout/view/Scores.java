package breakout.view;

import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * A scene for user's score.
 *
 */
public class Scores extends Scene {

    /**
     * Constructor for the scene.
     * 
     * @param mainStage
     *            The Stage where the scene is called
     */
    public Scores(final Stage mainStage) {
        super(new StackPane(), mainStage.getWidth(), mainStage.getHeight());
    }

}
