package breakout.view;

import java.util.Arrays;
import java.util.List;

import breakout.view.utils.SwitchBox;
import breakout.view.utils.ViewUtils;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Pair;

/**
 * A scene for user's score.
 *
 */
public class ScoreScene extends Scene {
    private static final String ARROW_STYLE = "arrow";
    private static final Image LEFT_ARROW = new Image(ViewUtils.getPath("Images/Green_Arrow_LEFT.png"));
    private static final Image RIGHT_ARROW = new Image(ViewUtils.getPath("Images/Green_Arrow_RIGHT.png"));
    private static final Font TEXT_FONT = Font.loadFont(ViewUtils.getPath("Fonts/airstrikeacad.ttf"),
            ViewUtils.widthScaledToScreen(0.0719));

    private final List<Text> mode = Arrays.asList(new Text("Advanced"), new Text("Classic"));
    private final SwitchBox<Text> modeChooser = new SwitchBox<>(LEFT_ARROW, mode, RIGHT_ARROW);
    private GridPane scores = new GridPane();
    private final List<Pair<Text, Text>> advancedScore = Arrays.asList(new Pair<>(new Text("1Ciao"), new Text("150")),
            new Pair<>(new Text("2Ciao"), new Text("250")), new Pair<>(new Text("3Ciao"), new Text("350")));
    private final List<Pair<Text, Text>> classicScore = Arrays.asList(
            new Pair<>(new Text("Classic1Ciao"), new Text("214")),
            new Pair<>(new Text("Classic2Ciao"), new Text("102")),
            new Pair<>(new Text("Classic3Ciao"), new Text("8521")));
    private final AnchorPane mainPane = new AnchorPane(modeChooser);

    /**
     * Constructor for the scene.
     * 
     * @param mainStage
     *            The Stage where the scene is called
     */
    public ScoreScene(final Stage mainStage) {
        super(new StackPane(), mainStage.getWidth(), mainStage.getHeight());
        this.modeChooser.getLeftArrow().setId(ARROW_STYLE);
        this.modeChooser.getLeftArrow().setOnMousePressed(e -> {
            if (this.modeChooser.showPreviousItem()) {
                this.mainPane.getChildren().remove(scores);
                scores = new GridPane();
                this.advancedScore.stream().forEach(p -> {
                    p.getKey().setFont(TEXT_FONT);
                    p.getValue().setFont(TEXT_FONT);
                    p.getKey().setId("advanced_text");
                    p.getValue().setId("advanced_text");
                    this.scores.add(p.getKey(), 0, advancedScore.indexOf(p));
                    this.scores.add(p.getValue(), 1, advancedScore.indexOf(p));
                });
                this.scores.getColumnConstraints().addAll(new ColumnConstraints(mainStage.getWidth() / 2),
                        new ColumnConstraints(mainStage.getWidth() / 2));
                this.scores.setGridLinesVisible(true);
                this.scores.relocate(100, this.modeChooser.getBoundsInLocal().getHeight() + 100);
                this.mainPane.getChildren().add(scores);
            }
        });
        this.modeChooser.getRightArrow().setId(ARROW_STYLE);
        this.modeChooser.getRightArrow().setOnMousePressed(e -> {
            if (this.modeChooser.showNextItem()) {
                this.mainPane.getChildren().remove(scores);
                scores = new GridPane();
                this.classicScore.stream().forEach(p -> {
                    p.getKey().setFont(TEXT_FONT);
                    p.getValue().setFont(TEXT_FONT);
                    p.getKey().setId("advanced_text");
                    p.getValue().setId("advanced_text");
                    this.scores.add(p.getKey(), 0, classicScore.indexOf(p));
                    this.scores.add(p.getValue(), 1, classicScore.indexOf(p));
                });
                this.scores.getColumnConstraints().addAll(new ColumnConstraints(mainStage.getWidth() / 2),
                        new ColumnConstraints(mainStage.getWidth() / 2));
                this.scores.setGridLinesVisible(true);
                this.scores.relocate(100, this.modeChooser.getBoundsInLocal().getHeight() + 100);
                this.mainPane.getChildren().add(scores);
            }
        });

        this.modeChooser.getToSwitch().stream().forEach(n -> {
            n.setFont(TEXT_FONT);
            n.setId("advanced_text");
        });
        this.modeChooser.getBox().setSpacing(10);
        HBox.setMargin(this.modeChooser.getLeftArrow(), new Insets(25, 0, 0, 35));
        HBox.setMargin(this.modeChooser.getRightArrow(), new Insets(25, 0, 0, 35));

        this.mainPane.setId("choose_scene");
        this.setRoot(mainPane);
        this.getStylesheets().add("stylesheet.css");
    }

}
