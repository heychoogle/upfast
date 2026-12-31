package re.delay.upfast.ldb.staff.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Diversion(
		@JsonProperty("reason") ReasonCode reason,
		@JsonProperty("divertedVia") DivertedVia divertedVia,
		@JsonProperty("between") Between between,
		@JsonProperty("rerouteDelay") Integer rerouteDelay
) {
	@JsonIgnoreProperties(ignoreUnknown = true)
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public record DivertedVia(
		@JsonProperty("tiploc") String tiploc,
		@JsonProperty("Value") String value
	) {}

	@JsonIgnoreProperties(ignoreUnknown = true)
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public record Between(
		@JsonProperty("start") String start,
		@JsonProperty("end") String end
	) {}
}
