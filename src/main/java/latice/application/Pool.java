package latice.application;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pool {
	private boolean isEmpty = false;
	
	List<Tile> pool = new ArrayList<Tile>();
	List<Color> color = new ArrayList<Color>();
	color.addAll(List.of(Color.NAVY,Color.MAGENTA,Color.RED,Color.GREEN,Color.TEAL,Color.ORANGE));
	
	List<Shape> shape = new ArrayList<Shape>();
	shape.addAll(List.of(Shape.FEATHER,Shape.BIRD,Shape.TURTLE,Shape.FLOWER,Shape.GECKO,Shape.DOLPHIN));
	
	for(Color colors : color) {
		for(Shape shapes : shape) {
			pool.add(new Tile(colors,shapes));
		}
	}
	
	public void shuffle() {
		Collections.shuffle(this.pool);
	}
	
	public isEmpty() {
		isEmpty = this.pool.isEmpty();
	}
	

	
	
}
