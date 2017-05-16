package breakout.view.graphics;

import java.util.EnumSet;

import breakout.model.entities.PowerUpEffect;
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
    SIMPLE_BRICKS("/Images/Bricks/Simple/Brick"),

    /**
     * Hard Bricks images.
     */
    HARD_BRICKS("/Images/Bricks/Hard/Hard"),

    /**
     * Unbreakable Bricks images.
     */
    UNBREAKABLE_BRICKS("/Images/Bricks/Unbreakable/Unbreakable"),

    /**
     * Paddles images.
     */
    PADDLES("/Images/Paddles/Paddle"),

    /**
     * Balls images.
     */
    BALLS("/Images/Balls/Ball"),

    /**
     * Power Ups images.
     */
    POWER_UPS("/Images/PowerUps/"),

    /**
     * Backgrounds.
     */
    BACKGROUNDS("/Images/Backgrounds/");

    private static final EnumSet<Images> DAMAGEABLE = EnumSet.of(HARD_BRICKS);
    private static final EnumSet<Images> STANDARD = EnumSet.of(SIMPLE_BRICKS, UNBREAKABLE_BRICKS, PADDLES, BALLS);
    private static final EnumSet<Images> BACKGROUND = EnumSet.of(BACKGROUNDS);
    private final String pathToImage;

    Images(final String pathToImage) {
        this.pathToImage = pathToImage;
    }

    /**
     * @param background
     *            the background
     * @return the image of the object
     */
    public Image getBackgroundImage(final Backgrounds background) {
        if (BACKGROUND.contains(this)) {
            return new Image(ViewUtils.getPath(this.pathToImage + background.getName() + ".jpg"));
        } else {
            throw new IllegalStateException("The image you want is not a background image");
        }
    }

    /**
     * @param name
     *            the background
     * @return the image of the object
     */
    public Image getBackgroundImage(final String name) {
        if (BACKGROUND.contains(this)) {
            return new Image(ViewUtils.getPath(this.pathToImage + name + ".jpg"));
        } else {
            throw new IllegalStateException("The image you want is not a background image");
        }
    }

    /**
     * @param color
     *            The color of the image
     * @return the image of the object
     */
    public Image getImage(final Colors color) {
        if (STANDARD.contains(this)) {
            return new Image(ViewUtils.getPath(this.pathToImage + "_" + color.name() + ".png"));
        } else {
            throw new IllegalStateException("The image you want is not a standard image");
        }
    }

    /**
     * 
     * @param powerUp
     *            The power up you want the image.
     * @return The image of the power up
     */
    public Image getImage(final PowerUpEffect powerUp) {
        if (this.equals(POWER_UPS)) {
            return new Image(ViewUtils.getPath(this.pathToImage + powerUp.name() + ".png"));
        } else {
            throw new IllegalStateException("The image you want is not a powerUp");
        }
    }

    /**
     * @param color
     *            The color of the image
     * @param damage
     *            A number that rapresent the damage to "apply" to the image
     * @return The image of the object
     */
    public Image getDamagedImage(final Colors color, final int damage) {
        if (DAMAGEABLE.contains(this)) {
            return new Image(ViewUtils.getPath(this.pathToImage + damage + "_" + color.name() + ".png"));
        } else {
            throw new IllegalStateException("The image isn't damageable");
        }
    }

}
