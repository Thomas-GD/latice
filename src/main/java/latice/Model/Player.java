package latice.Model;

import java.util.List;

public class Player {
	private final String name;
	private int point;
	private int tilesPlaced;
	private Pool pool;
	private Rack rack;
	
	public Player(String name) {
		this.name = name;
		this.point = 0;
		this.tilesPlaced = 0;
		this.pool = new Pool();
		this.rack = new Rack();
		
	}
	
	public void addTile(Tile tile) {
		pool.addTile(tile);
	}
	
	public void addPool(List<Tile> pool) {
    	while(!pool.isEmpty()) {
    		this.pool.addTile(pool.remove(0));
            }
        }
	
	
	
	
}
