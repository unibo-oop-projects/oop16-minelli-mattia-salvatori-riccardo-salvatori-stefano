package breakout.view;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

/**
 * This class creates the Main window of the application.
 * The Window is fullscreen and is not resizable
 */

public class MainWindow extends Application{
    
    private final Stage mainStage = new Stage();

    public MainWindow() {
    }

    @Override
    public void start(final Stage primaryStage) throws Exception {
        this.mainStage.setTitle("BreakOut");
        this.mainStage.setFullScreen(true);
        this.mainStage.setResizable(false);
        this.mainStage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        this.mainStage.getIcons().add(new Image("Images/Icon.jpg"));
        this.mainStage.setScene(new MainMenu(this.mainStage));
        this.mainStage.show();
    }
    

}
