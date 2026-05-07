package latice.application;

public class Tile {
	private final Color color;
	private final Shape shape;
	
	public Tile(Color color, Shape shape) {
		super();
		this.color = color;
		this.shape = shape;
	}
	
	public Color getColor() {
		return color;
	}
	
	public Shape getShape() {
		return shape;
	}
}