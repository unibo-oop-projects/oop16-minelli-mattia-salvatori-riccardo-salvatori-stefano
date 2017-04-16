package breakout.view;

import java.util.List;

import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

/**
 * This interface defines all the main methods that a game scene must implements
 */
public interface GameScene {
    
    /**
     * @return a List of input from the User
     */
    public List<KeyCode> getInputs();
    
    /**
     * @return the Canvas of the current game screen
     */
    public Canvas getCanvas();
      
    /**
     * Draw an image in a specific position
     * @param toRender List of sprites that need to be rendered
     */
    public void draw(final Image image , final Point2D position);
    
    /**
     * Update the value of the score
     * @param newScore The new score to display
     */
    public void updateScore(final int newScore);
    
    /**
     * Update the life count of the player
     * @param newLife Lifes remaining 
     */
    public void updateLife(final int newLife);
    
    /**
     * Update the Level name
     * @param newLevel The value of the new Level
     */
    public void updateLevel(final String newLevel);
    
    /**
     * Show a string in the center of the canvas for a certain amount of time(in millisecond)
     * @param text the text to show
     */
    public void showText(final String text, final long time);
    
    /**
     * This method determines what to do when the game is paused
     */
    public void pause();

    
}
