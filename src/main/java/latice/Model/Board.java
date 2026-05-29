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
		this.gridTile = gridTile;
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
	
	/*

 

    private String key(int row, int col) {
        return row + "," + col;
    }
 

    public Square getSquare(int row, int col) {
        if (!isValidPosition(row, col)) {
            throw new IllegalArgumentException(
                "Position hors plateau: (" + row + "," + col + ")");
        }
        return grid.get(key(row, col));
    }
 
    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }
 
    public boolean isEmpty(int row, int col) {
        if (!isValidPosition(row, col)) return false;
        Square sq = grid.get(key(row, col));
        return sq == null || sq.isEmpty();
    }
 
    public boolean isBoardEmpty() {
        for (Square sq : grid.values()) {
            if (!sq.isEmpty()) return false;
        }
        return true;
    }

    public void placeTile(Tile tile, int row, int col) {
        if (!isValidPosition(row, col)) {
            throw new IllegalArgumentException(
                "Position hors plateau: (" + row + "," + col + ")");
        }
        grid.get(key(row, col)).setTile(tile);
    }

    public void removeTile(int row, int col) {
        if (isValidPosition(row, col)) {
            Square sq = grid.get(key(row, col));
            if (sq != null) sq.removeTile();
        }
    }

    private static final int[][] DIRECTIONS = {{-1,0},{1,0},{0,-1},{0,1}};

    public Square[] getNeighbors(int row, int col) {
        int count = 0;
        for (int[] d : DIRECTIONS) {
            if (isValidPosition(row + d[0], col + d[1])) count++;
        }
        Square[] neighbors = new Square[count];
        int idx = 0;
        for (int[] d : DIRECTIONS) {
            int nr = row + d[0], nc = col + d[1];
            if (isValidPosition(nr, nc)) {
                neighbors[idx++] = grid.get(key(nr, nc));
            }
        }
        return neighbors;
    }

    public int countMatchingNeighbors(Tile tile, int row, int col) {
        int count = 0;
        for (int[] d : DIRECTIONS) {
            int nr = row + d[0], nc = col + d[1];
            if (isValidPosition(nr, nc)) {
                Square sq = grid.get(key(nr, nc));
                if (sq != null && !sq.isEmpty() && tile.matches(sq.getTile())) {
                    count++;
                }
            }
        }
        return count;
    }
 
    public int countOccupiedNeighbors(int row, int col) {
        int count = 0;
        for (int[] d : DIRECTIONS) {
            int nr = row + d[0], nc = col + d[1];
            if (isValidPosition(nr, nc)) {
                Square sq = grid.get(key(nr, nc));
                if (sq != null && !sq.isEmpty()) count++;
            }
        }
        return count;
    }
 

    public void displayInConsole() {
        String sep = "   " + repeat("-------", SIZE) + "--";
        System.out.println(sep);
        System.out.println("   |   0  |   1  |   2  |   3  |   4  |   5  |   6  |   7  |   8  |");
        System.out.println(sep);
        for (int r = 0; r < SIZE; r++) {
            System.out.print(" " + r + " |");
            for (int c = 0; c < SIZE; c++) {
                Square sq = grid.get(key(r, c));
                if (sq != null && !sq.isEmpty()) {
                    Tile t   = sq.getTile();
                    String cl = t.getColor().toString().substring(0, 3).toUpperCase();
                    String sh = t.getShape().toString().substring(0, 2).toLowerCase();
                    System.out.printf("%s/%s|", cl, sh);
                } else {
                    SquareType type = (sq != null) ? sq.getType() : SquareType.NORMAL;
                    switch (type) {
                        case SUN:  System.out.print("  ☀️  |"); break;
                        case MOON: System.out.print("  🌜  |"); break;
                        default:   System.out.print("      |"); break;
                    }
                }
            }
            System.out.println();
            System.out.println("   " + repeat("-------", SIZE) + "--");
        }
    }

 
    private String repeat(String s, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) sb.append(s);
        return sb.toString();
    }

    @Override
    public String toString() {
        int occupied = 0;
        for (Square sq : grid.values()) {
            if (!sq.isEmpty()) occupied++;
        }
        return "Board(HashMap, " + grid.size() + " cases, " + occupied + " tuile(s) posée(s))";
    }
    */
}