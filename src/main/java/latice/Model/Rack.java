package latice.Model;

import java.util.ArrayList;
import java.util.List;

import latice.application.Tile;

public class Rack {
	private final int MAX_SIZE = 5;
	private List rack = new ArrayList();
	
	public Rack(List rack) {
		super();
		this.rack = rack;
	}
	
	public void addTile(Tile tile) {
		//TODO
	}
	
	public void revomeTile(Tile tile) {
		//TODO
	}
	
	public void clear() {
		//TODO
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
