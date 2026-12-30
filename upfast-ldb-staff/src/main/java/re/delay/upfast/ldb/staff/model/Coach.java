package re.delay.upfast.ldb.staff.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Coach(
		@JsonProperty("coachClass") String coachClass,
		@JsonProperty("loading") CoachLoading loading,
		@JsonProperty("number") String number
) {

	@JsonIgnoreProperties(ignoreUnknown = true)
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public record CoachLoading(
			@JsonProperty("source") String source,
			@JsonProperty("sourceInstance") String sourceInstance,
			@JsonProperty("Value") int value
	) {}
}
