package latice.Model;

import java.util.ArrayList;
import java.util.List;

public class Rack {
	private final int MAX_SIZE = 5;
	private List<Tile> rack = new ArrayList();
	
	public Rack(List rack) {
		super();
		this.rack = rack;
	}
	
	public void addTile(Tile tile) {
		rack.add(tile);
	}
	
	public void revomeTile(Tile tile) {
		rack.remove(tile);
	}
	
	public void clear() {
		rack.clear();
	}

	public List getRack() {
		return rack;
	}

	public void setRack(List rack) {
		this.rack = rack;
	}

	public int getMAX_SIZE() {
		return MAX_SIZE;
	}
	
	
	
}
