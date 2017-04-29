package breakout.view;

import java.util.List;
import java.util.stream.Collectors;

import breakout.view.graphics.Colors;
import breakout.view.graphics.Images;
import breakout.view.utils.CustomButton;
import breakout.view.utils.ViewUtils;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Shape;
import javafx.scene.shape.StrokeType;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * This scene is shown to the user right before the game starts.<br/>
 * It has two main panel:<br/>
 * <li/>The first one is for changing colors of the ball and the paddle<br/>
 * <li/>The second one is for choosing levels
 */
public final class ChooseScene extends Scene {

    private static final double PLAY_BUTTON_WIDTH = ViewUtils.widthScaledToScreen(0.1736);

    private static final double PLAY_BUTTON_HEIGHT = ViewUtils.heightScaledToScreen(0.1111);

    private static final Shape PLAY_BUTTON_SHAPE = new Polygon(ViewUtils.widthScaledToScreen(0.0347), 0.0,
            PLAY_BUTTON_WIDTH + ViewUtils.widthScaledToScreen(0.0347), 0.0, PLAY_BUTTON_WIDTH, PLAY_BUTTON_HEIGHT, 0.0,
            PLAY_BUTTON_HEIGHT);

    private static final double LINE_SCREEN_OFFSET = ViewUtils.widthScaledToScreen(0.0208);

    private static final double LINE_TEXT_OFFSET = ViewUtils.widthScaledToScreen(0.0069);

    private static final double PLAYER_X = ViewUtils.widthScaledToScreen(0.2083);

    private static final double PLAYER_Y = ViewUtils.heightScaledToScreen(0.0555);

    private static final double LEVEL_X = ViewUtils.widthScaledToScreen(0.2083);

    private static final double LEVEL_Y = ViewUtils.heightScaledToScreen(0.3333);

    private static final double PLAY_BUTTON_Y = ViewUtils.heightScaledToScreen(0.8889);

    private static final double PLAY_BUTTON_X = ViewUtils.widthScaledToScreen(0.5412);

    private static final Font TEXT_FONT = Font.loadFont(ViewUtils.getPath("Fonts/airstrikeacad.ttf"),
            ViewUtils.widthScaledToScreen(0.0611));

    private final Text playerLabel = new Text("Player");
    private final Text levelLabel = new Text("Levels");
    private final Line playerLineLeft = new Line();
    private final Line playerLineRight = new Line();
    private final Line levelLineLeft = new Line();
    private final Line levelLineRight = new Line();
    private final PlayerPane editPlayer = new PlayerPane(0, 0);
    private final LevelsPane editLevel = new LevelsPane(0, LEVEL_Y);
    private final CustomButton play = new CustomButton(PLAY_BUTTON_SHAPE, "Play");
    private final AnchorPane mainPane = new AnchorPane(playerLineLeft, playerLabel, playerLineRight, levelLineLeft,
            levelLabel, levelLineRight, editPlayer, editLevel, play);

    /**
     * Constructor for this scene.
     * 
     * @param mainStage
     *            The Stage where the scene is called
     */
    public ChooseScene(final Stage mainStage) {
        super(new StackPane(), mainStage.getWidth(), mainStage.getHeight());

        this.mainPane.setStyle("-fx-background-color: #060606");
        this.playerLabel.relocate(PLAYER_X, PLAYER_Y);
        this.playerLabel.setId("advanced_text");
        this.playerLabel.setFont(TEXT_FONT);
        this.levelLabel.relocate(LEVEL_X, LEVEL_Y);
        this.levelLabel.setId("advanced_text");
        this.levelLabel.setFont(TEXT_FONT);
        this.play.setTextFont(TEXT_FONT);
        this.play.setTextColor(Color.WHITE);
        this.play.setShapeStroke(StrokeType.CENTERED, 4, Color.WHITE);
        this.play.relocate(PLAY_BUTTON_X, PLAY_BUTTON_Y);
        this.play.setStyleOnMousePressed("-fx-effect:innershadow( gaussian  , white , 25 , 0.1 , 0 , 0 );");
        this.play.setOnMouseClicked(event -> {
            mainStage.setScene(new AdvancedGameScene(mainStage));
        });
        this.playerLineLeft.setId("advanced_left_line");
        this.playerLineLeft.relocate(LINE_SCREEN_OFFSET,
                this.playerLabel.getBoundsInParent().getMinY() + this.playerLabel.getLayoutBounds().getHeight() / 2);
        this.playerLineLeft.setEndX(this.playerLabel.getBoundsInParent().getMinX() - LINE_SCREEN_OFFSET);
        this.playerLineRight.setId("advanced_right_line");
        this.playerLineRight.relocate(this.playerLabel.getBoundsInParent().getMaxX() + LINE_TEXT_OFFSET,
                this.playerLabel.getBoundsInParent().getMinY() + this.playerLabel.getLayoutBounds().getHeight() / 2);
        this.playerLineRight
                .setEndX(ViewUtils.SCREEN_WIDTH - this.playerLabel.getBoundsInParent().getMaxX() - LINE_TEXT_OFFSET);
        this.levelLineLeft.setId("advanced_left_line");
        this.levelLineLeft.relocate(LINE_SCREEN_OFFSET,
                this.levelLabel.getBoundsInParent().getMinY() + this.levelLabel.getLayoutBounds().getHeight() / 2);
        this.levelLineLeft.setEndX(this.levelLabel.getBoundsInParent().getMinX() - LINE_SCREEN_OFFSET);
        this.levelLineRight.setId("advanced_right_line");
        this.levelLineRight.relocate(this.levelLabel.getBoundsInParent().getMaxX() + LINE_TEXT_OFFSET,
                this.levelLabel.getBoundsInParent().getMinY() + this.levelLabel.getLayoutBounds().getHeight() / 2);
        this.levelLineRight
                .setEndX(ViewUtils.SCREEN_WIDTH - this.levelLabel.getBoundsInParent().getMaxX() - LINE_TEXT_OFFSET);

        this.setRoot(this.mainPane);
        this.getStylesheets().add("stylesheet.css");
    }

