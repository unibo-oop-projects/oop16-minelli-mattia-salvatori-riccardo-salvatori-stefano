package breakout.view.utils;

import javafx.scene.Group;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class TitledChoiceBox<T> extends Group {

    private final Text title = new Text(); // lable tipo blocco
    private final ChoiceBox<T> choiceBox;
    private final VBox box;

    public TitledChoiceBox(final String name, final ChoiceBox<T> choice, final double width, final double height) {
        this.title.setText(name);
        this.choiceBox = choice;
        this.choiceBox.setPrefSize(width, height);
        this.box = new VBox(this.title, this.choiceBox);
        this.getChildren().add(this.box);
        this.getStylesheets().add("stylesheet.css");

    }

    public Text getText() {
        return this.title;
    }

    public ChoiceBox<T> getChoiceBox() {
        return this.choiceBox;
    }

    public VBox getVBox() {
        return this.box;
    }

    public void setVBoxSpacing(final double spacing) {
        this.box.setSpacing(spacing);
    }

    public void setTextStyle(final Font font, final String style) {
        this.title.setFont(font);
        this.title.setStyle(style);
    }

}
