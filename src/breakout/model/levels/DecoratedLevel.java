package breakout.model.levels;

import java.util.List;

import breakout.model.entities.Brick;
import breakout.model.entities.Wall;
import breakout.view.graphics.Colors;
import javafx.scene.image.Image;
import javafx.util.Pair;

public interface DecoratedLevel extends BasicLevel {
	
	String getName();
	Image getBackground();
	List<Pair<Brick, Colors>> getBricksWithColors();
	List<Pair<Wall, Colors>> getWallsWithColors();

}
