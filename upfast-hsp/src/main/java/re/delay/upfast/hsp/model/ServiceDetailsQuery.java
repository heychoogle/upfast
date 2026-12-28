package re.delay.upfast.hsp.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public record ServiceDetailsQuery(
        @JsonProperty("rid")
        String      rid
) {

    public ServiceDetailsQuery {
        Objects.requireNonNull(rid);
        if(rid.isBlank()) {
            throw new IllegalArgumentException("rid must contain a valid RID");
        }
    }

}
