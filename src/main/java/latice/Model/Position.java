package latice.Model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Position {
	private final Integer x;
	private final Integer y;
	
	public Position(Integer x, Integer y) {
		this.x = x;
		this.y = y;
	}
	
	public Integer getX() {
		return this.x;
	}
	
	public Integer getY() {
		return this.y;
	}
	
	public boolean isValid() {
		return (0 <= x && x < Board.SIZE && 0 <= y && y < Board.SIZE);
	}
	
	public Position getPosTop() {
		Position pos = new Position(this.x, this.y-1);
		if (pos.isValid()) {
			return pos;
		} else {
			throw new IllegalArgumentException("Immpossible de recuperer une position en dehors du plateau");
		}
	}
	
	public Position getPosBottom() {
		Position pos = new Position(this.x, this.y+1);
		if (pos.isValid()) {
			return pos;
		} else {
			throw new IllegalArgumentException("Immpossible de recuperer une position en dehors du plateau");
		}
	}
	
	public Position getPosLeft() {
		Position pos = new Position(this.x-1, this.y);
		if (pos.isValid()) {
			return pos;
		} else {
			throw new IllegalArgumentException("Immpossible de recuperer une position en dehors du plateau");
		}
	}
	
	public Position getPosRight() {
		Position pos = new Position(this.x+1, this.y);
		if (pos.isValid()) {
			return pos;
		} else {
			throw new IllegalArgumentException("Immpossible de recuperer une position en dehors du plateau");
		}
	}
	
	public List<Position> getNeighbours() {
		Position top = getPosTop();
		Position bottom = getPosBottom();
		Position left = getPosLeft();
		Position right = getPosRight();
		return new ArrayList<>(Arrays.asList(top, right, bottom, left));
	}

	@Override
	public int hashCode() {
		return Objects.hash(x, y);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Position other = (Position) obj;
		return Objects.equals(x, other.x) && Objects.equals(y, other.y);
	}
	
}
