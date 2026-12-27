package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.net.URI;
import java.time.OffsetDateTime;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Incident(
		@JsonProperty("id") String id,
		@JsonProperty("version") String version,
		@JsonProperty("summary") String summary,
		@JsonProperty("description") String description,
		@JsonProperty("status") String status,
		@JsonProperty("isAlert") boolean isAlert,
		@JsonProperty("isPlanned") boolean isPlanned,
		@JsonProperty("affectedOperators") List<AffectedOperator> affectedOperators,
		@JsonProperty("affectedRoutes") List<AffectedRoute> affectedRoutes,
		@JsonProperty("startDateTime") OffsetDateTime startDateTime,
		@JsonProperty("expiryDateTime") OffsetDateTime expiryDateTime,
		@JsonProperty("createdDateTime") OffsetDateTime createdDateTime,
		@JsonProperty("lastModifiedDateTime") OffsetDateTime lastModifiedDateTime,
		@JsonProperty("lastChangedBy") String lastChangedBy,
		@JsonProperty("disruptionLinks") List<DisruptionLink> disruptionLinks

) implements Disruption {

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record AffectedRoute(
			@JsonProperty("routeDetails") String routeDetails
	) {}

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record DisruptionLink(
			@JsonProperty("label") String label,
			@JsonProperty("uri") URI uri
	) {}
}
