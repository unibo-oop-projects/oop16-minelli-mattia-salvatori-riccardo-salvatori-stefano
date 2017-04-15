package breakout.model;

import java.util.Timer;
import java.util.TimerTask;

public enum PowerUpType implements PowerUpFunction {

    LongBar(m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() * 2, m.getPaddle().getHeight());
    }, m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() / 2, m.getPaddle().getHeight());
    }),

    ShortBar(m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() / 2, m.getPaddle().getHeight());
    }, m -> {
        m.getPaddle().setBounds(m.getPaddle().getWidth() * 2, m.getPaddle().getHeight());
    }),

    ThreeBall(m -> {
        m.addBall();
        m.addBall();
    }, m -> {}),

    FireBall(m -> m.getBalls().stream().forEach(b -> b.setBounce(BallBouncer.FIRE_BOUNCE)),
             m -> m.getBalls().stream().forEach(b -> b.setBounce(BallBouncer.STANDARD_BOUNCE))),

    Bullets(m -> m.getPaddle(), 
            m -> {}),

    SpeedUP(m -> m.getBalls().stream().forEach(b -> b.getVelocity().mul(1.42)),
            m -> m.getBalls().stream().forEach(b -> b.getVelocity().mul(0.7))),

    SpeedDown(m -> m.getBalls().stream().forEach(b -> b.getVelocity().mul(0.7)),
              m -> m.getBalls().stream().forEach(b -> b.getVelocity().mul(1.42))),

    LifePlusOne(m -> m.setLife(m.getLife() + 1), 
                m -> {}),

    RandomBounce(m -> m.addBall(), 
                 m -> {});

    private final static int DURATION = 5;
    private PowerUpFunction function;
    private PowerUpFunction reverse;
    private Timer timer;
    PowerUpType(final PowerUpFunction function, final PowerUpFunction reverse) {
        this.function = function;
        this.reverse = reverse;
    }

    @Override
    public void apply(final AdvancedMode m) {
        this.function.apply(m);
        this.timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                timer.cancel();
                reverse.apply(m);
                remove(m);
            }
        }, DURATION * 1000, 1);
    }
    
    private void remove(final AdvancedMode m) {
        m.removeActivePowerUp(this);
    }
    
    public void clearTime(){
        this.timer.cancel();
    }

}

