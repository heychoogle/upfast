package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.net.URI;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record TocServiceIndicator(
		@JsonProperty("tocCode") String tocCode,
		@JsonProperty("tocName") String tocName,
		@JsonProperty("tocStatus") String tocStatus,
		@JsonProperty("tocStatusImage") String tocStatusImage,
		@JsonProperty("tocStatusDescription") String tocStatusDescription,
		@JsonProperty("tocServiceGroup") List<CurrentDisruption> currentDisruptions,
		@JsonProperty("tocTwitterAccount") String tocTwitterAccount,
		@JsonProperty("tocAdditionalInfo") String tocAdditionalInfo
) {

	@JsonIgnoreProperties(ignoreUnknown = true)
	public record CurrentDisruption(
			@JsonProperty("currentDisruption") String id,
			@JsonProperty("customDetail") String customDetail,
			@JsonProperty("customURL") URI customURL
	) {}

}
