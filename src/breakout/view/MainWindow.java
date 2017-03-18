package breakout.view;

import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * This class creates the Main window of the application.
 * The Window is fullscreen and is not resizable
 */

public class MainWindow extends Application{
    
    private Stage mainStage;

    public MainWindow() {
    }

    @Override
    public void start(final Stage primaryStage) throws Exception {
        this.mainStage = primaryStage;
        this.mainStage.initStyle(StageStyle.UNDECORATED);
        this.mainStage.setAlwaysOnTop(true);
        this.mainStage.setTitle("BreakOut");
        this.mainStage.getIcons().add(new Image("Images/Icon.jpg"));
        this.mainStage.setWidth(Screen.getPrimary().getBounds().getWidth());
        this.mainStage.setHeight(Screen.getPrimary().getBounds().getHeight()+20);
        this.mainStage.setScene(new MainMenu(this.mainStage));
        this.mainStage.show();
    }
    

}
