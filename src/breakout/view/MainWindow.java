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
    
    //private static final double WIDTH = 800;
    //private static final double HEIGHT = 800;
    private final Stage mainWindow = new Stage();

    public MainWindow() {
        // TODO Auto-generated constructor stub
    }

    @Override
    public void start(final Stage primaryStage) throws Exception {
        this.mainWindow.setTitle("BreakOut");
        this.mainWindow.setScene(new MainMenu());
        this.mainWindow.setFullScreen(true);
        this.mainWindow.setResizable(false);
        this.mainWindow.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        this.mainWindow.getIcons().add(new Image("Images/Icon.jpg"));
        this.mainWindow.show();
    }

}
