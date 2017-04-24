package breakout.model;

import java.util.Timer;
import java.util.TimerTask;

/**
 * Enum with all the possible power up that the player can take during the game.
 */
public enum PowerUpType implements PowerUpFunction {


    // TODO check bug when applying long bar then short bar fast or viceversa
    LongBar(m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() * 1.5, m.getPaddle().getHeight());

    }, m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() / 1.5, m.getPaddle().getHeight());
    }, 5),

    ShortBar(m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() / 1.5, m.getPaddle().getHeight());
    }, m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() * 1.5, m.getPaddle().getHeight());
    }, 5),

    FireBall(m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.setBounce(BallBouncer.FIRE_BOUNCE)),
             m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.setBounce(BallBouncer.CLASSIC_BOUNCE)), 5),

    

    SpeedUP(m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.getVelocity().mul(1.2)),
            m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.getVelocity().mul(0.83)), 5),

    SpeedDown(m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.getVelocity().mul(0.83)),
              m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.getVelocity().mul(1.2)), 5),

    ThreeBall(m -> {
        while (m.getBalls().size() < 3) {
            m.addBall();
        }
    }),

    LifePlusOne(m -> m.setLife(m.getLife() + 1));

    /* TO BE RENDERED
    Bullets(m -> m.paddleShoot()),
    
    RandomBounce(m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.setBounce(BallBouncer.RANDOM_BOUNCE)),
                 m -> m.getBalls().stream().iterator().forEachRemaining(b -> b.setBounce(BallBouncer.CLASSIC_BOUNCE)), 5);

    ScorePlus100(m -> m.setScore(m.getScore() + 100));*/

    private PowerUpFunction function;
    private PowerUpFunction reverse;
    private final int duration;
    private Timer timer; // Timer that handle the life time of a powerup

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
    PowerUpType(final PowerUpFunction function, final PowerUpFunction reverse, final int duration) {
        this.function = function;
        this.reverse = reverse;
        this.duration = duration;
    }

    /**
     * Creates a permanent power up
     * 
     * @param function
     *            the function to be applied on the model when this power up is
     *            activated.
     */
    PowerUpType(final PowerUpFunction function) {
        this.function = function;
        this.reverse = m -> { };
        this.duration = 0;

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
                timer.cancel();
                reverse.action(m);
                remove(m);
            }
        }, this.duration * 1000, 1);
    }

    /**
     * Remove this power up from the list of all active power up in the given
     * game.
     * 
     * @param m
     *            the model where to remove the power up.
     */
    private void remove(final AdvancedMode m) {
        m.removeActivePowerUp(this);
    }

    /**
     * Clear the timer of the power up.
     */
    public void clearTime() {
        this.timer.cancel();
    }

}
