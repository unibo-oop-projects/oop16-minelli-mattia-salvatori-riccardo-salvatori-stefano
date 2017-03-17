package breakout.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class AdvancedGameScreen extends Scene {
    
    private static final Font TEXT_FONT = Font.font("Verdana", 65);
    private static final Font BUTTON_FONT = Font.font("Verdana", 15);
    private static final double BUTTON_HEIGHT = 70;
    private static final double BUTTON_WIDTH = 70;
    
    private final Stage mainStage;
    private final BorderPane panel = new BorderPane();
    private final Text score = new Text("Score");
    private final Text life = new Text("Life");
    private final Text level = new Text("Level");
    private final Button pause = new Button("Pause");
    private final Button exit = new Button("Exit");
    private final HBox topRightBox = new HBox(pause, exit);
    private final HBox topBox = new HBox(life, score, level, topRightBox);

    public AdvancedGameScreen(final Stage mainStage) {
        super(new StackPane());

        this.mainStage = mainStage;
        
        this.score.setFont(TEXT_FONT);
        this.score.setId("advanced_text");
        this.score.setTextAlignment(TextAlignment.LEFT);
        
        this.life.setFont(TEXT_FONT);
        this.life.setId("advanced_text");
        
        this.level.setFont(TEXT_FONT);
        this.level.setId("advanced_text");
        
        this.pause.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.pause.setFont(BUTTON_FONT);
        this.pause.setAlignment(Pos.CENTER);
        this.pause.setId("advanced_button");
        
        this.exit.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);
        this.exit.setFont(BUTTON_FONT);
        this.exit.setAlignment(Pos.CENTER);
        this.exit.setId("advanced_button");
        this.exit.setOnMousePressed(e -> {
            this.mainStage.setScene(new MainMenu(this.mainStage));
            this.setStage();
        });
        
        this.topRightBox.setSpacing(10);
        
        this.topBox.setAlignment(Pos.CENTER);
        this.topBox.setSpacing(100);
        this.topBox.setPadding(new Insets(30));
        
        this.panel.setTop(topBox);
        this.panel.setId("advanced_screen");
        this.setRoot(panel);
        this.getStylesheets().add("stylesheet.css");
    }

    private void setStage() {
        mainStage.setFullScreen(true);
        mainStage.setResizable(false);
        mainStage.setTitle("BreakOut");
        mainStage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        mainStage.getIcons().add(new Image("Images/Icon.jpg"));

    }

}