    /**
     * {@inheritDoc}
     */
    public void setController() {
    }

    /**
     * {@inheritDoc}
     */
    public List<KeyCode> getInputs() {
        return null;
    }


    /**
     * A custom pane that allow the user to change colors of his ball and paddle.
     */
    private static class PlayerPane extends Pane {

        private static final String ARROW_STYLE = "arrow_choose";
        private static final Image LEFT_ARROW = new Image(ViewUtils.getPath("Images/Green_Arrow_LEFT.png"));
        private static final Image RIGHT_ARROW = new Image(ViewUtils.getPath("Images/Green_Arrow_RIGHT.png"));
        private static final double BOX_INSETS = ViewUtils.widthScaledToScreen(0.0208);
        private static final double BALL_CHOOSER_X = ViewUtils.widthScaledToScreen(0.2);
        private static final double BALL_CHOOSER_Y = ViewUtils.heightScaledToScreen(0.16);
        private static final double BALL_PREVIEW_SIZE = ViewUtils.widthScaledToScreen(0.0278);
        private static final double PADDLE_CHOOSER_X =  ViewUtils.widthScaledToScreen(0.5);
        private static final double PADDLE_CHOOSER_Y = ViewUtils.heightScaledToScreen(0.16);
        private static final double PADDLE_PREVIEW_SIZE = ViewUtils.widthScaledToScreen(0.1736);


        private final ImageView ballLeftArrow = new ImageView(LEFT_ARROW);
        private final ImageView ballChooser = new ImageView();
        private final ImageView ballRightArrow = new ImageView(RIGHT_ARROW);
        private final HBox ballsBox = new HBox(ballLeftArrow, ballChooser, ballRightArrow);
        private final List<Image> balls = Colors.ADVANCED_SIMPLE.stream()
                                                                .map(c -> Images.BALL.getImage(c))
                                                                .collect(Collectors.toList());

        private final ImageView paddleLeftArrow = new ImageView(LEFT_ARROW);
        private final ImageView paddleChooser = new ImageView();
        private final ImageView paddleRightArrow = new ImageView(RIGHT_ARROW);
        private final HBox paddlesBox = new HBox(paddleLeftArrow, paddleChooser, paddleRightArrow);
        private final List<Image> paddles = Colors.ADVANCED_SIMPLE.stream()
                                                                  .map(c -> Images.PADDLE.getImage(c))
                                                                  .collect(Collectors.toList());

