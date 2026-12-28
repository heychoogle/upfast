package re.delay.upfast.hsp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record HspServiceMetricsResponse(
		@JsonProperty("header") Header header,
		@JsonProperty("Services") List<Service> services
) {
	@JsonIgnoreProperties(ignoreUnknown = true)
	public record Header(
			@JsonProperty("from_location") String fromLocation,
			@JsonProperty("to_location") String toLocation
	) {}

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record Service(
			@JsonProperty("serviceAttributesMetrics") ServiceAttributesMetrics serviceAttributesMetrics,
			@JsonProperty("Metrics") List<Metric> metrics
	) {}

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record ServiceAttributesMetrics(
			@JsonProperty("origin_location") String originLocation,
			@JsonProperty("destination_location") String destinationLocation,
			@JsonProperty("gbtt_ptd") String scheduledDeparture,
			@JsonProperty("gbtt_pta") String scheduledArrival,
			@JsonProperty("toc_code") String tocCode,
			@JsonProperty("matched_services") String matchedServices,
			@JsonProperty("rids") List<String> rids
	) {}

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record Metric(
			@JsonProperty("tolerance_value") String toleranceValue,
			@JsonProperty("num_not_tolerance") String numNotTolerance,
			@JsonProperty("num_tolerance") String numTolerance,
			@JsonProperty("percent_tolerance") String percentTolerance,
			@JsonProperty("global_tolerance") boolean globalTolerance
	) {}
}