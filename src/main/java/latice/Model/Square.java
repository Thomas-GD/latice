package latice.Model;

public class Square {
	 
    private final SquareType type;
    private Tile tile;
    private Integer x;
    private Integer y;
 
    public Square(SquareType type) {
        this.type = type;
        this.tile = null;
    }
 
    public SquareType getType() {
        return type;
    }
 
    public Tile getTile() {
        return tile;
    }
 
    public boolean isEmpty() {
        return tile == null;
    }
 
    public void setTile(Tile tile) {
        this.tile = tile;
    }
 
    public void removeTile() {
        this.tile = null;
    }
 
    @Override
    public String toString() {
        if (tile != null) {
            return tile.toString();
        }
        switch (type) {
            case SUN:  return "[ SUN ]";
            case MOON: return "[MOON ]";
            default:   return "[     ]";
        }
    }
}
