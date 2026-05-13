package latice.Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pool {
    private List<Tile> pool = new ArrayList<>();
    private List<Tile> poolTwo = new ArrayList<>();

    public Pool() {
        for (Color color : Color.values()) {
            for (Shape shape : Shape.values()) {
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
    
    public List<Tile> getPoolTwo() {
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
        
        for (int cardIndex = initialSize - 1; cardIndex >= targetSize; cardIndex--) {
            poolTwo.add(pool.remove(cardIndex));
        }
    }
    
    public void drawInitialRacks(Rack rack1, Rack rack2) {
        for (int i = 0; i < Rack.MAX_SIZE; i++) {
            if (!pool.isEmpty()) {
                rack1.addTile(pool.remove(pool.size() - 1));
            }
        }

        for (int i = 0; i < Rack.MAX_SIZE; i++) {
            if (!poolTwo.isEmpty()) {
                rack2.addTile(poolTwo.remove(poolTwo.size() - 1));
            }
        }
    }
    
}