package breakout.view.graphics;

import javafx.scene.text.Font;

/**
 * Advanced Style.
 */
public class AdvancedStyle implements GraphicStyle {

    @Override
    public Font getFont(final double size) {
        return Fonts.ADVANCED_FONT.get(size);
    }

    @Override
    public String getTextStyle() {
        return "-fx-fill: white;-fx-stroke: black;-fx-stroke-width: 1.0";
    }

    @Override
    public String mainPaneStyle() {
        return "-fx-background-color: #060606;";
    }

    @Override
    public String statsContainerStyle() {
        return "-fx-background-image: url(\"file:res/Images/statsBackground.png\")" + ";-fx-background-size:stretch"
                + ";-fx-border-color: black" + ";-fx-border-width:3.0;";
    }

}
