package re.delay.upfast.internal;

import java.util.Objects;
import java.util.regex.Pattern;

public final class UpfastValidation {
	private static final Pattern CRS_PATTERN = Pattern.compile("^[A-Z0-9]{3}$");
	private static final Pattern TOC_PATTERN = Pattern.compile("^[A-Z]{2}$");
	private static final Pattern TIPLOC_PATTERN = Pattern.compile("^[A-Z0-9]{4,7}$");
	private static final Pattern TRAIN_UID_PATTERN = Pattern.compile("^[A-Z][0-9]{5}$");

	private UpfastValidation() {}

	public static String requireCrs(String value, String field) {
		return requirePattern(value, CRS_PATTERN, field, "3 uppercase alphanumeric characters");
	}

	public static String requireToc(String value, String field) {
		return requirePattern(value, TOC_PATTERN, field, "2 uppercase letters");
	}

	public static String requireTiploc(String value, String field) {
		return requirePattern(value, TIPLOC_PATTERN, field, "4 to 7 uppercase alphanumeric characters");
	}

	public static String requireTrainUid(String value, String field) {
		return requirePattern(value, TRAIN_UID_PATTERN, field, "1 uppercase letter followed by 5 digits");
	}

	public static String requireNonBlank(String value, String field) {
		Objects.requireNonNull(value, field);
		if (value.isBlank()) {
			throw new IllegalArgumentException(field + " must not be blank");
		}
		return value;
	}

	private static String requirePattern(String value, Pattern pattern, String field, String description) {
		Objects.requireNonNull(value, field);
		if (!pattern.matcher(value).matches()) {
			throw new IllegalArgumentException(field + " must be " + description);
		}
		return value;
	}
}