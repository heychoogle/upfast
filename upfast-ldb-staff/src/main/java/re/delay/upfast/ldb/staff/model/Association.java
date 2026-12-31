package re.delay.upfast.ldb.staff.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Association(
		@JsonProperty("category") String category,
		@JsonProperty("rid") String rid,
		@JsonProperty("uid") String uid,
		@JsonProperty("trainid") String headcode,
		@JsonProperty("rsid") String rsid,
		@JsonProperty("sdd") LocalDate sdd,
		@JsonProperty("origin") String origin,
		@JsonProperty("originCRS") String originCrs,
		@JsonProperty("originTiploc") String originTiploc,
		@JsonProperty("destination") String destination,
		@JsonProperty("destCRS") String destinationCrs,
		@JsonProperty("destTiploc") String destinationTiploc,
		@JsonProperty("isCancelled") boolean isCancelled
) {
}
