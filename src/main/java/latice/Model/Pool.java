package latice.Model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Pool {
    private List<Tile> pool = new ArrayList<>();
    List<Tile> poolTwo = new ArrayList<>();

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
    
    public List<Tile> pool() {
        return pool;
    }
    
    public List<Tile> poolTwo() {
        return poolTwo;
    }
    
    public int getSize() {
    	return pool.size();
    }
    
    public int getSizeTwo() {
    	return poolTwo.size();
    }
    
    public void separateInTwoPool() {
    	int initialSize = pool.size();
        int targetSize = initialSize / 2;
        
        for (int i = initialSize - 1; i >= targetSize; i--) {
            poolTwo.add(pool.remove(i));
        }
    }
    
    public void drawInitialRacks(Rack rack1, Rack rack2) {
        for (int i = 0; i < 6; i++) {
            if (!pool.isEmpty()) {
                rack1.addTile(pool.remove(pool.size() - 1));
            }
        }

        for (int i = 0; i < 6; i++) {
            if (!poolTwo.isEmpty()) {
                rack2.addTile(poolTwo.remove(poolTwo.size() - 1));
            }
        }
    }
    
}