package latice.Model;

public enum Color {
	NAVY("n"),
	MAGENTA("m"),
	RED("r"),
	GREEN("g"),
	TEAL("t"),
	YELLOW("y");
	
	private final String code;
	
	Color(String code) {
		this.code = code;
	}

	public String getCode() {
		return code;
	}
	
}
