package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AffectedOperator(
		@JsonProperty("tocCode") String tocCode,
		@JsonProperty("tocName") String tocName
) {}
