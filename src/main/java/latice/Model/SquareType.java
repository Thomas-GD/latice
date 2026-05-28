package latice.Model;

public enum SquareType {
    NORMAL("normal"),
    SUN("sun"),
    MOON("moon");
    	
	private final String code;
	
	SquareType(String code) {
		this.code = code;
	}

	public String getCode() {
		return code;
	}
}

