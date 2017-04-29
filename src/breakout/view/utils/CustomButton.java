package breakout.view.utils;

import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Shape;
import javafx.scene.shape.StrokeType;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

/**
 * A button with a given shape.
 */
public class CustomButton extends Pane {

    private final Shape shape;
    private final Text text;

    /**
     * Creates a button with a desired shape and text.
     * @param shape The shape of the button
     * @param text the text inside
     */
    public CustomButton(final Shape shape, final String text) {
        super();
        this.shape = shape;
        this.text = new Text(text);
        this.setMaxSize(this.shape.getLayoutBounds().getWidth(), this.shape.getLayoutBounds().getHeight());
        this.setWidth(this.getMaxWidth());
        this.setHeight(this.getMaxHeight());
        this.getChildren().addAll(this.shape, this.text);
        this.shape.relocate(0, 0);
        this.text.relocate(this.getMaxWidth() / 2 - this.text.getBoundsInLocal().getWidth() / 2,
                this.getMaxHeight() / 2);
    }

    /**
     * Set the color of the shape.
     * @param color the color
     */
    public void setShapeColor(final Color color) {
        this.shape.setFill(color);
    }

    /**
     * Set the stroke of the shape.
     * @param strokeType the StrokeType
     * @param width the width of the stroke
     * @param color the color
     */
    public void setShapeStroke(final StrokeType strokeType, final double width, final Color color) {
        this.shape.setStroke(color);
        this.shape.setStrokeType(strokeType);
        this.shape.setStrokeWidth(width);
    }

    /**
     * Set an image as a background of the shape.
     * @param image the image
     */
    public void setImage(final Image image) {
        this.shape.setFill(new ImagePattern(image));
    }

    /**
     * Set the color of the text.
     * @param color the color
     */
    public void setTextColor(final Color color) {
        this.text.setFill(color);
    }

    /**
     * Set the font of the text.
     * @param font the font
     */
    public void setTextFont(final Font font) {
        this.text.setFont(font);
        this.text.relocate(this.getWidth() / 2 - this.text.getBoundsInLocal().getWidth() / 2,
                this.getHeight() / 2 - this.text.getBoundsInLocal().getHeight() / 2);
    }

    /**
     * Set the style of the button when the mouse is pressed.
     * @param style
     *          The style
     */
    public void setStyleOnMousePressed(final String style) {
        this.setOnMousePressed(event -> {
            this.shape.setStyle(style);
        });
        this.setOnMouseReleased(e -> {
            this.shape.setStyle("");
        });
    }
}
