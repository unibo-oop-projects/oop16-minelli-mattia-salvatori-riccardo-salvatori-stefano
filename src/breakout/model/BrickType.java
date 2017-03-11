package breakout.model;

public enum BrickType {
    
    Simple( 1 , 5),
    
    Hard(3 , 10);
    
    
    private int life;
    private int brickValue;/*Point given when destructed*/
    
    BrickType (final int life ,final int brickValue){
        this.brickValue = brickValue;
        this.life = life;
    }
    
    public int getValue() {
        return this.brickValue;
    }
    
    public int getLife(){
        return this.life;
    }
    
    
}
