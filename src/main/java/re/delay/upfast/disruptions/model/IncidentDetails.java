package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record IncidentDetails(
		@JsonProperty("id") String id,
		@JsonProperty("version") String version,
		@JsonProperty("participantReference") String participantReference,
		@JsonProperty("summary") String summary,
		@JsonProperty("description") String description,
		@JsonProperty("status") String status,
		@JsonProperty("severity") String severity,
		@JsonProperty("category") String category,
		@JsonProperty("isAlert") boolean isAlert,
		@JsonProperty("isPlanned") boolean isPlanned,
		@JsonProperty("speakableText") String speakableText,
		@JsonProperty("twitterHashing") String twitterHashing,
		@JsonProperty("affectedOperators") List<AffectedOperator> affectedOperators,
		@JsonProperty("affectedRoutes") List<AffectedRoute> affectedRoutes,
		@JsonProperty("startDateTime") OffsetDateTime startDateTime,
		@JsonProperty("expiryDateTime") OffsetDateTime expiryDateTime,
		@JsonProperty("createdDateTime") OffsetDateTime createdDateTime,
		@JsonProperty("lastModifiedDateTime") OffsetDateTime lastModifiedDateTime,
		@JsonProperty("lastChangedBy") String lastChangedBy,
		@JsonProperty("disruptionLinks") List<DisruptionLink> disruptionLinks,
		@JsonProperty("affectedStation") AffectedStation affectedStation
) {

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record AffectedStation(
			@JsonProperty("crsCode") String crsCode,
			@JsonProperty("stationName") String stationName
	) {}
}
