package breakout.view;

import breakout.controller.ClassicGameLoop;
import breakout.model.ClassicMode;
import breakout.model.LevelImpl;
import breakout.model.entities.Brick;
import breakout.model.entities.BrickImpl;
import breakout.model.entities.BrickType;
import breakout.model.entities.Wall;
import javafx.geometry.Point2D;
import breakout.view.graphics.Colors;
import javafx.geometry.HPos;
import javafx.geometry.Rectangle2D;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import breakout.view.graphics.GraphicStyle;

/**
 * A class for the classic mode scene.
 */
public final class ClassicGameScene extends AbstractGameScene {

    private static final double TEXT_SIZE = 97;
    private static final double SCORE_COLUMN_WIDTH = 41.7;
    private static final double LIFE_COLUMN_WIDTH = 16.6;
    private static final double LEVEL_COLUMN_WIDTH = 41.7;
    private static final double RESUME_POSITION_X = 200;
    private static final double RESUME_POSITION_Y = 341;
    private static final double EXIT_POSITION_X = 771;
    private static final double EXIT_POSITION_Y = RESUME_POSITION_Y;

    // TODO non dovrebbero essere qui. sono solo per test
    private static final double WALL_WIDTH = 61;
    private static final double WALL_HEIGHT = 641;
    private static final double BRICK_WIDTH = 60;
    private static final double BRICK_HEIGHT = 25.5;

    // TODO ELIMINARE
    private static final int BRICK_PER_ROW = 20;
    private static final int ROWS = 6;
    private static final int BRICK_WALL_OFFSET = 128;

    private final Text score = new Text();
    private final Text life = new Text();
    private final Text level = new Text();
    private final Text resume = new Text("RESUME");
    private final Text exit = new Text("EXIT");

    /**
     * @param style
     *            the style of the scene
     * @param mainStage
     *            The stage form where the scene is called
     */
    public ClassicGameScene(final Stage mainStage, final GraphicStyle style) {
        super(mainStage, style);
        this.getStatsContainer().setId(style.statsContainerStyle());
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
        this.score.setFont(style.getFont(TEXT_SIZE));
        this.score.setStyle(style.getTextStyle());

        this.level.setFont(style.getFont(TEXT_SIZE));
        this.level.setStyle(style.getTextStyle());

        this.life.setFont(style.getFont(TEXT_SIZE));
        this.life.setStyle(style.getTextStyle());

        // TODO non devono essere qui. servono per test.
        final LevelImpl classicLevel = new LevelImpl(new Rectangle2D(0, 0, this.getWidth(), this.getHeight()));
        for (int i = 0; i < ROWS; i++) {
            Colors color = null;
            BrickType type = null;
            Brick brick = null;
            for (int j = 0; j < BRICK_PER_ROW; j++) {
                switch (i) {
                case 0:
                    color = Colors.CLASSICRED;
                    type = BrickType.SEVEN_CLASSIC;
                    break;
                case 1:
                    color = Colors.CLASSICORANGE;
                    type = BrickType.FIVE_CLASSIC;
                    break;
                case 2:
                    color = Colors.CLASSICBROWN;
                    type = BrickType.THREE_CLASSIC;
                    break;
                case 3:
                    color = Colors.CLASSICYELLOW;
                    type = BrickType.THREE_CLASSIC;
                    break;
                case 4:
                    color = Colors.CLASSICGREEN;
                    type = BrickType.ONE_CLASSIC;
                    break;
                case 5:
                    color = Colors.CLASSICBLUE;
                    type = BrickType.ONE_CLASSIC;
                    break;
                default:
                    color = Colors.CLASSICBLUE;
                    type = BrickType.ONE_CLASSIC;
                }
                brick = new BrickImpl(
                        type,
                        new Point2D(j * BRICK_WIDTH + WALL_WIDTH, i * BRICK_HEIGHT + BRICK_WALL_OFFSET),
                        BRICK_WIDTH,
                        BRICK_HEIGHT);
                classicLevel.addBrick(brick, color);
            }
        }
        classicLevel.addWall(new Wall(0, 0, WALL_WIDTH, WALL_HEIGHT), Colors.CLASSICGREY);
        classicLevel.addWall(new Wall(this.getWidth() - WALL_WIDTH, 0, WALL_WIDTH, WALL_HEIGHT), Colors.CLASSICGREY);
        classicLevel.addWall(new Wall(0, 0, this.getWidth() - WALL_WIDTH, WALL_WIDTH), Colors.CLASSICGREY);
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
        this.resume.setStyle(style.getTextStyle());
        this.resume.setFont(style.getFont(TEXT_SIZE));
        this.resume.relocate(RESUME_POSITION_X, RESUME_POSITION_Y);
        this.exit.setVisible(false);
        this.exit.setStyle(style.getTextStyle());
        this.exit.setFont(style.getFont(TEXT_SIZE));
        this.exit.relocate(EXIT_POSITION_X, EXIT_POSITION_Y);
        final ClassicGameLoop gameloop = new ClassicGameLoop(model, this, classicLevel);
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

    @Override
    protected double centerTextSize() {
        return TEXT_SIZE;
    }
}
