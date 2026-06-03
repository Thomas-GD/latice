package latice.Model;

import java.util.ArrayList;
import java.util.List;

public class Rack {
	public final static int MAX_SIZE = 5;
	private List<Tile> rack = new ArrayList<>();
	
	public Rack() {
		super();
	}
	
	public void addTile(Tile tile) {
		if (rack.size() < MAX_SIZE) {
			rack.add(tile);
		}
	}
	
	public void revomeTile(Tile tile) {
		rack.remove(tile);
	}
	
	public void clear() {
		rack.clear();
	}

	public List<Tile> getRack() {
		return rack;
	}


	public int getMAX_SIZE() {
		return MAX_SIZE;
	}
	
	public int getSize() {
		return rack.size();
	}

	public Tile get(int rackIndex) {
		return this.rack.get(rackIndex);
	}

	public void remove(int rackIndex) {
		this.rack.remove(rackIndex);
	}
	
	
	
}
