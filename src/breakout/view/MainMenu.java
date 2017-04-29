package breakout.view;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;

/**
 * The Main Menù of the game.
 */
public class MainMenu extends Scene {

    private static final double BUTTON_HEIGHT = 200;
    private static final double BUTTON_WIDTH = 600;
    private static final Font BUTTON_FONT = Font.loadFont("file:res/Fonts/PixelFont.ttf", 25);
    private static final Font LOGO_FONT = Font.loadFont("file:res/Fonts/PixelFont.ttf", 80);

    private final Stage mainStage;
    private final BorderPane panel = new BorderPane();
    private final Text breakout = new Text("\nBREAKOUT");
    private final Button classic = new Button("Classic Mode");
    private final Button advanced = new Button("Advanced Mode");
    private final Button levels = new Button("Levels");
    private final Button score = new Button("Scores");
    private final Button exit = new Button("Exit");
    private final VBox vbox = new VBox(classic, advanced, levels, score, exit);

    public MainMenu(final Stage mainStage) {
        super(new StackPane(), mainStage.getWidth(), mainStage.getHeight());

        this.mainStage = mainStage;

        this.panel.setId("menu_image");

        this.breakout.setFont(LOGO_FONT);
        this.breakout.setId("logo");

        this.classic.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.classic.setId("menu_button");
        this.classic.setFont(BUTTON_FONT);
        this.classic.setAlignment(Pos.CENTER_LEFT);
        this.classic.setOnMousePressed(e -> {
            this.mainStage.setScene(new ClassicGameScene(this.mainStage));
            this.setStage();
        });
        this.classic.setOnMouseEntered(e -> {
            this.panel.setId("menu_image");
        });
        this.advanced.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.advanced.setId("menu_button");
        this.advanced.setFont(BUTTON_FONT);
        this.advanced.setAlignment(Pos.CENTER_LEFT);
        this.advanced.setOnMousePressed(e -> {
            this.mainStage.setScene(new AdvancedGameScene(this.mainStage));
            this.setStage();
        });
        this.advanced.setOnMouseEntered(e -> {
            this.panel.setId("menu_image_advanced");
        });

        this.levels.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.levels.setId("menu_button");
        this.levels.setFont(BUTTON_FONT);
        this.levels.setAlignment(Pos.CENTER_LEFT);
        this.levels.setOnMouseEntered(e -> {
            this.panel.setId("menu_image_level");
        });

        this.score.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.score.setId("menu_button");
        this.score.setFont(BUTTON_FONT);
        this.score.setAlignment(Pos.CENTER_LEFT);

        this.exit.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.exit.setId("menu_button");
        this.exit.setFont(BUTTON_FONT);
        this.exit.setAlignment(Pos.CENTER_LEFT);
        this.exit.setOnMousePressed(e -> {
            Platform.exit();
        });

        this.vbox.setAlignment(Pos.CENTER);
        this.vbox.setSpacing(10);
        this.vbox.setPadding(new Insets(40));

        this.panel.setTop(breakout);
        this.panel.setCenter(vbox);
        this.setRoot(panel);
        BorderPane.setAlignment(this.breakout, Pos.TOP_CENTER);
        this.getStylesheets().add("stylesheet.css");
    }

    /**
     * Sets the stage to the desired values
     */
    private void setStage() {
        this.mainStage.setWidth(Screen.getPrimary().getBounds().getWidth());
        this.mainStage.setHeight(Screen.getPrimary().getBounds().getHeight());
        this.mainStage.setMaximized(true);
    }

}

