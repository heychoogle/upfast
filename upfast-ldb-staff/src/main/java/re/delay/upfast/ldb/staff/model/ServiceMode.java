package re.delay.upfast.ldb.staff.model;

public enum ServiceMode {
	TRAIN("P"),
	BUS("B"),
	FERRY("S");

	private final String code;

	ServiceMode(String code) {
		this.code = code;
	}

	public String code() {
		return code;
	}
}