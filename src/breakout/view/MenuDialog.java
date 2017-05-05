package breakout.view;

import java.util.Optional;

import breakout.view.utils.ViewUtils;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * A dialog that shows up when the user click on the menu button during advanced mode.
 */
public class MenuDialog {

    private static final Font TEXT_FONT = Font.loadFont(ViewUtils.getPath("Fonts/airstrikeacad.ttf"),
            ViewUtils.widthScaledToScreen(0.0246));

    private final Alert alert;

    /**
     * @param mainStage
     *          The stage where the dia log is called
     */
    public MenuDialog(final Stage mainStage) {
        this.alert = new Alert(AlertType.NONE,
                "If you press Exit you will go back to main menu. \n"
                        + "Are you sure you want to lose your progress?\n",
                new ButtonType("Exit", ButtonData.OK_DONE), new ButtonType("Cancel", ButtonData.CANCEL_CLOSE));
        this.alert.setHeaderText(null);
        this.alert.setGraphic(null);
        this.alert.getDialogPane().setPrefWidth(mainStage.getWidth() / 2);
        this.alert.getDialogPane().setPrefHeight(mainStage.getWidth() / 5);
        this.alert.initStyle(StageStyle.UNDECORATED);
        this.alert.getDialogPane().getStylesheets().clear();
        this.alert.getDialogPane().getStylesheets().add("stylesheet.css");
        this.alert.getDialogPane().setId("advanced-dialog-pane");
        this.alert.getDialogPane().getChildren().forEach(child -> {
            if (child instanceof Label) {
                ((Label) child).setFont(TEXT_FONT);
                ((Label) child).setTextFill(Color.WHITE);
                ((Label) child).setTextAlignment(TextAlignment.CENTER);
            } else if (child instanceof ButtonBar) {
                ((ButtonBar) child).getButtons().forEach(button -> ((Button) button).setFont(TEXT_FONT));
            }
        });
    }

    /**
     * Shows the dialog and waits for the user response. 
     * @return
     *          An Optional that contains the button pressed by the user
     */
    public Optional<ButtonType> showAndWait() {
        return this.alert.showAndWait();
    }

}