        /**
         * Constructor for this pane.
         */
        PlayerPane(final double posX, final double posY) {
            super();
            this.setPrefSize(ViewUtils.SCREEN_WIDTH, LEVEL_Y);
            this.relocate(posX, posY);
            this.getChildren().addAll(ballsBox, paddlesBox);
            this.ballsBox.relocate(BALL_CHOOSER_X, BALL_CHOOSER_Y);
            this.paddlesBox.relocate(PADDLE_CHOOSER_X, PADDLE_CHOOSER_Y);
            this.ballsBox.setSpacing(BOX_INSETS);
            this.paddlesBox.setSpacing(BOX_INSETS);

            this.ballChooser.setFitHeight(BALL_PREVIEW_SIZE);
            this.ballChooser.setFitWidth(BALL_PREVIEW_SIZE);
            this.ballChooser.setImage(balls.get(0));
            this.paddleChooser.setFitHeight(BALL_PREVIEW_SIZE);
            this.paddleChooser.setFitWidth(PADDLE_PREVIEW_SIZE);
            this.paddleChooser.setImage(paddles.get(0));
            this.ballLeftArrow.setId(ARROW_STYLE);
            this.ballRightArrow.setId(ARROW_STYLE);
            this.paddleLeftArrow.setId(ARROW_STYLE);
            this.paddleRightArrow.setId(ARROW_STYLE);
            this.ballLeftArrow.setOnMousePressed(event -> {
                final int nextIndex = balls.indexOf(this.ballChooser.getImage()) - 1;
                if (nextIndex >= 0) {
                    this.ballChooser.setImage(balls.get(nextIndex));
                }
            });
            this.ballRightArrow.setOnMousePressed(event -> {
                final int nextIndex = balls.indexOf(this.ballChooser.getImage()) + 1;
                if (nextIndex < this.balls.size()) {
                    this.ballChooser.setImage(balls.get(nextIndex));
                }
            });
            this.paddleLeftArrow.setOnMouseClicked(event -> {
                final int nextIndex = paddles.indexOf(this.paddleChooser.getImage()) - 1;
                if (nextIndex >= 0) {
                    this.paddleChooser.setImage(this.paddles.get(nextIndex));
                }
            });
            this.paddleRightArrow.setOnMouseClicked(event -> {
                final int nextIndex = paddles.indexOf(this.paddleChooser.getImage()) + 1;
                if (nextIndex < this.paddles.size()) {
                    this.paddleChooser.setImage(this.paddles.get(nextIndex));
                }
            });
        }
    }


    /**
     * A custom pane that allow the user to change the level list to play.
     */
    private static class LevelsPane extends Pane {

        private static final Font LIST_FONT = Font.loadFont(ViewUtils.getPath("Fonts/airstrikeacad.ttf"), ViewUtils.widthScaledToScreen(0.0278));
        private static final double LIST_HEIGHT = ViewUtils.heightScaledToScreen(0.4444);
        private static final double LIST_WIDTH = ViewUtils.widthScaledToScreen(0.2778);
        private static final double LEVEL_LIST_X = ViewUtils.widthScaledToScreen(0.1389);
        private static final double LEVEL_LIST_Y = ViewUtils.heightScaledToScreen(0.0778);
        private static final double CUSTOM_LIST_X = ViewUtils.widthScaledToScreen(0.52);
        private static final double LEVELS_PREVIEW_HEIGHT = ViewUtils.heightScaledToScreen(0.1111);
        private static final double LEVELS_PREVIEW_WIDTH = LIST_WIDTH / 2.5;
        //TODO eliminare
        private static final int IMAGE_NUMBER = 6;


        private final ListView<HBox> levelList = new ListView<>();
        private final ListView<HBox> customList = new ListView<>();

        LevelsPane(final double posX, final double posY) {
            this.setPrefSize(ViewUtils.SCREEN_WIDTH, ViewUtils.SCREEN_HEIGHT - LEVEL_Y);
            this.relocate(posX, posY);
            this.getChildren().addAll(levelList, customList);
            this.customList.relocate(CUSTOM_LIST_X, LEVEL_LIST_Y);
            this.customList.setPrefHeight(LIST_HEIGHT);
            this.customList.setPrefWidth(LIST_WIDTH);
            this.levelList.relocate(LEVEL_LIST_X, LEVEL_LIST_Y);
            this.levelList.setPrefWidth(LIST_WIDTH);
            this.levelList.setPrefHeight(LIST_HEIGHT + PLAY_BUTTON_HEIGHT);
            this.levelList.setFocusTraversable(false);
            this.customList.setFocusTraversable(false);

            // TODO La lista si prende dal controller
            for (int i = 0; i < IMAGE_NUMBER; i++) {
                final ImageView preview = new ImageView(new Image(ViewUtils.getPath("Images/Levels/Level_SPACE.png")));
                preview.setFitWidth(LEVELS_PREVIEW_WIDTH);
                preview.setFitHeight(LEVELS_PREVIEW_HEIGHT);
                final Text name = new Text("Name " + i);
                final HBox h = new HBox(preview, name);
                name.setFont(LIST_FONT);
                name.setFill(Color.WHITE);
                name.setManaged(false);
                name.setLayoutX(this.levelList.getPrefWidth() / 2);
                name.setLayoutY(h.getBoundsInParent().getHeight() / 2);
                h.setStyle("-fx-background-color: #060606");
                h.setOnMouseClicked(event -> {
                    if (this.levelList.getItems().contains(h)) {
                        this.customList.getItems().add(0, h);
                        this.levelList.getItems().remove(h);
                    } else {
                        this.customList.getItems().remove(h);
                        this.levelList.getItems().add(0, h);
                    }
                });
                this.levelList.getItems().add(h);
            }

        }
    }
}
