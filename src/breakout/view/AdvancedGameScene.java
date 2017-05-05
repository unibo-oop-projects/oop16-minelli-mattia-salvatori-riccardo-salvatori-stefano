package breakout.view;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import breakout.controller.AdvancedGameLoop;
import breakout.model.AdvancedMode;
import breakout.model.Level;
import breakout.model.LevelImpl;
import breakout.model.entities.Brick;
import breakout.model.entities.BrickImpl;
import breakout.model.entities.BrickType;
import breakout.model.entities.Wall;
import breakout.view.graphics.Colors;
import breakout.view.utils.CustomButton;
import breakout.view.utils.ViewUtils;
import javafx.geometry.HPos;
import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.StrokeType;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * The main Scene for the advance mode game.
 */
public final class AdvancedGameScene extends AbstractGameScene {

    private static final Font TEXT_FONT = Font.loadFont(ViewUtils.getPath("Fonts/airstrikeacad.ttf"),
            ViewUtils.widthScaledToScreen(0.0819));

    private static final double LIFE_SIZE = ViewUtils.widthScaledToScreen(0.0208);
    private static final Image LIFE = new Image(ViewUtils.getPath("Images/Balls/Ball_RED.png"), LIFE_SIZE, LIFE_SIZE,
            false, false);
    private static final double MENU_BUTTON_SIZE = ViewUtils.widthScaledToScreen(0.0451);
    private static final double SCORE_COLUMN_WIDTH = 30;
    private static final double LIFE_COLUMN_WIDTH = 15;
    private static final double LEVEL_COLUMN_WIDTH = 30;
    private static final double MENU_COLUMN_WIDTH = 25;
    private static final int PAUSE_TEXT_TIME = 1500;

    // TODO non devono essere qui
    private static final double BRICK_WIDTH = ViewUtils.widthScaledToScreen(0.0451);
    private static final double BRICK_HEIGHT = ViewUtils.heightScaledToScreen(0.0333);
    private static final double WALL_WIDTH = 1;
    private static final double WALL_HEIGHT = ViewUtils.heightScaledToScreen(0.9111);

    private static final int LIFE_PER_ROW = 8;

    private static final int MAX_LIFE_ROW = 2;

    private final Stage mainStage;
    private final Text score = new Text();
    private final List<ImageView> life = new ArrayList<>();
    private final List<ImageView> powerUps = new ArrayList<>();
    private final AnchorPane lifePane = new AnchorPane();
    private final Text levelName = new Text("SPACE");
    private final Rectangle c = new Rectangle(MENU_BUTTON_SIZE, MENU_BUTTON_SIZE);
    private final CustomButton backMenu = new CustomButton(c, "");
    // MEMO non vanno qui, sono solo per test
    private final Level classicLevel = new LevelImpl(new Rectangle2D(0, 0, this.getWidth(), this.getHeight()));
    private final Level classicLevel2 = new LevelImpl(new Rectangle2D(0, 0, this.getWidth(), this.getHeight()));

