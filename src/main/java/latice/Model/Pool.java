package latice.Model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Pool {
    private List<Tile> pool = new ArrayList<>();

    public Pool() {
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
    
    public List<Tile> getPool() {
        return pool;
    }
    

    public void separateInTwoPool() {
    	List<Tile> poolTwo = new ArrayList<Tile>();
    	for(int i = (pool.size()/2)-1;i <= pool.size()-1;i++) {
    		poolTwo.add(pool.remove(i));
    	}
    }
    
}