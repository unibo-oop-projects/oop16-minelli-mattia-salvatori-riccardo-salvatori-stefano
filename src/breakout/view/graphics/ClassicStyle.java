package breakout.view.graphics;

import javafx.scene.text.Font;

/**
 * Classic Style.
 */
public class ClassicStyle implements GraphicStyle {

    @Override
    public Font getFont(final double size) {
        return Fonts.CLASSIC_FONT.get(size);
    }

    @Override
    public String getTextStyle() {
        return "-fx-fill: grey";
    }

    @Override
    public String mainPaneStyle() {
        return "-fx-background-color: black";
    }

    @Override
    public String statsContainerStyle() {
        return "";
    }

}
