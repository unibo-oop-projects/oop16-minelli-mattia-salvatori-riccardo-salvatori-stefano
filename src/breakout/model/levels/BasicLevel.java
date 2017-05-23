package breakout.model.levels;

import java.util.List;

import breakout.model.entities.Brick;
import breakout.model.entities.Wall;

public interface BasicLevel {

    List<Brick> getBricks();

    List<Wall> getWalls();

    int getSpawnProb();

}
