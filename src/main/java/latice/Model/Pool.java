package latice.Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pool {

    private List<Tile> pool = new ArrayList<>();
   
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
    
    public int getSize() {
    	return pool.size();
    }
    
    public void addTile(Tile tile) {
		pool.add(tile);
	}
    
    public void drawRack(Rack rack) {
    	while(rack.getSize() != 5) {
    		rack.addTile(pool.remove(0));
            }
    	this.shuffle();
    }       
}

