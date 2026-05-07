package latice.Model;

public enum Color {
	NAVY("navy"),
	MAGENTA("magenta"),
	RED("red"),
	GREEN("green"),
	TEAL("teal"),
	ORANGE("orange");
	
	private final String code;
	
	Color(String code) {
		this.code = code;
	}

	public String getCode() {
		return code;
	}
	
}
