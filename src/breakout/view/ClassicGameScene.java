package breakout.view;

import breakout.controller.ClassicGameLoop;
import breakout.model.ClassicMode;
import breakout.model.Level;
import breakout.model.LevelImpl;
import breakout.model.entities.Brick;
import breakout.model.entities.BrickImpl;
import breakout.model.entities.BrickType;
import breakout.model.entities.Wall;
import breakout.view.graphics.Colors;
import breakout.view.utils.ViewUtils;
import javafx.geometry.HPos;
import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * A class for the classic mode scene.
 */
public final class ClassicGameScene extends AbstractGameScene {

    private static final Font TEXT_FONT = Font.loadFont(ViewUtils.getPath("Fonts/BasicGameFont.ttf"),
            ViewUtils.widthScaledToScreen(0.0764));
    private static final double SCORE_COLUMN_WIDTH = 41.7;
    private static final double LIFE_COLUMN_WIDTH = 16.6;
    private static final double LEVEL_COLUMN_WIDTH = 41.7;
    private static final double RESUME_POSITION_X = ViewUtils.widthScaledToScreen(0.1563);
    private static final double RESUME_POSITION_Y = ViewUtils.heightScaledToScreen(0.4444);
    private static final double EXIT_POSITION_X = ViewUtils.widthScaledToScreen(0.6076);
    private static final double EXIT_POSITION_Y = RESUME_POSITION_Y;

    // TODO ELIMINARE
    private static final int BRICK_PER_ROW = 2;
    private static final int ROWS = 1;
    private static final int BRICK_WALL_OFFSET = (int) ViewUtils.heightScaledToScreen(0.1667);

    // TODO non dovrebbero essere qui. sono solo per test
    private final double wallWidth = ViewUtils.widthScaledToScreen(0.0486);
    private final double wallHeight = ViewUtils.heightScaledToScreen(0.835);
    private final double brickWidth = ViewUtils.widthScaledToScreen(0.0451);
    private final double brickHeight = ViewUtils.heightScaledToScreen(0.0333);

    private final Text score = new Text();
    private final Text life = new Text();
    private final Text level = new Text();
    private final Text resume = new Text("RESUME");
    private final Text exit = new Text("EXIT");

