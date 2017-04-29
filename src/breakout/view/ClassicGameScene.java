package breakout.view;

import javafx.scene.image.Image;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * A class for the classic mode
 */
public class ClassicGameScene extends AbstractGameScene {

    private static final Font TEXT_FONT = Font.loadFont("file:res/Fonts/BasicGameFont.ttf", 110);
    private static final double RESUME_POSITION_X = (225 * SCREEN_WIDTH) / 1440;
    private static final double RESUME_POSITION_Y = (400 * SCREEN_HEIGHT) / 900;
    private static final double EXIT_POSITION_X = (875 * SCREEN_WIDTH) / 1440;
    private static final double EXIT_POSITION_Y = RESUME_POSITION_Y;
    
    private final double WALL_WIDTH = (70 * this.getWidth()) / 1440;
    private final double WALL_HEIGHT = (720 * this.getHeight()) / 900; 
    

   
    private final Text score = new Text();
    private final Text life = new Text();
    private final Text level = new Text();
    
    private final Text resume = new Text("RESUME");
    private final Text exit = new Text("EXIT");

    
    public ClassicGameScene(final Stage mainStage) {
        super(mainStage);
        
        this.getStatsContainer().getChildren().addAll(this.score, this.life,this.level);
        this.score.setFont(this.getFont());
        this.score.setId(this.getTextStyle());
        this.score.setLayoutX((400 * SCREEN_WIDTH) / 1440);
        this.score.setLayoutY(85);
        
        this.level.setFont(this.getFont());
        this.level.setId(this.getTextStyle());
        this.level.setLayoutX((1000 * SCREEN_WIDTH) / 1440);
        this.level.setLayoutY(85);
        
        
        this.life.setFont(this.getFont());
        this.life.setId(this.getTextStyle());
        this.life.setLayoutX((800 * SCREEN_WIDTH) / 1440);
        this.life.setLayoutY(85);
        
        //TODO andrà fatto nel gameloop
        this.updateLevel("1");
        this.updateLife(4);
        this.updateScore(1);
        
        //TODO Disegna i muri, anche questo andrà fatto nel loop
        this.getCanvas().getGraphicsContext2D().drawImage(new Image("file:res/Images/Bricks/Brick_CLASSICGREY.png"),
                0, 0, WALL_WIDTH, WALL_HEIGHT);
        this.getCanvas().getGraphicsContext2D().drawImage(new Image("file:res/Images/Bricks/Brick_CLASSICGREY.png"),
                this.getWidth() - WALL_WIDTH, 0, WALL_WIDTH, WALL_HEIGHT);
        this.getCanvas().getGraphicsContext2D().drawImage(new Image("file:res/Images/Bricks/Brick_CLASSICGREY.png"),
                0, 0, this.getWidth() - WALL_WIDTH, WALL_WIDTH);
        this.getCanvas().getGraphicsContext2D().setFill(Colors.CLASSICRED.get());
        this.getCanvas().getGraphicsContext2D().fillRect(1370, 720, 70, 30);
        this.getCanvas().getGraphicsContext2D().setFill(Colors.CLASSICLIGHTBLUE.get());
        this.getCanvas().getGraphicsContext2D().fillRect(0, 720, 70, 30);
        
        this.getCenterPane().getChildren().add(resume);
        this.getCenterPane().getChildren().add(exit);
        this.resume.setVisible(false);
        this.resume.setId(this.getTextStyle());
        this.resume.setFont(this.getFont());
        this.resume.relocate(RESUME_POSITION_X, RESUME_POSITION_Y);
        this.exit.setVisible(false);
        this.exit.setId(this.getTextStyle());
        this.exit.setFont(this.getFont());
        this.exit.relocate(EXIT_POSITION_X,EXIT_POSITION_Y);

  
    }
    


    public void updateLife(final int newLife) {
        this.life.setText("" + newLife);
    }

    public void updateLevel(final String newLevel) {
        this.level.setText(newLevel);
    }

    public void updateScore(final int newScore) {
        final Text score = (Text) getStatsContainer().getChildren().get(0);
        final String zeros = newScore >= 100 ? "" : (newScore >= 10 ? "0" : "00");
        score.setText(zeros + newScore);
    }

    /**
     * {@inheritDoc}
     */
    public Font getFont() {
        return TEXT_FONT;
    }

    /**
     * {@inheritDoc}
     */
    public String getTextStyle() {
        return "classic_text";
    }

    /**
     * {@inheritDoc}
     */
    public String getSceneStyle() {
        return "classic_screen";
    }

    public void pause() {
        super.pause();
        this.resume.setVisible(!this.resume.isVisible());
        this.exit.setVisible(!this.exit.isVisible());
    }

}
