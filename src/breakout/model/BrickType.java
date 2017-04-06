package breakout.model;

/**
 * Enum for the different types of bricks.
 * It defines life and point value of a particular category of bricks.
 *
 */
public enum BrickType {
    
    Simple( 1 , 5),
    
    Hard(3 , 10);
    
    
    private int life;
    private int brickValue;
    
    /**
     * Instanciate a brick type
     * @param life the number of hits needed to destroy this brick
     * @param brickValue point given when this brick is destructed
     */
    BrickType (final int life ,final int brickValue){
        this.brickValue = brickValue;
        this.life = life;
    }
    
    /**
     * Getter for the value
     */
    public int getValue() {
        return this.brickValue;
    }
    
    /**
     * Getter for the life
     */
    public int getLife(){
        return this.life;
    }
    
}
