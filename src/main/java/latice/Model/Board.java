package latice.Model;

import java.util.HashMap;
import java.util.Map;

public class Board{
 
    private final HashMap<String, Square> grid;
    private int SIZE = 9;
    private static final int[][] SUN_POSITIONS = {
        {0, 0}, {1, 1}, {2, 2},
        {0, 8}, {1, 7}, {2, 6},
        {8, 0}, {7, 1}, {6, 2},
        {6, 6}, {7, 7}, {8, 8},
        {0, 4}, {4, 0}, {8, 4},
        {4, 8}
    };
    	
 
    public Board() {
        grid = new HashMap<String, Square>();
        initBoard();
    }

    private void initBoard() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                grid.put(key(r, c), new Square(SquareType.NORMAL));
            }
        }
        for (int[] pos : SUN_POSITIONS) {
            grid.put(key(pos[0], pos[1]), new Square(SquareType.SUN));
        }
        grid.put(key(4, 4), new Square(SquareType.MOON));
    }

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

    public Map<String, Square> getGrid() {
        return java.util.Collections.unmodifiableMap(grid);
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
}