package breakout.controller;

/**
 * Define the behaviour of a gameloop.
 *
 */
public interface GameLoop {

    /**
     * Start the loop.
     */
    void start();

    /**
     * Stop the loop.
     */
    void stop();

    /**
     * @return true if the loop is running. </br>
     *         false otherwise.
     */
    boolean isRunning();

}
