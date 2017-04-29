package breakout.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class ClassicGameScreen extends Scene {
    private static final Font TEXT_FONT = Font.loadFont("file:res/Fonts/BasicGameFont.ttf", 105);
    
    private final BorderPane panel = new BorderPane();
    private final Text score = new Text("2");
    private final Text life = new Text("006");
    private final Text level = new Text("1");
    private final HBox topBox = new HBox(life, score, level);

    public ClassicGameScreen(final Stage mainStage) {
        super(new StackPane());
        
        this.score.setFont(TEXT_FONT);
        this.score.setId("classic_text");
        this.score.setTextAlignment(TextAlignment.LEFT);
        
        this.life.setFont(TEXT_FONT);
        this.life.setId("classic_text");
        
        this.level.setFont(TEXT_FONT);
        this.level.setId("classic_text");
        
        
        this.topBox.setAlignment(Pos.CENTER);
        this.topBox.setSpacing(150);
        this.topBox.setPadding(new Insets(0));
        
        this.panel.setTop(topBox);
        this.panel.setId("advanced_screen");
        this.setRoot(panel);
        this.getStylesheets().add("stylesheet.css");
    }
}
