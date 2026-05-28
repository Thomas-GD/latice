package latice.Model;

import java.util.Objects;

public class Tile {
	private final Color color;
	private final Shape shape;
	
	public Tile(Color color, Shape shape) {
		this.color = color;
		this.shape = shape;
	}
	
	public Color getColor() {
		return color;
	}
	
	public Shape getShape() {
		return shape;
	}
	
	public boolean matches(Tile other) {
        if (other == null) return false;
        return this.color == other.color || this.shape == other.shape;
    }
	
	@Override
	public String toString() {
		return color.getCode() +" " + shape.getCode();
	}

	@Override
	public int hashCode() {
		return Objects.hash(color, shape);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Tile other = (Tile) obj;
		return color == other.color && shape == other.shape;
	}
	
}