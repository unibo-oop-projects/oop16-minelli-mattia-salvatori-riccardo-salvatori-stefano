package breakout.model;

import java.util.Timer;
import java.util.TimerTask;

/**
 * Enum with all the possible power up that the player can take during the game.
 * A power up is an object that modifies the status of the game for a certain amount of time then it ends is effect.
 */
public enum PowerUpType implements PowerUpFunction {

    LongBar(m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() * 1.5, m.getPaddle().getHeight());
    }, m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() / 1.5, m.getPaddle().getHeight());
    },5),

    ShortBar(m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() / 2, m.getPaddle().getHeight());
    }, m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() * 2, m.getPaddle().getHeight());
    },5),

    ThreeBall(m -> {
        m.addBall();
        m.addBall();
    }, m -> {},0),

    FireBall(m -> m.getBalls().stream().forEach(b -> b.setBounce(BallBouncer.FIRE_BOUNCE)),
             m -> m.getBalls().stream().forEach(b -> b.setBounce(BallBouncer.STANDARD_BOUNCE)),5),

    Bullets(m -> m.getPaddle(), 
            m -> {},5),

    SpeedUP(m -> m.getBalls().stream().forEach(b -> b.getVelocity().mul(1.42)),
            m -> m.getBalls().stream().forEach(b -> b.getVelocity().mul(0.7)),5),

    SpeedDown(m -> m.getBalls().stream().forEach(b -> b.getVelocity().mul(0.7)),
              m -> m.getBalls().stream().forEach(b -> b.getVelocity().mul(1.42)),5),

    LifePlusOne(m -> m.setLife(m.getLife() + 1), 
                m -> {},0),

    RandomBounce(m -> m.addBall(), 
                 m -> {},5);

    private PowerUpFunction function;
    private PowerUpFunction reverse;
    private final int duration;
    private Timer timer;//Timer that handle the life time of a powerup

    /**
     * Constructor to create a new type of power up.
     * 
     * @param function
     *            the function to be applied on the model when this power up is
     *            activated.
     * @param reverse
     *            the function to be applied on the model when the effect ends.
     */
    PowerUpType(final PowerUpFunction function, final PowerUpFunction reverse, final int duration) {
        this.function = function;
        this.reverse = reverse;
        this.duration = duration;
    }

    /**
     * This method perform the effect of the power up for a certain a amount of time then it ends the effect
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
    
    private void remove(final AdvancedMode m) {
        m.removeActivePowerUp(this);
    }
    
    /**
     * Clear the timer of the power up
     */
    public void clearTime(){
        this.timer.cancel();
    }

}

