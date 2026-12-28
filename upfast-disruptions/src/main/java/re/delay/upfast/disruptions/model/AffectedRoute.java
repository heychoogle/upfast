package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AffectedRoute(
		@JsonProperty("routeDetails") String routeDetails
) {}