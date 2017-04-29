package breakout.view.utils;

import java.awt.Toolkit;

import javafx.stage.Screen;
import javafx.stage.Stage;

/**
 * A class for view scaling utilities.<br/>
 * Implements some usefull methods to be used in JavaFX scenes.
 *
 */
public final class ViewUtils {
    /**
     * The width of the screen actually in use.
     */
    public static final double SCREEN_WIDTH = Screen.getPrimary().getVisualBounds().getWidth();
    /**
     * The height of the screen actually in use.
     */
    public static final double SCREEN_HEIGHT = Screen.getPrimary().getVisualBounds().getHeight();
    /**
     * The resolution of the actual screen.
     */
    public static final double SCREEN_RESOLUTION = Toolkit.getDefaultToolkit().getScreenResolution();

    /**
     * Private constructor. This is a utlity class.
     */
    private ViewUtils() {
    }

    /**
     * Set the stage to be full screen mode.
     * 
     * @param currentStage
     *            the stage to maximize
     */
    public static void setStageFullScreen(final Stage currentStage) {
        currentStage.setWidth(SCREEN_WIDTH);
        currentStage.setHeight(SCREEN_HEIGHT);
        currentStage.setMaximized(true);

    }

    /**
     * Scale the given value according to the screen width.
     * 
     * @param value
     *            to scale
     * @return the new value scaled to the user screen size
     */
    public static double widthScaledToScreen(final double value) {
        return value * SCREEN_WIDTH;
    }

    /**
     * Scale the given value according to the screen height.
     * 
     * @param value
     *            to scale
     * @return the new value scaled to the user screen size
     */
    public static double heightScaledToScreen(final double value) {
        return value * SCREEN_HEIGHT;
    }

    /**
     * Finds the path of the resource with the given name. A resource is some data (images,
     * audio, text, etc) that can be accessed by class code in a way that is
     * independent of the location of the code.
     * 
     * The name of a resource is a '/'-separated path name that identifies the
     * resource.
     * 
     * @param resName
     *            The resource to find
     * @return the path to the resource.
     */
    public static String getPath(final String resName) {
        return ClassLoader.getSystemClassLoader().getResource(resName).toExternalForm();
    }
}