    /**
     * Constrtuctor of this scene.
     * 
     * @param mainStage
     *            The Stage where the scene is called
     */
    public ClassicGameScene(final Stage mainStage) {
        super(mainStage);
        this.getStatsContainer().setId("classic_stats_container");
        this.getStatsContainer().setPrefWidth(mainStage.getWidth());
        this.getStatsContainer().add(score, 0, 0);
        this.getStatsContainer().add(life, 1, 0);
        this.getStatsContainer().add(level, 2, 0);
        final ColumnConstraints scoreWidth = new ColumnConstraints();
        scoreWidth.setPercentWidth(SCORE_COLUMN_WIDTH);
        scoreWidth.setHalignment(HPos.CENTER);
        final ColumnConstraints lifeWidth = new ColumnConstraints();
        lifeWidth.setPercentWidth(LIFE_COLUMN_WIDTH);
        lifeWidth.setHalignment(HPos.CENTER);
        final ColumnConstraints levelWidth = new ColumnConstraints();
        levelWidth.setPercentWidth(LEVEL_COLUMN_WIDTH);
        levelWidth.setHalignment(HPos.CENTER);
        this.getStatsContainer().getColumnConstraints().addAll(scoreWidth, lifeWidth, levelWidth);
        this.score.setFont(this.getFont());
        this.score.setId(this.getTextStyle());

        this.level.setFont(this.getFont());
        this.level.setId(this.getTextStyle());

        this.life.setFont(this.getFont());
        this.life.setId(this.getTextStyle());

        // TODO non devono essere qui. servono per test.
        final Level classicLevel = new LevelImpl(new Rectangle2D(0, 0, this.getWidth(), this.getHeight()));
        for (int i = 0; i < ROWS; i++) {
            Colors color = null;
            Brick brick = null;
            for (int j = 0; j < BRICK_PER_ROW; j++) {
                switch (i) {
                case 0:
                    color = Colors.CLASSICRED;
                    brick = new BrickImpl(BrickType.SEVEN_CLASSIC,
                            new Point2D(j * brickWidth + wallWidth, i * brickHeight + BRICK_WALL_OFFSET), brickWidth,
                            brickHeight);
                    break;
                case 1:
                    color = Colors.CLASSICORANGE;
                    brick = new BrickImpl(BrickType.FIVE_CLASSIC,
                            new Point2D(j * brickWidth + wallWidth, i * brickHeight + BRICK_WALL_OFFSET), brickWidth,
                            brickHeight);
                    break;
                case 2:
                    color = Colors.CLASSICBROWN;
                    brick = new BrickImpl(BrickType.THREE_CLASSIC,
                            new Point2D(j * brickWidth + wallWidth, i * brickHeight + BRICK_WALL_OFFSET), brickWidth,
                            brickHeight);
                    break;
                case 3:
                    color = Colors.CLASSICYELLOW;
                    brick = new BrickImpl(BrickType.THREE_CLASSIC,
                            new Point2D(j * brickWidth + wallWidth, i * brickHeight + BRICK_WALL_OFFSET), brickWidth,
                            brickHeight);
                    break;
                case 4:
                    color = Colors.CLASSICGREEN;
                    brick = new BrickImpl(BrickType.ONE_CLASSIC,
                            new Point2D(j * brickWidth + wallWidth, i * brickHeight + BRICK_WALL_OFFSET), brickWidth,
                            brickHeight);
                    break;
                case 5:
                    color = Colors.CLASSICBLUE;
                    brick = new BrickImpl(BrickType.ONE_CLASSIC,
                            new Point2D(j * brickWidth + wallWidth, i * brickHeight + BRICK_WALL_OFFSET), brickWidth,
                            brickHeight);
                    break;
                default:
                    color = Colors.CLASSICBLUE;

                }
                classicLevel.addBrick(brick, color);
            }
        }
        classicLevel.addWall(new Wall(0, 0, wallWidth, wallHeight), Colors.CLASSICGREY);
        classicLevel.addWall(new Wall(this.getWidth() - wallWidth, 0, wallWidth, wallHeight), Colors.CLASSICGREY);
        classicLevel.addWall(new Wall(0, 0, this.getWidth() - wallWidth, wallWidth), Colors.CLASSICGREY);
        // this.classicLevel.addWall(new Wall (0 ,720 ,1385 , 100 ));
        final ClassicMode model = new ClassicMode(classicLevel);

        this.exit.setOnMousePressed(event -> {
            ClassicGameLoop.getCurrentGameLoop().stop();
            mainStage.setScene(new MainMenu(mainStage));
        });
        this.resume.setOnMousePressed(event -> {
            this.pause();
        });

        this.getCenterPane().getChildren().add(resume);
        this.getCenterPane().getChildren().add(exit);
        this.resume.setVisible(false);
        this.resume.setId(this.getTextStyle());
        this.resume.setFont(this.getFont());
        this.resume.relocate(RESUME_POSITION_X, RESUME_POSITION_Y);
        this.exit.setVisible(false);
        this.exit.setId(this.getTextStyle());
        this.exit.setFont(this.getFont());
        this.exit.relocate(EXIT_POSITION_X, EXIT_POSITION_Y);
        final ClassicGameLoop gameloop = new ClassicGameLoop(model, this);
        gameloop.start();
    }

    /**
     * {@inheritDoc}
     */
    public void updateLife(final int newLife) {
        this.life.setText(String.valueOf(newLife));
    }

    /**
     * {@inheritDoc}
     */
    public void updateLevel(final String newLevel) {
        this.level.setText(newLevel);
    }

    /**
     * {@inheritDoc}<br/>
     * Shows the score always with 3 digits. <br/>
     * For example:<br/>
     * 1 is 001<br/>
     * 10 is 010
     */
    public void updateScore(final int newScore) {
        final String zeros = newScore >= 100 ? "" : newScore >= 10 ? "0" : "00";
        this.score.setText(zeros + newScore);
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
        return "classic_text";
    }

    /**
     * {@inheritDoc}
     */
    protected String getSceneStyle() {
        return "classic_scene";
    }

    /**
     * {@inheritDoc}
     */
    public void pause() {
        if (ClassicGameLoop.getCurrentGameLoop().isRunning()) {
            ClassicGameLoop.getCurrentGameLoop().stop();
            this.resume.setVisible(true);
            this.exit.setVisible(true);
        } else {
            this.unPause();
        }

    }

    /**
     * {@inheritDoc}
     */
    public void unPause() {
        ClassicGameLoop.getCurrentGameLoop().start();
        this.resume.setVisible(false);
        this.exit.setVisible(false);
    }
}
