package breakout.view;

import javafx.scene.paint.Color;

public enum Colors {
    
    CLASSICRED(Color.rgb(234, 78, 89)),
    CLASSICORANGE(Color.rgb(218, 109, 66)),
    CLASSICBROWN(Color.rgb(187, 118, 53)),
    CLASSICYELLOW(Color.rgb(164, 169, 49)),
    CLASSICGREEN(Color.rgb(58, 176, 82)),
    CLASSICBLUE(Color.rgb(60, 80, 205)),
    CLASSICGREY(Color.rgb(142 , 142 , 142)),
    CLASSICLIGHTBLUE(Color.rgb(66,158,130)),
    BLACK(null),
    BLUE(null),
    DARKBLUE(null),
    FIRE(null),
    GREEN(null),
    LIGHTYELLOW(null),
    OLIVEGREEN(null),
    PINK(null),
    RED(null),
    YELLOW(null);

    private final Color color;
    
    Colors(final Color c){
        this.color = c;
    }
    
    public Color get(){
        return this.color;
    }
}
