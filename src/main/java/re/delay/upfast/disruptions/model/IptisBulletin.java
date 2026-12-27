package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record IptisBulletin(
		@JsonProperty("source") String source,
		@JsonProperty("isServiceDisruption") boolean isServiceDisruption,
		@JsonProperty("isAlert") boolean isAlert,
		@JsonProperty("isCleared") boolean isCleared,
		@JsonProperty("id") String id,
		@JsonProperty("description") String description,
		@JsonProperty("startDateTime") LocalDateTime startDateTime, // the only two fields not to give an offset, weirdly
		@JsonProperty("expiryDateTime") LocalDateTime expiryDateTime,
		@JsonProperty("displayStartDateTime") LocalTime displayStartDateTime,
		@JsonProperty("displayEndDateTime") LocalTime displayEndDateTime,
		@JsonProperty("category") String category,
		@JsonProperty("severity") String severity,
		@JsonProperty("affectedStation") List<AffectedStation> affectedStation,
		@JsonProperty("affectedOperators") List<AffectedOperator> affectedOperators,
		@JsonProperty("transportModes") List<String> transportModes

) implements Disruption {

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record AffectedStation(
			@JsonProperty("stationName") String stationName,
			@JsonProperty("crsCode") String crsCode,
			@JsonProperty("tiploc") String tiploc,
			@JsonProperty("type") String type,
			@JsonProperty("action") String action
	) {}

}
