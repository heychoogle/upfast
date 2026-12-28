package re.delay.upfast.exception;

public class UpfastException extends RuntimeException {
    private final int statusCode;
	private final String body;

	public UpfastException(int statusCode, String body, String message) {
		super(message);
		this.statusCode = statusCode;
		this.body = body;
	}

	public UpfastException(int statusCode, String body, String message, Throwable cause) {
		super(message, cause);
		this.statusCode = statusCode;
		this.body = body;
	}

	public int statusCode() {
		return statusCode;
	}

	public String body() {
		return body;
	}

}
