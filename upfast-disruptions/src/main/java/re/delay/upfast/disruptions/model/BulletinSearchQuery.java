package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.regex.Pattern;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record BulletinSearchQuery(
		@JsonProperty("isDisruption") Boolean isDisruption,
		@JsonProperty("isAlert") Boolean isAlert,
		@JsonProperty("isCleared") Boolean isCleared,
		@JsonProperty("hasContextValue") Boolean hasContextValue,

		@JsonProperty("effectiveAt") OffsetDateTime effectiveAt,

		@JsonProperty("category") String category,
		@JsonProperty("severity") String severity,
		@JsonProperty("speakableText") String speakableText,

		@JsonProperty("mode") List<String> mode,
		@JsonProperty("trainId") List<String> trainIds,
		@JsonProperty("stationCrs") List<String> crsCodes,
		@JsonProperty("stationTiploc") List<String> stationTiplocs,
		@JsonProperty("serviceProviderCode") List<String> tocCodes,
		@JsonProperty("serviceProviderName") List<String> tocNames,
		@JsonProperty("lineOfRoute") List<String> lineOfRoute
		) {

	private static final Pattern TRAIN_ID_PATTERN = Pattern.compile("^[A-Z][0-9]{5}$");
	private static final Pattern CRS_PATTERN = Pattern.compile("^[A-Z0-9]{3}$");
	private static final Pattern TIPLOC_PATTERN = Pattern.compile("^[A-Z0-9]{4,7}$");
	private static final Pattern TOC_PATTERN = Pattern.compile("^[A-Z]{2}$");

	public BulletinSearchQuery {
		validateStringMaxLength(category, 256, "category");
		validateStringMaxLength(severity, 255, "severity");
		validateStringMaxLength(speakableText, 256, "speakableText");


		mode = normaliseStringList(mode, 4, 255, "mode");
		trainIds = normaliseStringListWithPattern(trainIds, 10, TRAIN_ID_PATTERN, "trainIds");
		crsCodes = normaliseStringListWithPattern(crsCodes, 10, CRS_PATTERN, "crsCodes");
		stationTiplocs = normaliseStringListWithPattern(stationTiplocs, 10, TIPLOC_PATTERN, "stationTiplocs");
		tocCodes = normaliseStringListWithPattern(tocCodes, 10, TOC_PATTERN, "tocCodes");
		tocNames = normaliseStringList(tocNames, 10, 255, "tocNames");
		lineOfRoute = normaliseStringList(lineOfRoute, 10, 255, "lineOfRoute");
	}

	private static void validateStringMaxLength(String str, int maxLength, String field) {
		if (str != null && str.length() > maxLength) {
			throw new IllegalArgumentException(field + " must be a maximum of " + maxLength + " characters");
		}
	}

	private static List<String> normaliseStringList(List<String> list, int maxItems, int maxItemLength, String field) {
		if (list == null || list.isEmpty()) {
			return null;
		}
		if (list.size() > maxItems) {
			throw new IllegalArgumentException(field + " must contain at most " + maxItems + " items");
		}
		for (String item : list) {
			if (item == null || item.length() > maxItemLength) {
				throw new IllegalArgumentException("Items in " + field + " must be non-null and a maximum of " + maxItemLength + " characters");
			}
		}
		return List.copyOf(list);
	}

	private static List<String> normaliseStringListWithPattern(List<String> list, int maxItems, Pattern pattern, String field) {
		if (list == null || list.isEmpty()) {
			return null;
		}
		if (list.size() > maxItems) {
			throw new IllegalArgumentException(field + " must contain at most " + maxItems + " items");
		}
		for (String item : list) {
			if (item == null || !pattern.matcher(item).matches()) {
				throw new IllegalArgumentException(field + " item: '" + item + "' does not match required pattern " + pattern.pattern());
			}
		}
		return List.copyOf(list);
	}

	public static BulletinSearchQuery empty() {
		return builder().build();
	}

	public static Builder builder() {
		return new Builder();
	}

	public static final class Builder {
		private Boolean isDisruption;
		private Boolean isAlert;
		private Boolean isCleared;
		private Boolean hasContextValue;
		private OffsetDateTime effectiveAt;
		private String category;
		private String severity;
		private String speakableText;
		private List<String> mode;
		private List<String> trainIds;
		private List<String> crsCodes;
		private List<String> stationTiplocs;
		private List<String> tocCodes;
		private List<String> tocNames;
		private List<String> lineOfRoute;

		private Builder() {}

		public Builder isDisruption(Boolean isDisruption) {
			this.isDisruption = isDisruption;
			return this;
		}

		public Builder isAlert(Boolean isAlert) {
			this.isAlert = isAlert;
			return this;
		}

		public Builder isCleared(Boolean isCleared) {
			this.isCleared = isCleared;
			return this;
		}

		public Builder hasContextValue(Boolean hasContextValue) {
			this.hasContextValue = hasContextValue;
			return this;
		}

		public Builder effectiveAt(OffsetDateTime effectiveAt) {
			this.effectiveAt = effectiveAt;
			return this;
		}

		public Builder category(String category) {
			this.category = category;
			return this;
		}

		public Builder severity(String severity) {
			this.severity = severity;
			return this;
		}

		public Builder speakableText(String speakableText) {
			this.speakableText = speakableText;
			return this;
		}

		public Builder mode(List<String> mode) {
			this.mode = mode;
			return this;
		}

		public Builder trainIds(List<String> trainIds) {
			this.trainIds = trainIds;
			return this;
		}

		public Builder crsCodes(List<String> crsCodes) {
			this.crsCodes = crsCodes;
			return this;
		}

		public Builder stationTiplocs(List<String> stationTiplocs) {
			this.stationTiplocs = stationTiplocs;
			return this;
		}

		public Builder tocCodes(List<String> tocCodes) {
			this.tocCodes = tocCodes;
			return this;
		}

		public Builder tocNames(List<String> tocNames) {
			this.tocNames = tocNames;
			return this;
		}

		public Builder lineOfRoute(List<String> lineOfRoute) {
			this.lineOfRoute = lineOfRoute;
			return this;
		}

		public BulletinSearchQuery build() {
			return new BulletinSearchQuery(isDisruption, isAlert, isCleared, hasContextValue, effectiveAt, category, severity, speakableText, mode, trainIds, crsCodes, stationTiplocs, tocCodes, tocNames, lineOfRoute);
		}
	}
}


