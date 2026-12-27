package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record IncidentSearchQuery(
		@JsonProperty("startDate") @JsonFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
		@JsonProperty("endDate") @JsonFormat(pattern = "yyyy-MM-dd") LocalDate endDate,
		@JsonProperty("isPlanned") Boolean isPlanned, // optional
		@JsonProperty("tocCodes") List<String> tocCodes // optional
		) {

	public IncidentSearchQuery(LocalDate startDate, LocalDate endDate) {
		this(startDate, endDate, null, null);
	}

	public IncidentSearchQuery {
		Objects.requireNonNull(startDate, "startDate");
		Objects.requireNonNull(endDate, "endDate");
		// not currently checking if start date is today or later (which it must be) because.... fucking timezones
		if (endDate.isBefore(startDate)) {
			throw new IllegalArgumentException("End date for IncidentSearchQuery must not be before start date");
		}
		tocCodes = (tocCodes == null || tocCodes.isEmpty()) ? null : List.copyOf(tocCodes);
	}

}


