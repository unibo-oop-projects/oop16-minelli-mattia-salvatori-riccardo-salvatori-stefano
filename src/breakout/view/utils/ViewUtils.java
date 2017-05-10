package breakout.view.utils;

/**
 * A class for view utilities.<br/>
 * Implements some usefull methods to be used in scenes.
 *
 */
public final class ViewUtils {
    /**
     * The width of the stage.
     */
    public static final double STAGE_WIDTH = 1280;
    /**
     * The height of the stage.
     */
    public static final double STAGE_HEIGHT = 768;

    /**
     * Private constructor. This is a utlity class.
     */
    private ViewUtils() {
    }

    /**
     * Finds the path of the resource with the given name. A resource is some
     * data (images, audio, text, etc) that can be accessed by class code in a
     * way that is independent of the location of the code.
     * 
     * The name of a resource is a '/'-separated path name that identifies the
     * resource.
     * 
     * @param resName
     *            The resource to find
     * @return the path to the resource.
     */
    public static String getPath(final String resName) {
        return ViewUtils.class.getResource(resName).toExternalForm();
    }
}
