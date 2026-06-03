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
	
	public void drawRack() {
    	this.pool.drawRack(this.rack);
        }
	
	public List<Tile> getRack() {
		return this.rack.getRack();
	}
	
	public int getRackSize() {
		return this.rack.getSize();
	}
	
	public List<Tile> getPool() {
        return this.pool.getPool();
    }
	
	public Pool pool() {
        return this.pool;
    }
	
	public Rack rack() {
        return this.rack;
    }
	
	public int getPoolSize() {
		return this.pool.getSize();
	}

	public int getPoint() {
		return point;
	}

	public void setPoint(int point) {
		this.point = point;
	}
	
	public void addPoint(int point) {
		this.point = this.point + point;
	}

	public int getTilesPlaced() {
		return tilesPlaced;
	}

	public void setTilesPlaced(int tilesPlaced) {
		this.tilesPlaced = tilesPlaced;
	}

	public String getName() {
		return name;
	}

}