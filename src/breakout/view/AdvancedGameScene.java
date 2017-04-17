package breakout.view;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import breakout.controller.AdvancedGameLoop;
import breakout.model.AdvancedMode;
import breakout.model.Brick;
import breakout.model.BrickImpl;
import breakout.model.BrickType;
import breakout.model.Level;
import breakout.model.LevelImpl;
import breakout.model.Wall;
import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * The main Scene for the advance mode game
 * 
 */
public class AdvancedGameScene extends AbstractGameScene {

    private static final Font TEXT_FONT = Font.loadFont("file:res/Fonts/airstrikeacad.ttf", 140);
    private static final double LIFE_SIZE = 30;
    private static final Image LIFE = new Image("file:res/Images/Balls/Ball_RED.png", LIFE_SIZE, LIFE_SIZE, false,
            false);
    private static final int LIFE_PER_ROW = 8;
    private static final double LIFE_POSITION_X = (500 * SCREEN_WIDTH) / 1440;
    private static final double LIFE_POSITION_Y = 25;
    private static final double SCORE_POSITION = (450 * SCREEN_WIDTH) / 1440;
    private static final double LEVEL_POSITION = LIFE_POSITION_X + LIFE_PER_ROW * LIFE_SIZE + 50;

    private List<ImageView> life = new ArrayList<>();
    private final Text score = new Text();
    private final Text level = new Text("SPACE");

  

    public AdvancedGameScene(final Stage mainStage) {
        super(mainStage);
        this.getStatsContainer().getChildren().addAll(this.score,this.level);
        
        this.score.setFont(this.getFont());
        this.score.setId(this.getTextStyle());
        this.score.relocate(SCORE_POSITION, 0);
        this.updateScore(1000);//TODO solo di prova: verà fatto nel loop
        
        this.level.setFont(this.getFont());
        this.level.setId(this.getTextStyle());
        this.level.relocate(LEVEL_POSITION, 0);
        
        this.updateLife(8);//TODO solo di prova: verà fatto nel loop
        
        this.getStatsContainer().setStyle(
                "-fx-background-image: url(\"file:res/Images/statsBackground.png\");-fx-background-size:stretch;-fx-border-color: black;-fx-border-width:5;");
        this.getCanvas().getGraphicsContext2D().drawImage(new Image("file:res/Images/universe.jpg"), 0, 0, this.getCanvas().getWidth(),
                this.getCanvas().getHeight());

    }

    public void updateLife(final int newLife) {
        if (this.life.size() > newLife) {
            for (int i = 0; i < this.life.size() - newLife; i++) {
                this.getStatsContainer().getChildren().remove(life.get(life.size() - 1));
            }
            this.life = this.life.stream().limit(newLife).collect(Collectors.toList());
        } else {
            while (this.life.size() < newLife) {
                final ImageView i = new ImageView(LIFE);
                this.life.add(i);
                this.getStatsContainer().getChildren().add(i);
                i.relocate(
                        LIFE_POSITION_X + (this.life.size() % LIFE_PER_ROW > 0
                                ? LIFE.getWidth() * (this.life.size() % LIFE_PER_ROW) : LIFE.getWidth() * LIFE_PER_ROW),
                        LIFE_POSITION_Y + (this.life.size() % LIFE_PER_ROW > 0
                                ? LIFE.getHeight() * (this.life.size() / LIFE_PER_ROW)
                                : LIFE.getHeight() * ((this.life.size() - 1) / LIFE_PER_ROW)));
            }
        }
    }

    public void updateScore(final int newScore) {
        this.score.setText("" + newScore);
        this.score.relocate(
                SCORE_POSITION - this.getStatsContainer().getChildren().get(0).getLayoutBounds().getWidth(), 0);
    }

    public void updateLevel(final String newLevel) {
        this.level.setText(newLevel);
    }

    @Override
    public Font getFont() {
        return TEXT_FONT;
    }

    @Override
    public String getTextStyle() {
        return "advanced_text";
    }

    @Override
    public String getSceneStyle() {
        return "advanced_screen";
    }

    @Override
    public void pause() {   
        
        super.pause();
    }
 
    



}
