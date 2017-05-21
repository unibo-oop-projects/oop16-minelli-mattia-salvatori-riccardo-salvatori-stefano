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
     * @return true of the loop is running, false otherwise.
     */
    boolean isRunning();

}
