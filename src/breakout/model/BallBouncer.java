package breakout.model;

import breakout.model.physics.BounceHandler;
import breakout.model.physics.GameObject;

/**
 * Enum that defines different types of bounce performed by the ball
 *
 */
public enum BallBouncer implements BounceHandler<Ball> {

    STANDARD_BOUNCE((who, which) -> {
        if (which instanceof Paddle) {
            final double left = which.getPosition().getX() + which.getBounds().getWidth() / 4;
            final double mid = which.getPosition().getX() + 2 * which.getBounds().getWidth() / 4;
            final double right = which.getPosition().getX() + 3 * which.getBounds().getWidth() / 4;

            if (who.getPosition().getX() < left) {
                who.getVelocity().setAngle(40);
                who.invertVelocityY();
                who.invertVelocityX();
            } else if (who.getPosition().getX() < mid) {
                who.getVelocity().setAngle(75);
                who.invertVelocityX();
                who.invertVelocityY();
            } else if (who.getPosition().getX() < right) {
                who.getVelocity().setAngle(-75);
            } else {
                who.getVelocity().setAngle(40);
                who.invertVelocityY();
            }

        } else {
            if (Math.abs(who.getBounds().overlapX(which)) < Math.abs(who.getBounds().overlapY(which))) {
                who.invertVelocityX();
            } else {
                who.invertVelocityY();
            }
        }
    }),

    FIRE_BOUNCE((who, which) -> {
        if (which instanceof Paddle) {
            final double left = which.getPosition().getX() + which.getBounds().getWidth() / 4;
            final double mid = which.getPosition().getX() + 2 * which.getBounds().getWidth() / 4;
            final double right = which.getPosition().getX() + 3 * which.getBounds().getWidth() / 4;

            if (who.getPosition().getX() < left) {
                who.getVelocity().setAngle(40);
                who.invertVelocityY();
                who.invertVelocityX();
            } else if (who.getPosition().getX() < mid) {
                who.getVelocity().setAngle(75);
                who.invertVelocityX();
                who.invertVelocityY();
            } else if (who.getPosition().getX() < right) {
                who.getVelocity().setAngle(-75);
            } else {
                who.getVelocity().setAngle(40);
                who.invertVelocityY();
            }


        } else if (which instanceof Wall) {
            if (Math.abs(who.getBounds().overlapX(which)) < Math.abs(who.getBounds().overlapY(which))) {
                who.invertVelocityX();
            } else {
                who.invertVelocityY();
            }
        }

    }),

    RANDOM_BOUNCE((who, which) -> {
    });

    private BounceHandler<Ball> b;

    private BallBouncer(final BounceHandler<Ball> b) {
        this.b = b;
    }

    public void computeBounce(final Ball who, final GameObject which) {
        this.b.computeBounce(who, which);

    }

}
