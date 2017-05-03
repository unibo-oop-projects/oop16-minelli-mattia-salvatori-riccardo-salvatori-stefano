package breakout.view.graphics;

import breakout.model.entities.PowerUpType;
import breakout.view.utils.ViewUtils;
import javafx.scene.image.Image;

/**
 * Enum for game objects images in the game.
 *
 */
public enum Images {

    /**
     * Simple Bricks images.
     */
    SIMPLE_BRICK("Images/Bricks/Simple/Brick"),

    /**
     * Hard Bricks images.
     */
    HARD_BRICK("Images/Bricks/Hard/Hard"),

    /**
     * Unbreakable Bricks images.
     */
    UNBREAKABLE_BRICK("Images/Bricks/Unbreakable/Unbreakable"),

    /**
     * Paddles images.
     */
    PADDLE("Images/Paddles/Paddle"),

    /**
     * Balls images.
     */
    BALL("Images/Balls/Ball"),

    /**
     * Power Ups images.
     */
    POWER_UP("Images/PowerUps/");

    private final String pathToImage;

    Images(final String pathToImage) {
        this.pathToImage = pathToImage;
    }

    /**
     * 
     * @param color
     *            The color of the image
     * @return the image of the object
     */
    public Image getImage(final Colors color) {
        return new Image(ViewUtils.getPath(this.pathToImage + "_" + color.name() + ".png"));
    }

    /**
     * @param color
     *            The color of the image
     * @param damage
     *            A number that rapresent the damage to "apply" to the image
     * @return The image of the object
     */
    public Image getDamagedImage(final Colors color, final int damage) {
        return new Image(ViewUtils.getPath(this.pathToImage + damage + "_" + color.name() + ".png"));
    }

    /**
     * 
     * @param powerUp
     *            The power up you want the image.
     * @return The image of the power up
     */
    public Image getPowerUpImage(final PowerUpType powerUp) {
        return new Image(ViewUtils.getPath(this.pathToImage + powerUp.name() + ".png"));
    }

}
