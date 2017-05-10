package breakout.model.levels;

import breakout.model.entities.Brick;
import breakout.model.entities.Wall;
import java.util.List;

public interface BasicLevel {

    List<Brick> getBricks();

    List<Wall> getWalls();

    int getSpawnProb();

}
