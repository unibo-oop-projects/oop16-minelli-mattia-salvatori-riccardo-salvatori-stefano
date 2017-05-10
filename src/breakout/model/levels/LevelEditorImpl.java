package breakout.model.levels;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import breakout.model.entities.Wall;
import breakout.model.entities.Brick;
import breakout.model.entities.BrickImpl;
import breakout.model.entities.BrickType;
import breakout.model.entities.BrickType.BrickStructure;
import breakout.view.graphics.Colors;
import breakout.view.utils.ViewUtils;
import javafx.geometry.Point2D;
import javafx.scene.image.Image;
import javafx.util.Pair;

public class LevelEditorImpl implements DecoratedLevel, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4909904128628244456L;
	
	private static final double BRICK_WIDTH = ViewUtils.widthScaledToScreen(0.05);
	private static final double BRICK_HEIGHT = ViewUtils.heightScaledToScreen(0.0333);

	private String name;
	private int spawn;
	private Image background;
	private Map<Brick, Colors> listaBrick = new HashMap<>();

	public LevelEditorImpl() {

	}

	public void setList(final Map<Pair<Integer, Integer>, Pair<BrickStructure, Colors>> listaBrick) {
		listaBrick.forEach((k, v) -> {
			this.addBrick(k, v.getKey(), v.getValue());
		});
	}

	public void addBrick(final Pair<Integer, Integer> position, final BrickStructure b, final Colors c) {
		final Brick brick = new BrickImpl(BrickType.SIMPLE_ADVANCED,
				new Point2D(BRICK_WIDTH * position.getKey(), BRICK_HEIGHT * position.getValue()), BRICK_WIDTH,
				BRICK_HEIGHT);
		this.listaBrick.put(brick, c);
	}

	public void removeBrick(final Pair<Integer, Integer> position, final BrickStructure b, final Colors c) {
		final Brick brick = new BrickImpl(BrickType.SIMPLE_ADVANCED,
				new Point2D(BRICK_WIDTH * position.getKey(), BRICK_HEIGHT * position.getValue()), BRICK_WIDTH,
				BRICK_HEIGHT);
		this.listaBrick.remove(brick);
	}

	public void setSpawn(int p) {
		this.spawn = p;
	}

	public void setBackground(Image p) {
		this.background = p;
	}

	//TODO copia difensiva da committare
	public List<Pair<Brick, Colors>> getBricksWithColors() {
		return new ArrayList<>(listaBrick.keySet().stream().map(q -> new Pair<>(q, listaBrick.get(q)))
				.collect(Collectors.toList()));
	}
    //TODO copia difensiva da committare
	public List<Brick> getBricks() {
		return new ArrayList<>(this.listaBrick.keySet().stream().collect(Collectors.toList()));
	}

	public List<Wall> getWalls() {
		return null;
	}

	public List<Pair<Wall, Colors>> getWallsWithColors() {
		return null;

	}

	public void setName(final String name) {
		this.name = name;

	}

	@Override
	public int getSpawnProb() {
		return this.spawn;
	}

	@Override
	public String getName() {
		return this.name;
	}

	@Override
	public Image getBackground() {
		return this.background;
	}
}
