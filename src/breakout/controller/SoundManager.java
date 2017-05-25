package breakout.controller;

import java.util.List;

import breakout.model.physics.GameObject;

/**
 * Handle the audio of the game.
 */
public interface SoundManager {

    /**
     * Play an audio clip for a particular collision.
     * 
     * @param collision
     *            a
     */
    void playSound(final GameObject collision);

    /**
     * 
     * @param audioList
     *            b
     */
    default void playAll(final List<GameObject> audioList) {
        audioList.forEach(audio -> this.playSound(audio));
    }

}
