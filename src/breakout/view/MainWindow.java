package breakout.view;

import breakout.view.utils.ViewUtils;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * This class creates the Main window of the application. The Window is
 * fullscreen and is not resizable.
 */

public class MainWindow extends Application {
    /**
     * {@inheritDoc}
     */
    @Override
    public void start(final Stage primaryStage) {
        primaryStage.initStyle(StageStyle.UNDECORATED);
        primaryStage.setResizable(false);
        primaryStage.setTitle("BreakOut");
        primaryStage.getIcons().add(new Image(ViewUtils.getPath("Images/Icon.jpg")));
        ViewUtils.setStageFullScreen(primaryStage);
        primaryStage.setScene(new MainMenu(primaryStage));
        primaryStage.show();
    }
}
