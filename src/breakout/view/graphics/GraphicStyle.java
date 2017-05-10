package breakout.view.graphics;

import javafx.scene.text.Font;

/**
 * 
 *
 */
public interface GraphicStyle {

    /**
     * @param size
     *            the size of the font
     * @return the font to use in the scene;
     */
    Font getFont(final double size);

    /**
     * 
     * @return the style of the text as a css style
     */
    String getTextStyle();

    /**
     *
     * @return the style of the main pane on the scene as a css style
     */
    String mainPaneStyle();

    /**
     * @return
     *          the style of the top pane that contains player information during the game
     */
    String statsContainerStyle();

}
