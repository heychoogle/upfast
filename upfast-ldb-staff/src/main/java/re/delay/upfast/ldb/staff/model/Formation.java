package re.delay.upfast.ldb.staff.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Formation(
		@JsonProperty("serviceLoading") ServiceLoading serviceLoading,
		@JsonProperty("coaches") List<Coach> coaches,
		@JsonProperty("source") String source,
		@JsonProperty("sourceInstance") String sourceInstance
) {
	@JsonIgnoreProperties(ignoreUnknown = true)
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public record ServiceLoading(
			@JsonProperty("loadingPercentage") LoadingPercentage loadingPercentage
	) {
		@JsonIgnoreProperties(ignoreUnknown = true)
		@JsonInclude(JsonInclude.Include.NON_NULL)
		public record LoadingPercentage(
				@JsonProperty("type") String type,
				@JsonProperty("Value") int value
		) {}
	}

}
