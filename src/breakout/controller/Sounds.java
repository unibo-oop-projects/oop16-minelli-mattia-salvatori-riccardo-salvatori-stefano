package breakout.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import breakout.view.utils.ViewUtils;
import javafx.scene.media.AudioClip;

/**
 * Class that play sounds of the game.
 *
 */
public final class Sounds {

    /**
     * Enum for available sounds.
     *
     */
    public enum AvailableSounds {

        /**
         * 
         */
        PADDLE_HIT("/Sounds/FX/Classic_bip.wav"),

        /**
         * 
         */
        BRICK_HIT("/Sounds/FX/Classic_bop.wav"),

        /**
         * 
         */
        POWER_UP("/Sounds/FX/PowerUP.wav"),

        /**
         * 
         */
        BRICK_CRACK("/Sounds/FX/Crack.wav"),

        /**
         * 
         */
        UNBREAKABLE_HIT("/Sounds/FX/Metal_hit.wav"),

        /**
         * 
         */
        PROJECTILE_EXPLOSION("/Sounds/FX/Fuzzsound-bullet.wav");

        private final String path;

        /**
         * @param path
         *            the path for the sounds in the res folder
         */
        AvailableSounds(final String path) {
            this.path = path;
        }

        /**
         * @return the sound
         */
        public AudioClip getSound() {
            return new AudioClip(ViewUtils.getPath(this.path));

        }

    }

    private static Sounds singleton;
    private final Map<AvailableSounds, AudioClip> soundsMap = new HashMap<>();

    private Sounds() {
        Arrays.asList(AvailableSounds.values()).forEach(sound -> {
            this.soundsMap.put(sound, sound.getSound());
        });
    }

    /**
     * @return the instance of the singleton
     */
    public static Sounds get() {
        if (Objects.isNull(singleton)) {
            singleton = new Sounds();
        }
        return singleton;
    }

    /**
     * 
     * @param sound
     *            the name of the sound
     * @return the audioclip
     */
    public AudioClip getSound(final AvailableSounds sound) {
        return this.soundsMap.get(sound);
    }

}
