package breakout.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.StrokeType;
import javafx.scene.text.Font;
import javafx.scene.text.Text;


/**
 * 
 * The Main Menù of the game.
 */
public class MainMenu extends Scene {
    
    private static final double BUTTON_HEIGHT = 200;
    private static final double BUTTON_WIDTH = 600;
    private static final Font BUTTON_FONT = Font.loadFont("file:res/Fonts/PixelFont.ttf", 25);
    private static final Font LOGO_FONT = Font.loadFont("file:res/Fonts/PixelFont.ttf", 75);
    
    private final BorderPane panel = new BorderPane();
    private final Text breakout = new Text("\nBREAKOUT");
    private final Button classic = new Button("Classic Mode");
    private final Button advanced = new Button("Advanced Mode");
    private final Button levels = new Button("Levels");
    private final Button exit = new Button("Exit");
    

    public MainMenu() {
        super(new StackPane());
        this.panel.setId("classicimage");
        
        this.breakout.setFont(LOGO_FONT);
        this.breakout.setId("logo");
        
        this.classic.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.classic.setId("menubutton");
        this.classic.setFont(BUTTON_FONT);
        this.classic.setAlignment(Pos.CENTER_LEFT);
        
        this.advanced.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.advanced.setId("menubutton");
        this.advanced.setFont(BUTTON_FONT);
        this.advanced.setAlignment(Pos.CENTER_LEFT);
        
        this.levels.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.levels.setId("menubutton");
        this.levels.setFont(BUTTON_FONT);
        this.levels.setAlignment(Pos.CENTER_LEFT);
        
        this.exit.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.exit.setId("menubutton");
        this.exit.setFont(BUTTON_FONT);
        this.exit.setAlignment(Pos.CENTER_LEFT);
        
        final VBox vbox = new VBox(classic, advanced, levels, exit);
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(10);
        vbox.setPadding(new Insets(100));
        
        this.panel.setTop(breakout);
        this.panel.setCenter(vbox);
        this.setRoot(panel);
        BorderPane.setAlignment(this.breakout, Pos.TOP_CENTER);
        this.getStylesheets().add("stylesheet.css");
    }

}
