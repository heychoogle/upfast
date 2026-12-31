package re.delay.upfast.ldb.staff.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ServiceItemWithDetails(
		@JsonProperty("previousLocations") List<ServiceItemLocation> previousLocations,
		@JsonProperty("subsequentLocations") List<ServiceItemLocation> subsequentLocations,
		@JsonProperty("formation") Formation formation,
		@JsonProperty("origin") List<Terminus> origin,
		@JsonProperty("destination") List<Terminus> destination,
		@JsonProperty("currentOrigins") List<Terminus> currentOrigin,
		@JsonProperty("currentDestinations") List<Terminus> currentDestination,
		@JsonProperty("cancelReason") ReasonCode cancelReason,
		@JsonProperty("delayReason") ReasonCode delayReason,
		@JsonProperty("uncertainty") Uncertainty uncertainty,
		@JsonProperty("diversion") Diversion diversion,
		@JsonProperty("category") String category,
		@JsonProperty("activities") String activities,
		@JsonProperty("length") int length,
		@JsonProperty("isReverseFormation") boolean isReverseFormation,
		@JsonProperty("detachFront") boolean detachFront,
		@JsonProperty("futureDelay") boolean futureDelay,
		@JsonProperty("futureCancellation") boolean futureCancellation,
		@JsonProperty("rid") String rid,
		@JsonProperty("uid") String uid,
		@JsonProperty("trainid") String headcode,
		@JsonProperty("rsid") String rsid,
		@JsonProperty("sdd") LocalDate sdd,
		@JsonProperty("operator") String operator,
		@JsonProperty("operatorCode") String operatorCode,
		@JsonProperty("isPassengerService") boolean isPassengerService,
		@JsonProperty("isCharter") boolean isCharter,
		@JsonProperty("isCancelled") boolean isCancelled,
		@JsonProperty("isCircularRoute") boolean isCircularRoute,
		@JsonProperty("filterLocationCancelled") boolean filterLocationCancelled,
		@JsonProperty("filterLocationOperational") boolean filterLocationOperational,
		@JsonProperty("isOperationalCall") boolean isOperationalCall,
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
		@JsonProperty("platform") String platform,
		@JsonProperty("platformIsHidden") boolean platformIsHidden,
		@JsonProperty("serviceIsSupressed") @JsonAlias("serviceIsSuppressed") boolean serviceIsSuppressed,// yes they really spell it "Supressed"
		@JsonProperty("adhocAlerts") List<String> adhocAlerts,
		@JsonProperty("affectedBy") String affectedBy
) {}
