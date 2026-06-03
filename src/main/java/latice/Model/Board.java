package latice.Model;

import java.util.HashMap;
import java.util.Map;

public class Board{
 
	public static final int SIZE = 9;
	private HashMap<Position, Tile> gridTile;
	private HashMap<Position, SquareType> gridType = new HashMap<>();
	
	{
	    gridType.put(new Position(0, 0), SquareType.SUN);
	    gridType.put(new Position(1, 1), SquareType.SUN);
	    gridType.put(new Position(2, 2), SquareType.SUN);
	    gridType.put(new Position(0, 8), SquareType.SUN);
	    gridType.put(new Position(1, 7), SquareType.SUN);
	    gridType.put(new Position(2, 6), SquareType.SUN);
	    gridType.put(new Position(8, 0), SquareType.SUN);
	    gridType.put(new Position(7, 1), SquareType.SUN);
	    gridType.put(new Position(6, 2), SquareType.SUN);
	    gridType.put(new Position(6, 6), SquareType.SUN);
	    gridType.put(new Position(7, 7), SquareType.SUN);
	    gridType.put(new Position(8, 8), SquareType.SUN);
	    gridType.put(new Position(0, 4), SquareType.SUN);
	    gridType.put(new Position(4, 0), SquareType.SUN);
	    gridType.put(new Position(8, 4), SquareType.SUN);
	    gridType.put(new Position(4, 8), SquareType.SUN);
	    gridType.put(new Position(4, 4), SquareType.MOON);
	    
	}
	public HashMap<Position, Tile> getGridTile() {
		return gridTile;
	}

	public HashMap<Position, SquareType> getGridType() {
		return gridType;
	}
	
	public Board() {
		this.gridTile = new HashMap<Position, Tile>();
	} 
	
	public boolean isTileAt(Position pos) {
		if (this.gridTile == null) return false;
		return this.gridTile.get(pos) instanceof Tile;
	}
	
	public boolean isEmpty() {
		return this.gridTile.isEmpty();
	}


	public boolean placeTile(Position pos,Tile tile) {
		if (this.isTileAt(pos)) {
			return false;
		} else {
			this.gridTile.put(pos, tile);
			return true;
		}
	}
	
	public Tile getTile(Position pos) {
		if (isTileAt(pos)) {
			return this.gridTile.get(pos);
		}
		return null;
	}
	
	public boolean removeTileAt(Position pos) {
		if (this.isTileAt(pos)) {
			this.gridTile.remove(pos);
			return false;
		} else {
			
			return true;
		}
	}
	
	public void display() {
        System.out.print("   ");
        for (int col = 0; col < SIZE; col++) {
            System.out.printf(" %d  ", col);
        }
        System.out.println();

        for (int row = 0; row < SIZE; row++) {
            System.out.printf("%d  ", row);
            for (int col = 0; col < SIZE; col++) {
                Position pos = new Position(row, col);

                if (isTileAt(pos)) {
                    Tile tile = getTile(pos);
                    System.out.printf("[%s]", tile.toString());
                } else {
                    SquareType type = gridType.getOrDefault(pos, SquareType.NORMAL);
                    switch (type) {
                        case SUN:
                            System.out.print("(S) ");
                            break;
                        case MOON:
                            System.out.print("(M) ");
                            break;
                        default:
                            System.out.print("[ ] ");
                            break;
                    }
                }
            }
            System.out.println();
        }
    }

	public SquareType getSquareType(Position pos) {
	    return gridType.getOrDefault(pos, SquareType.NORMAL);
	}
	
	
}