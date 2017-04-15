package breakout.model;

/**
 * Enum for the different types of bricks. It defines life and point value of a
 * particular category of bricks.
 *
 */

public enum BrickType {

    ONE_CLASSIC(1, Bricks.SIMPLE), 
    THREE_CLASSIC(3, Bricks.SIMPLE), 
    FIVE_CLASSIC(5, Bricks.SIMPLE), 
    SEVEN_CLASSIC(7,Bricks.SIMPLE);
    
    
    
    
    
    private int value;
    private Bricks type;

    private BrickType(final int value, final Bricks type) {
        this.value = value;
        this.type = type;
    }

    /**
     * @return the score given when the brick is destroyed
     */
    public int getValue() {
        return this.value;
    }

    /**
     * @return the life of the brick
     */
    public int getLife() {
        return this.type.life;
    }

    /**
     * @return how much life this brick lose when hit
     */
    public int decLife() {
        return this.type.decLife;
    }
    
    /**
     * @return 
     */
    public Bricks getType() {
        return this.type;
    }
    
    public String toString(){
        return this.name();
    }

    public enum Bricks {

        SIMPLE(1, 1),

        HARD(3, 1),

        UNDESTROYABLE(1, 0); //this type is undestroyable by a normal ball hit

        private int life;
        private int decLife;

        /**
         * Instanciate a brick type
         * 
         * @param life
         *            the number of hits needed to destroy this type of brick
         * @param decLife
         *            how much life this type of brick loses when hit
         */
        Bricks(final int life, final int decLife) {
            this.life = life;
            this.decLife = decLife;
        }
        
        public String toString(){
            return this.name();
        }
    }

}
