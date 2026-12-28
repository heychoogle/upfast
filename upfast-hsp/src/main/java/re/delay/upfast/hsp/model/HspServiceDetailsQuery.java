package re.delay.upfast.hsp.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public record HspServiceDetailsQuery(
        @JsonProperty("rid")
        String      rid
) {

    public HspServiceDetailsQuery {
        Objects.requireNonNull(rid);
    }

}
