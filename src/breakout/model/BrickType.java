package breakout.model;

/**
 * Enum for the different types of bricks. It defines life and point value of a
 * particular category of bricks.
 *
 */

public enum BrickType {

    /**
     * Bricks types for a classic model.
     */
    ONE_CLASSIC(1, BrickStructure.SIMPLE), 
    THREE_CLASSIC(3, BrickStructure.SIMPLE), 
    FIVE_CLASSIC(5, BrickStructure.SIMPLE), 
    SEVEN_CLASSIC(7, BrickStructure.SIMPLE),

    /**
     * Advanced brick type.
     */
    UNBREAKABLE_ADVANCED(0, BrickStructure.UNBREAKABLE), 
    SIMPLE_ADVANCED(5, BrickStructure.SIMPLE), 
    HARD_ADVANCED(12, BrickStructure.HARD);

    private int value;
    private BrickStructure structure;

    /**
     * Defines a brick type.
     * 
     * @param value
     *            point given when the brick is destroyed
     * @param type
     *            a structure defined in the enum {@link BrickStructure}
     */
    BrickType(final int value, final BrickStructure structure) {
        this.value = value;
        this.structure = structure;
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
        return this.structure.life;
    }

    /**
     * @return how much life this brick lose when hit
     */
    public int decLife() {
        return this.structure.decLife;
    }

    /**
     * @return the brick structur that "implement" this brick
     */
    public BrickStructure getStructure() {
        return this.structure;
    }




    /**
     * Enum for all the possible brick structure. A brick straucture defines the
     * life of a brick and the damage recived when hit
     */
    public enum BrickStructure {

        /**
         * A brick that is destroyed with one hit.
         */
        SIMPLE(1, 1),

        /**
         * A brick that is destroyed with 3 hit.
         */
        HARD(3, 1),

        /**
         * This type is undestroyable by a normal ball hit.
         */
        UNBREAKABLE(1, 0);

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
    }

}
