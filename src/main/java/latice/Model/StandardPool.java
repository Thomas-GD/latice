package latice.Model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class StandardPool {
    
	private static final int NB_PLAYER = 2;
	private List<Tile> pool = new ArrayList<>();

    public StandardPool() {
        List<Color> colors = Arrays.asList(Color.NAVY, Color.MAGENTA, Color.RED, Color.GREEN, Color.TEAL, Color.ORANGE);
        List<Shape> shapes = Arrays.asList(Shape.FEATHER, Shape.BIRD, Shape.TURTLE, Shape.FLOWER, Shape.GECKO, Shape.DOLPHIN);

        for (Color color : colors) {
            for (Shape shape : shapes) {
                pool.add(new Tile(color, shape));
                pool.add(new Tile(color, shape));
            }
        }

        shuffle();
    }

    public void shuffle() {
        Collections.shuffle(this.pool);
    }

    public boolean isEmpty() {
        return this.pool.isEmpty();
    }
    
    public List<Tile> pool() {
        return pool;
    }
    
    public int getSize() {
    	return pool.size();
    }
    
    
    public void separateInEquitablePool() {
    	int initialSize = pool.size();
        int targetSize = initialSize / NB_PLAYER;

        for (int playerX = 1; playerX == NB_PLAYER;playerX ++) {
        	Pool poolPlayer = new Pool();
        	
        }
    }
    
    
}