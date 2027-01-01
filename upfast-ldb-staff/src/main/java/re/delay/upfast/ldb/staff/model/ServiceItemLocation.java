package re.delay.upfast.ldb.staff.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ServiceItemLocation(
		@JsonProperty("locationName") String locationName,
		@JsonProperty("tiploc") String tiploc,
		@JsonProperty("crs") String crs,
		@JsonProperty("isOperational") boolean isOperational,
		@JsonProperty("isPass") boolean isPass,
		@JsonProperty("isCancelled") boolean isCancelled,
		@JsonProperty("platform") String platform,
		@JsonProperty("platformIsHidden") boolean platformIsHidden,
		@JsonProperty("serviceIsSupressed") @JsonAlias("serviceIsSuppressed") boolean serviceIsSuppressed,
		@JsonProperty("sta") LocalDateTime scheduledArrival,
		@JsonProperty("ata") LocalDateTime actualArrival,
		@JsonProperty("eta") LocalDateTime estimatedArrival,
		@JsonProperty("arrivalType") String arrivalType,
		@JsonProperty("arrivalSource") String arrivalSource,
		@JsonProperty("arrivalSourceInstance") String arrivalSourceInstance,
		@JsonProperty("std") LocalDateTime scheduledDeparture,
		@JsonProperty("atd") LocalDateTime actualDeparture,
		@JsonProperty("etd") LocalDateTime estimatedDeparture,
		@JsonProperty("departureType") String departureType,
		@JsonProperty("departureSource") String departureSource,
		@JsonProperty("departureSourceInstance") String departureSourceInstance,
		@JsonProperty("lateness") String lateness,
		@JsonProperty("cancelReason") ReasonCode cancelReason,
		@JsonProperty("delayReason") ReasonCode delayReason,
		@JsonProperty("adhocAlerts") List<String> adhocAlerts,
		@JsonProperty("associations") List<Association> associations
) {
}
