package breakout.model.entities;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

import breakout.model.AdvancedMode;
import breakout.model.BallBouncer;
import breakout.model.GameStatus;
import breakout.model.AdvancedFactory;

//FIXME Powerup timer do not stop when the game is paused
/**
 * Enum with all the possible power up that the player can take during the game.
 */
public enum PowerUpEffect implements PowerUpFunction {

    // FIXME bug when applying long bar then short bar fast or viceversa
   /**
    * Makes the paddle longer.
    */
    LONG_PADDLE(m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() * 1.5, m.getPaddle().getHeight());
    }, m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() / 1.5, m.getPaddle().getHeight());
    }, 5),

    /**
     * Makes the paddle shorter.
     */
    SHORT_PADDLE(m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() / 1.5, m.getPaddle().getHeight());
    }, m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() * 1.5, m.getPaddle().getHeight());
    }, 5),

    /**
     * Set the ball on fire.
     */
    FIREBALL(m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.setBounce(BallBouncer.FIRE_BOUNCE)),
            m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.setBounce(BallBouncer.ADVANCED_BOUNCE)), 5),
    /**
     * Increse the ball speed.
     */
    SPEED_UP(m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.setSpeed(b.getSpeed() * 1.2)),
            m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.setSpeed(b.getSpeed() * (1 / 1.2))), 5),
    /**
     * Decrese the ball speed.
     */
    SPEED_DOWN(m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.setSpeed(b.getSpeed() * (1 / 1.2))),
            m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.setSpeed(b.getSpeed() * 1.2)), 5),
    /**
     * Generate three balls.
     */
    THREE_BALL(m -> {
        final Ball mainBall = m.getBalls().get(0);
        while (m.getBalls().size() < 3) {
            final Ball newBall = AdvancedFactory.get().createBall();
            newBall.setSpeed(mainBall.getSpeed());
            newBall.setPosition(mainBall.getPosition().getX(), mainBall.getPosition().getY());
            newBall.getVelocity()
                    .setAngle(-(mainBall.getVelocity().getAngle() + new Random()
                                                                            .ints(30, 150) 
                                                                            .findAny().getAsInt()));
            m.addBall(newBall);
        }
    }),

    /**
     * Add 1 life.
     */
    LIFE_UP(m -> m.setLife(m.getLife() + 1)),

    /**
     * Creates projectiles.
     */
    BULLETS(m -> {
        final Timer t = new Timer();
        t.schedule(new TimerTask() {
            private int repetitions;

            @Override
            public void run() {
                if (m.getGameStatus().equals(GameStatus.Running)) {
                    repetitions++;
                    if ((repetitions > 10)) {
                        t.cancel();
                    } else {
                        m.bulletSpawn();
                    }
                } else if (m.getGameStatus().equals(GameStatus.Dead)) {
                    repetitions = 10;
                }
            }
        }, 0, 500);
    }, m -> {
    }, 5);

    // __________TO BE RENDERED__________

    /*
     * RandomBounce(m -> m.getBalls().stream().iterator().forEachRemaining(b ->
     * b.setBounce(BallBouncer.RANDOM_BOUNCE)), m ->
     * m.getBalls().stream().iterator().forEachRemaining(b ->
     * b.setBounce(BallBouncer.CLASSIC_BOUNCE)), 5);
     * 
     * ScorePlus100(m -> m.setScore(m.getScore() + 100));
     */

    // ____________________________________

    private final PowerUpFunction function;
    private final PowerUpFunction reverse;
    private final long duration;
    private Timer timer;

    /**
     * Constructor to create a new type of power up.
     * 
     * @param function
     *            the function to be applied on the model when this power up is
     *            activated.
     * @param reverse
     *            the function to be applied on the model when the effect ends.
     * @param duration
     *            the time duration(seconds) of the power up <br/>
     *            <b>note</b>: if the reverse function is not specified the
     *            power up is permanent.
     */
    PowerUpEffect(final PowerUpFunction function, final PowerUpFunction reverse, final int duration) {
        this.function = function;
        this.reverse = reverse;
        this.duration = duration;
    }

    /**
     * Creates a permanent power up.
     * 
     * @param function
     *            the function to be applied on the model when this power up is
     *            activated.
     */
    PowerUpEffect(final PowerUpFunction function) {
        this.function = function;
        this.reverse = m -> {
        };
        this.duration = 1;
    }

    /**
     * This method perform the effect of the power up for a certain amount of
     * time then it ends the effect of the power up.
     */
    @Override
    public void action(final AdvancedMode m) {
        this.function.action(m);
        this.timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                reverse.action(m);
                disable(m);
            }
        }, this.duration * 1000, 1);
    }

    /**
     * Disable the effect of the power up.
     * 
     * @param m
     *            an advance game model
     */
    public void disable(final AdvancedMode m) {
        if (this.timer != null) {
            this.timer.cancel();
        }
        m.removePowerUp(this);
    }

}
