package breakout.model;

/**
 * Enum for the different types of bricks. It defines life and point value of a
 * particular category of bricks.
 *
 */

public enum BrickType {

    /**
     * Bricks types for a classic model
     */
    ONE_CLASSIC(1, BrickStructure.SIMPLE), 
    THREE_CLASSIC(3, BrickStructure.SIMPLE), 
    FIVE_CLASSIC(5, BrickStructure.SIMPLE), 
    SEVEN_CLASSIC(7,BrickStructure.SIMPLE);
    
    //TODO brick type for advanced model
    
    
    
    
    
    private int value;
    private BrickStructure type;

    private BrickType(final int value, final BrickStructure type) {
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
     * @return the brick structur that "implement" this brick
     */
    public BrickStructure getType() {
        return this.type;
    }
    
    public String toString(){
        return this.name();
    }

    private enum BrickStructure {

        /**
         * A brick that is destroyed with one hit
         */
        SIMPLE(1, 1),

        /**
         * A brick that is destroyed with 3 hit
         */
        HARD(3, 1),

        /**
         * This type is undestroyable by a normal ball hit
         */
        UNDESTROYABLE(1, 0); 

        private int life;
        private int decLife;

        /**
         * Instanciate a brick structure
         * 
         * @param life
         *            the number of hits needed to destroy this type of brick
         * @param decLife
         *            how much life this type of brick loses when hit
         */
        BrickStructure(final int life, final int decLife) {
            this.life = life;
            this.decLife = decLife;
        }
        
        public String toString(){
            return this.name();
        }
    }

}
