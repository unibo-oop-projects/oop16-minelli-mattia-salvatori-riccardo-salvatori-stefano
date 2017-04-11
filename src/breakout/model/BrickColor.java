package breakout.model;

public enum BrickColor {
   
    CLASSIC_RED(1), 
    CLASSIC_ORANGE(2), 
    CLASSIC_BROWN(3), 
    CLASSIC_YELLOW(4), 
    CLASSIC_GREEN(5), 
    CLASSIC_BLUE(6), 
    CLASSIC_GREY(7), 
    CLASSIC_LIGHTBLUE(8);

    private int value;

    BrickColor(final int value) {
        this.value = value;
    }

    /**
     * @return the value
     */
    public int getValue() {
        return value;
    }

}