    /**
     * Constrtuctor of this scene.
     * 
     * @param mainStage
     *            The Stage where the scene is called
     */
    public AdvancedGameScene(final Stage mainStage) {
        super(mainStage);
        this.mainStage = mainStage;
        // Generate all the invisible lives
        for (int row = 0; row < MAX_LIFE_ROW; row++) {
            for (int column = 0; column < LIFE_PER_ROW; column++) {
                final ImageView img = new ImageView(LIFE);
                img.setVisible(false);
                this.lifePane.getChildren().add(img);
                img.relocate(column * LIFE_SIZE, (row + 0.5) * LIFE_SIZE);
                this.life.add(img);
            }
        }
        //Generate invisible list of powerups images
        for (int i = 0; i < LIFE_PER_ROW; i++) {
            final ImageView img = new ImageView();
            this.lifePane.getChildren().add(img);
            img.relocate(i * LIFE_SIZE, (MAX_LIFE_ROW + 0.5) * LIFE_SIZE);
            this.powerUps.add(img);
        }
        this.score.setFont(this.getFont());
        this.score.setId(this.getTextStyle());
        this.levelName.setFont(this.getFont());
        this.levelName.setId(this.getTextStyle());
        this.backMenu.setImage(
                new Image(ViewUtils.getPath("Images/Menu_Button.png"), c.getWidth(), c.getHeight(), true, true));
        this.backMenu.setShapeStroke(StrokeType.OUTSIDE, 2, Color.WHITE);
        this.backMenu.setOnMouseClicked(e -> {
            if (AdvancedGameLoop.getCurrentGameLoop().isRunning()) {
                this.pause();
            }
            final MenuDialog dialog = new MenuDialog(this.mainStage);
            if (dialog.showAndWait().get().getButtonData() == ButtonData.OK_DONE) {
                mainStage.setScene(new MainMenu(mainStage));
            } else {
                this.unPause();
            }
        });
        this.getStatsContainer().setPrefWidth(mainStage.getWidth());
        this.getStatsContainer().add(score, 0, 0);
        this.getStatsContainer().add(lifePane, 1, 0);
        this.getStatsContainer().add(levelName, 2, 0);
        this.getStatsContainer().add(backMenu, 3, 0);
        final ColumnConstraints scoreWidth = new ColumnConstraints();
        scoreWidth.setPercentWidth(SCORE_COLUMN_WIDTH);
        scoreWidth.setHalignment(HPos.CENTER);
        final ColumnConstraints lifeWidth = new ColumnConstraints();
        lifeWidth.setPercentWidth(LIFE_COLUMN_WIDTH);
        lifeWidth.setHalignment(HPos.CENTER);
        final ColumnConstraints levelWidth = new ColumnConstraints();
        levelWidth.setPercentWidth(LEVEL_COLUMN_WIDTH);
        levelWidth.setHalignment(HPos.LEFT);
        final ColumnConstraints backMenuWidth = new ColumnConstraints();
        backMenuWidth.setPercentWidth(MENU_COLUMN_WIDTH);
        backMenuWidth.setHalignment(HPos.CENTER);
        this.backMenu.setTranslateX(-(MENU_COLUMN_WIDTH / 100) * this.getStatsContainer().getPrefWidth() / 4);
        this.getStatsContainer().getColumnConstraints().addAll(scoreWidth, lifeWidth, levelWidth, backMenuWidth);
        this.getStatsContainer().setId("advanced_stats_container");
        this.createLevel1();
        this.createLevel2();
        final AdvancedMode model = new AdvancedMode(Arrays.asList(this.classicLevel)); // ,
                                                                                       // this.classicLevel2));
        final AdvancedGameLoop gameloop = new AdvancedGameLoop(model, this);
        gameloop.start();
    }

    /**
     * Shows the image in input in the list of active power ups.
     * 
     * @param image
     *            The image of the power up to show
     */
    public void updatePowerUp(final List<Image> image) {
        if (this.powerUps.stream()
                .filter(imageView -> (imageView.getImage() != null && imageView.getImage().equals(image)))
                .count() == 0) {
            /*
             * this.powerUps.stream().filter(i -> i.getImage() ==
             * null).findFirst().ifPresent(i -> i.setImage(image));
             */
        }
    }

    /**
     * {@inheritDoc}:<br/>
     * Shows player's life as a sequence of red balls(each ball is a life).<br/>
     * When {@link #LIFE_PER_ROW} count is reached additional balls are added in
     * a row below
     */
    public void updateLife(final int newLife) {
        this.life.stream().forEach(life -> life.setVisible(false));
        this.life.stream().limit(newLife).forEach(life -> life.setVisible(true));
    }

    /**
     * {@inheritDoc}
     */
    public void updateScore(final int newScore) {
        this.score.setText(String.valueOf(newScore));
    }

    /**
     * {@inheritDoc}
     */
    public void updateLevel(final String newLevel) {
        this.levelName.setText(newLevel);
    }

    /**
     * {@inheritDoc}
     */
    protected Font getFont() {
        return TEXT_FONT;
    }

    /**
     * {@inheritDoc}
     */
    protected String getTextStyle() {
        return "advanced_text";
    }

    /**
     * {@inheritDoc}
     */
    protected String getSceneStyle() {
        return "advanced_screen";
    }

    /**
     * {@inheritDoc}
     */
    public void pause() {
        if (AdvancedGameLoop.getCurrentGameLoop().isRunning()) {
            this.showText("PAUSE", PAUSE_TEXT_TIME);
            AdvancedGameLoop.getCurrentGameLoop().stop();
        } else {
            this.unPause();
        }
    }

