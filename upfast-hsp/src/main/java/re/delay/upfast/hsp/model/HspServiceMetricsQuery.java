package re.delay.upfast.hsp.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;

public record HspServiceMetricsQuery(
        @JsonProperty("from_loc")
        String      fromCrs,

        @JsonProperty("to_loc")
        String      toCrs,

        @JsonProperty("from_time")
        @JsonFormat(pattern = "HHmm")
        LocalTime   fromTime,

        @JsonProperty("to_time")
        @JsonFormat(pattern = "HHmm")
        LocalTime   toTime,

        @JsonProperty("from_date")
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate   fromDate,

        @JsonProperty("to_date")
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDate   toDate,

        @JsonProperty("days")
        Day         day,

        @JsonProperty("tolerance")
        List<Integer> tolerances
) {

    public HspServiceMetricsQuery {
        Objects.requireNonNull(fromCrs);
        Objects.requireNonNull(toCrs);
        Objects.requireNonNull(fromTime);
        Objects.requireNonNull(toTime);
        Objects.requireNonNull(fromDate);
        Objects.requireNonNull(toDate);
        Objects.requireNonNull(day);
        tolerances = List.copyOf(tolerances);
    }

}
