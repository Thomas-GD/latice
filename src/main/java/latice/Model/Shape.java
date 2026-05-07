package latice.Model;

public enum Shape {
	FEATHER("feather"),
	BIRD("bird"),
	TURTLE("turtle"),
	FLOWER("flower"),
	GECKO("gecko"),
	DOLPHIN("dolphin");

	private final String code;
	
	Shape(String code) {
		this.code = code;
	}
	
	public String getCode() {
		return code;
	}
	

	
}
