package breakout.view;

import javafx.application.Application;
import javafx.stage.Stage;

/**
 * This is the class that creates the Main window of the application.
 */

public class MainWindow extends Application{
    
    private static final double WIDTH = 800;
    private static final double HEIGHT = 800;

    public MainWindow() {
        // TODO Auto-generated constructor stub
    }

    @Override
    public void start(final Stage primaryStage) throws Exception {
        primaryStage.setHeight(HEIGHT);
        primaryStage.setWidth(WIDTH);
        primaryStage.setTitle("BreakOut");
        primaryStage.centerOnScreen();
        primaryStage.setResizable(false);
        primaryStage.show();
    }

}
