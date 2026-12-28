package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record StationMessages(
		@JsonProperty("crsCode") String crsCode,
		@JsonProperty("creationTime") OffsetDateTime creationTime, // stationMessages endpoint gives a creationTime here and not in every stationMessage
		@JsonProperty("stationDisruptions") List<SourcedStationMessage> messages
) {

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record SourcedStationMessage(
			@JsonProperty("source") String source, // source is only given via stationMessages endpoint
			@JsonProperty("category") String category,
			@JsonProperty("severity") String severity,
			@JsonProperty("summary") String summary,
			@JsonProperty("description") String description
	) {}

}
