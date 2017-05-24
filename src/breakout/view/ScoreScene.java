package breakout.view;

import java.util.Arrays;
import java.util.List;

import breakout.view.graphics.GraphicStyle;
import breakout.view.utils.CustomButton;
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
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Shape;
import javafx.scene.shape.StrokeType;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Pair;

/**
 * A scene for user's score.
 *
 */
public class ScoreScene extends Scene {
    private static final double EXIT_BUTTON_WIDTH = 200;
    private static final double EXIT_BUTTON_HEIGHT = 85;
    private static final Shape BUTTON_SHAPE = new Polygon(35, 0.0, EXIT_BUTTON_WIDTH + 35, 0.0, EXIT_BUTTON_WIDTH,
            EXIT_BUTTON_HEIGHT, 0.0, EXIT_BUTTON_HEIGHT);
    private static final double EXIT_BUTTON_X = 1000;
    private static final double EXIT_BUTTON_Y = 640;
    private static final double BUTTON_FONT_SIZE = 60;
    private static final Image LEFT_ARROW = new Image(ViewUtils.getPath("/Images/Green_Arrow_LEFT.png"));
    private static final Image RIGHT_ARROW = new Image(ViewUtils.getPath("/Images/Green_Arrow_RIGHT.png"));
    private static final double ARROW_TOP_MARGIN = 25;
    private static final double ARROW_LEFT_MARGIN = 35;
    private static final double SCORE_POSITION_X = 100;
    private static final double FONT_SIZE = 90;

    private final List<Text> mode = Arrays.asList(new Text("Advanced"), new Text("Classic"));
    private final SwitchBox<Text> modeChooser = new SwitchBox<>(LEFT_ARROW, mode, RIGHT_ARROW);
    private final GridPane scores = new GridPane();
    private final List<Pair<Text, Text>> advancedScore = Arrays.asList(new Pair<>(new Text("1Ciao"), new Text("150")),
            new Pair<>(new Text("2Ciao"), new Text("250")), new Pair<>(new Text("3Ciao"), new Text("350")));
    private final List<Pair<Text, Text>> classicScore = Arrays.asList(
            new Pair<>(new Text("Classic1Ciao"), new Text("214")),
            new Pair<>(new Text("Classic2Ciao"), new Text("102")),
            new Pair<>(new Text("Classic3Ciao"), new Text("8521")));
    private final CustomButton exit = new CustomButton(BUTTON_SHAPE, "Back");
    private final AnchorPane mainPane = new AnchorPane(modeChooser, exit);
    private final GraphicStyle style;

    /**
     * Constructor for the scene.
     * 
     * @param mainStage
     *            The Stage where the scene is called
     * @param style
     *            The style of the scene
     */
    public ScoreScene(final Stage mainStage, final GraphicStyle style) {
        super(new StackPane(), mainStage.getWidth(), mainStage.getHeight());
        this.style = style;
        this.changeScoreGrid(advancedScore);
        this.modeChooser.getLeftArrow().setId("arrow");
        this.modeChooser.getLeftArrow().setOnMousePressed(e -> {
            this.modeChooser.showPreviousItem();
            if (this.modeChooser.getCurrent().equals(this.mode.get(0))) {
                this.changeScoreGrid(this.advancedScore);
            } else {
                this.changeScoreGrid(this.classicScore);
            }

        });
        this.modeChooser.getRightArrow().setId("arrow");
        this.modeChooser.getRightArrow().setOnMousePressed(e -> {
            this.modeChooser.showNextItem();
            if (this.modeChooser.getCurrent().equals(this.mode.get(0))) {
                this.changeScoreGrid(this.advancedScore);
            } else {
                this.changeScoreGrid(this.classicScore);
            }
        });

        this.modeChooser.getToSwitch().stream().forEach(n -> {
            n.setFont(style.getFont(FONT_SIZE));
            n.setStyle(style.getTextStyle());
        });
        HBox.setMargin(this.modeChooser.getLeftArrow(), new Insets(ARROW_TOP_MARGIN, 0, 0, ARROW_LEFT_MARGIN));
        HBox.setMargin(this.modeChooser.getRightArrow(), new Insets(ARROW_TOP_MARGIN, 0, 0, ARROW_LEFT_MARGIN));

        this.exit.setTextFont(style.getFont(BUTTON_FONT_SIZE));
        this.exit.setTextColor(Color.WHITE);
        this.exit.setShapeStroke(StrokeType.CENTERED, 4, Color.WHITE);
        this.exit.relocate(EXIT_BUTTON_X, EXIT_BUTTON_Y);
        this.exit.setStyleOnMousePressed("-fx-effect:innershadow( gaussian  , white , 25 , 0.1 , 0 , 0 );");
        this.exit.setOnMouseClicked(event -> {
            mainStage.setScene(new MainMenu(mainStage));
        });
        this.scores.getColumnConstraints().addAll(new ColumnConstraints(mainStage.getWidth() * 2 / 3),
                new ColumnConstraints(mainStage.getWidth() / 3));
        this.scores.relocate(SCORE_POSITION_X, this.modeChooser.getBoundsInLocal().getHeight());
        this.mainPane.getChildren().add(scores);
        this.mainPane.setStyle(style.mainPaneStyle());
        this.setRoot(mainPane);
        this.getStylesheets().add("stylesheet.css");
    }

    private void changeScoreGrid(final List<Pair<Text, Text>> toShow) {
        this.scores.getChildren().clear();
        toShow.stream().forEach(p -> {
            p.getKey().setFont(style.getFont(FONT_SIZE));
            p.getValue().setFont(style.getFont(FONT_SIZE));
            p.getKey().setStyle(style.getTextStyle());
            p.getValue().setStyle(style.getTextStyle());
            this.scores.add(p.getKey(), 0, toShow.indexOf(p));
            this.scores.add(p.getValue(), 1, toShow.indexOf(p));
        });
    }
}
