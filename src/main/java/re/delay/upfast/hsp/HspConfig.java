package re.delay.upfast.hsp;

import java.net.URI;
import java.time.Duration;
import java.util.Objects;

public record HspConfig(String apiKey, URI baseUri, Duration timeout) {
	public HspConfig {
		Objects.requireNonNull(apiKey, "apiKey");
		baseUri = baseUri != null ? baseUri : URI.create("https://api1.raildata.org.uk/1010-historical-service-performance-_hsp_1_1/");
		timeout = (timeout == null) ? Duration.ofSeconds(60) : timeout;
		if (!timeout.isPositive()) {
			throw new IllegalArgumentException("timeout must be a positive Duration");
		}
	}
}
