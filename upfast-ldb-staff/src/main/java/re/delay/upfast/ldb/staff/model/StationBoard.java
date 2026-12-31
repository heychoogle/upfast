package re.delay.upfast.ldb.staff.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record StationBoard(
		@JsonProperty("trainServices") List<ServiceItem> trainServices,
		@JsonProperty("busServices") List<ServiceItem> busServices,
		@JsonProperty("ferryServices") List<ServiceItem> ferryServices,
		@JsonProperty("qos") Double qos,
		@JsonProperty("isTruncated") boolean isTruncated,
		@JsonProperty("generatedAt") OffsetDateTime generatedAt,
		@JsonProperty("locationName") String locationName,
		@JsonProperty("crs") String crs,
		@JsonProperty("filterLocationName") String filterLocationName,
		@JsonProperty("filtercrs") String filterCrs,
		@JsonProperty("filterType") String filterType,
		@JsonProperty("stationManager") String stationManager,
		@JsonProperty("stationManagerCode") String stationManagerCode,
		@JsonProperty("nrccMessages") List<NrccMessage> nrccMessages,
		@JsonProperty("platformsAreHidden") boolean platformsAreHidden,
		@JsonProperty("servicesAreUnavailable") boolean servicesAreUnavailable
) {}
