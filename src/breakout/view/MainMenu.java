package breakout.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Screen;


/**
 * 
 * The Main Menù of the game.
 */
public class MainMenu extends Scene {
    
    private static final double BUTTON_HEIGHT = Screen.getPrimary().getBounds().getHeight();
    private static final double BUTTON_WIDTH = Screen.getPrimary().getBounds().getWidth();
    private static final Font MENU_FONT = new Font("Verdana", 65);
    
    private final BorderPane panel = new BorderPane();
    private final Text breakout = new Text("BreakOut");
    private final Button classic = new Button("Modalità Classica");
    private final Button advanced = new Button("Modalità Avanzata");
    private final Button levels = new Button("Levels");
    private final Button exit = new Button("Esci");
    

    public MainMenu() {
        super(new StackPane());
        
        this.breakout.setFont(MENU_FONT);
        this.breakout.setLineSpacing(10);
        
        this.classic.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.classic.setId("classicmode");
        this.classic.setFont(MENU_FONT);
        this.classic.setAlignment(Pos.CENTER_LEFT);
        
        this.advanced.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.advanced.setId("advancedmode");
        this.advanced.setFont(MENU_FONT);
        this.advanced.setAlignment(Pos.CENTER_LEFT);
        
        this.levels.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.levels.setId("levels");
        this.levels.setFont(MENU_FONT);
        this.levels.setAlignment(Pos.CENTER_LEFT);
        
        this.exit.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.exit.setId("exit");
        this.exit.setFont(MENU_FONT);
        this.exit.setAlignment(Pos.CENTER_LEFT);
        
        final VBox vbox = new VBox(classic, advanced, levels, exit);
        vbox.setAlignment(Pos.TOP_LEFT);
        
        this.panel.setTop(breakout);
        this.panel.setCenter(vbox);
        this.panel.setId("mainPane");
        this.setRoot(panel);
        BorderPane.setAlignment(this.breakout, Pos.TOP_CENTER);
        this.getStylesheets().add("stylesheet.css");
    }

}