    /**
     * {@inheritDoc}
     */
    public void unPause() {
        this.showText("RESUMED", PAUSE_TEXT_TIME / 2);
        AdvancedGameLoop.getCurrentGameLoop().start();
    }

    /**
     * Creates a new dialog box where the player can save his score.
     */
    public void gameFinished() {
        AdvancedGameLoop.getCurrentGameLoop().stop();
        final EndGameDialog endGame = new EndGameDialog(this.score.getText());
        endGame.showAndWait().ifPresent(name -> {
            if (!name.equals("")) {
                //TODO passare nome al controller
                System.out.println("Your name: " + name);
                this.mainStage.setScene(new MainMenu(this.mainStage));
            } else {
                endGame.close();
                this.gameFinished();
            }
        });
        this.mainStage.setScene(new MainMenu(this.mainStage));
    }

    // TODO eliminare quando sarà finito l'editor
    private void createLevel1() {
        // Crea un primo livello con colori random
        for (int i = 0; i < 1; i++) {
            Colors color = null;
            Brick brick = null;
            for (int j = 0; j < 1; j++) {
                color = (Colors) Colors.ADVANCED_HARD.toArray()[new Random().nextInt(Colors.ADVANCED_HARD.size())];
                final Integer random = new Random().nextInt(5);
                brick = new BrickImpl(((random != 1) ? BrickType.SIMPLE_ADVANCED : BrickType.HARD_ADVANCED),
                        new Point2D(j * BRICK_WIDTH + ViewUtils.widthScaledToScreen(0.0486),
                                i * BRICK_HEIGHT + ViewUtils.heightScaledToScreen(0.0555)),
                        BRICK_WIDTH, BRICK_HEIGHT);
                this.classicLevel.addBrick(brick, color);
            }
        }
        this.classicLevel.addWall(new Wall(-1, 0, WALL_WIDTH, WALL_HEIGHT), Colors.CLASSICGREY);
        this.classicLevel.addWall(new Wall(this.getWidth(), 0, WALL_WIDTH, WALL_HEIGHT), Colors.CLASSICGREY);
        this.classicLevel.addWall(new Wall(WALL_WIDTH, 0, this.getWidth() - WALL_WIDTH, 1), Colors.CLASSICGREY);
        this.classicLevel.setBackground(new Image(ViewUtils.getPath("Images/universe.jpg")));

    }

    // TODO eliminare quando sarà finito l'editor
    private void createLevel2() {
        // Crea un secondo livello con un colore per riga e qualche blocco
        // indistruttibile
        for (int i = 0; i < 6; i++) {
            Colors color = null;
            Brick brick = null;
            for (int j = 0; j < 20; j++) {
                switch (i) {
                case 0:
                    color = Colors.BLACK;
                    break;
                case 1:
                    color = Colors.BLUE;
                    break;
                case 2:
                    color = Colors.GREEN;
                    break;
                case 3:
                    color = Colors.OLIVEGREEN;
                    break;
                case 4:
                    color = Colors.LIGHTYELLOW;
                    break;
                case 5:
                    color = Colors.DARKBLUE;
                    break;
                default:
                    color = Colors.PINK;
                    break;
                }
                final Integer random = new Random().nextInt(5);
                brick = new BrickImpl(((random != 1) ? BrickType.SIMPLE_ADVANCED : BrickType.UNBREAKABLE_ADVANCED),
                        new Point2D(j * BRICK_WIDTH + ViewUtils.widthScaledToScreen(0.04861),
                                i * BRICK_HEIGHT + ViewUtils.heightScaledToScreen(0.0555)),
                        BRICK_WIDTH, BRICK_HEIGHT);
                this.classicLevel2.addBrick(brick, (random != 1) ? color : Colors.SILVER);
            }
        }

        this.classicLevel2.addWall(new Wall(-1, 0, WALL_WIDTH, WALL_HEIGHT), Colors.CLASSICGREY);
        this.classicLevel2.addWall(new Wall(this.getWidth(), 0, WALL_WIDTH, WALL_HEIGHT), Colors.CLASSICGREY);
        this.classicLevel2.addWall(new Wall(WALL_WIDTH, 0, this.getWidth() - WALL_WIDTH, 1), Colors.CLASSICGREY);
        this.classicLevel2.setBackground(new Image(ViewUtils.getPath("Images/universe4.jpg")));

    }
}