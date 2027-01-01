package re.delay.upfast.ldb.staff.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Terminus(
		@JsonProperty("isOperationalEndPoint") boolean isOperationalEndPoint,
		@JsonProperty("locationName") String locationName,
		@JsonProperty("crs") String crs,
		@JsonProperty("tiploc") String tiploc,
		@JsonProperty("via") String via,
		@JsonProperty("futureChangeTo") String futureChangeTo
) {}