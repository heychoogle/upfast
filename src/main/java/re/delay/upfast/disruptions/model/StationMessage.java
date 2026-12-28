package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

@JsonIgnoreProperties(ignoreUnknown = true)
public record StationMessage(
		@JsonProperty("category") String category,
		@JsonProperty("severity") String severity,
		@JsonProperty("summary") String summary,
		@JsonProperty("description") String description,
		@JsonProperty("creationTime") OffsetDateTime creationTime
) implements Disruption {
}
