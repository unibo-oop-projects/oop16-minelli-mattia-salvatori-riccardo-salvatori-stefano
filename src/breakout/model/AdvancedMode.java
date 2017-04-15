package breakout.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

public class AdvancedMode extends AbstractModel {
    
    
    private List<PowerUp> puList;
    private PowerUpGenerator puGenerator;
    private List<PowerUpType> activePowerUp;
    //private Timer timer = new Timer();

    public AdvancedMode(final List<Level> lvlList ,final int ballRadius , final int paddleWidth) {
        super(lvlList,ballRadius, paddleWidth);
        this.puList = new ArrayList<>();
        this.puGenerator = new  PowerUpGenerator(lvlList.get(0).getPowerUpSpawnProbability());
        this.activePowerUp = new ArrayList<>();
    }
    
    @Override
    public void updateAll(final double time) {
        super.updateAll(time);
        if(this.getGameStatus().equals(GameStatus.Stopped)){
            this.puList.clear();
            this.clearActivePowerUp();
        }
        if(!this.puList.isEmpty()){
            super.updateAndRemove(this.puList, time);
        }
  
    }
    
    private void clearActivePowerUp(){
        this.activePowerUp.stream().forEach(p -> p.clearTime());
        this.activePowerUp.clear();
    }
    
    @Override
    public void checkCollisions() {
        super.checkCollisions();
        if(!this.puList.isEmpty()){
            this.puList.stream().filter(p -> p.collidedWith(this.getPaddle()))
                                .findAny()
                                .ifPresent(p -> {
                                    if (!this.activePowerUp.contains(p.getType())) {
                                        p.apply(this);
                                        this.activePowerUp.add(p.getType());
                                    }
                                    this.puList.remove(p); // TODO temporizzazione !!!!
                                });
        }
  
    }

    @Override
    protected void gameUpdateOnBrickCollision(final Brick brick) {
        Optional<PowerUp> p = this.puGenerator.generateFrom(brick.getPosition());
        if(p.isPresent()){
            this.puList.add(p.get());
        }

    }

    @Override
    protected void gameUpdateOnPaddleCollision() {
        
    }

    @Override
    protected void gameUpdateOnWallCollision(final Wall wall) {
    }

    //TODO migliorare
    public void addBall() {
        Ball b = this.getBalls().get(0);
        Ball newBall = new Ball(b.getPosition().getX(), b.getPosition().getY(), (int) b.getSpeed(),
                -(b.getVelocity().getAngle() + new Random().nextInt(180)), b.getWidth(), b.getHeight());
        this.getBalls().add(newBall);
    }

    public List<PowerUp> getPowerUps(){
        return this.puList;
    }
    
    public void removeActivePowerUp(final PowerUpType p){
        this.activePowerUp.remove(p);
        
    }

}
