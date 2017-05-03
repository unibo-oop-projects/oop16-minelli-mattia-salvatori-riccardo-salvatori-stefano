package breakout.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import breakout.model.entities.PowerUp;
import breakout.model.entities.PowerUpType;
import javafx.geometry.Point2D;

/**
 * Class that handle power up spawns during the advanced game.
 *
 */
public final class PowerUpGenerator {

    private static final PowerUpGenerator SINGLETON = new PowerUpGenerator();
    private static final int DEFAULT_PROBABILITY = 50;
    private final List<PowerUpType> types;
    private final int probability;

    /**
     * Private constructure.
     */
    private PowerUpGenerator() {
        this.types = new ArrayList<>(Arrays.asList(PowerUpType.BULLETS));
        this.probability = DEFAULT_PROBABILITY;
    }

    /**
     * @return A power up generator.
     */
    public static PowerUpGenerator getPowerUpGenerator() {
        return SINGLETON;
    }

    /**
     * Set the probability to generate a power up.
     * 
     * @param probability
     *            an integer between 0 and 100 that rappresent the porbability
     * @throws IllegalArgumentException
     *             if the integer is not a valid probability
     */
    public void setProbability(final int probability) throws IllegalArgumentException {
        if (probability < 0 || probability > 100) {
            throw new IllegalArgumentException();
        }

    }

    /**
     * Randomly generates a power up in the given position from all the
     * possible. power up from {@link PowerUpType}
     * 
     * @param pos
     *            The position where the power up must spawn
     * @return An optional that contains the spefic power up if a power up has
     *         been generated, otherwise is empty
     */
    public Optional<PowerUp> generateFrom(final Point2D pos) {
        if (this.isToGenerate()) {
            return Optional.of(AdvancedFactory.createPowerUp(this.getTypeFromList(), pos));
        } else {
            return Optional.empty();
        }

    }

    /**
     * Determines the result of an aleatory event.
     * 
     * @return true if the event was successful.<br/>
     *         false otherwise
     */
    private boolean isToGenerate() {
        return this.probability >= new Random().nextInt(100);
    }

    /**
     * Get a random power up type from the list of power up types
     * 
     * @return a power up type
     */
    private PowerUpType getTypeFromList() {
        return this.types.get(new Random().nextInt(this.types.size()));

    }

}
