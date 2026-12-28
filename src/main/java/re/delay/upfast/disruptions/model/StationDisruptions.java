package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record StationDisruptions(
		@JsonProperty("crsCode") String crsCode,
		@JsonProperty("disruptions") List<Disruption> disruptions,
		@JsonProperty("stationAlerts") String stationAlerts
) {
}
