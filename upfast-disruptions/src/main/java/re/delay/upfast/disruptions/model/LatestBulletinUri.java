package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.net.URI;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LatestBulletinUri(
		@JsonProperty("bulletinURL") URI uri
) {
}
