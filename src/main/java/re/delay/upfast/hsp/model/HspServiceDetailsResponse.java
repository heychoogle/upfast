package re.delay.upfast.hsp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record HspServiceDetailsResponse(
		@JsonProperty("serviceAttributesDetails") ServiceAttributesDetails serviceAttributesDetails
) {
	@JsonIgnoreProperties(ignoreUnknown = true)
	public record ServiceAttributesDetails(
			@JsonProperty("date_of_service") String dateOfService,
			@JsonProperty("toc_code") String tocCode,
			@JsonProperty("rid") String rid,
			@JsonProperty("locations") List<Location> locations
	) {}

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record Location(
			@JsonProperty("location") String locationCrs,
			@JsonProperty("gbtt_ptd") String scheduledDeparture,
			@JsonProperty("gbtt_pta") String scheduledArrival,
			@JsonProperty("actual_td") String actualDeparture,
			@JsonProperty("actual_ta") String actualArrival,
			@JsonProperty("late_canc_reason") String lateCancReason
	) {}
}