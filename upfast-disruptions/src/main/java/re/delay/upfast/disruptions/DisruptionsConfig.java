package re.delay.upfast.disruptions;

import java.net.URI;
import java.time.Duration;
import java.util.Objects;

public record DisruptionsConfig(String apiKey, URI baseUri, Duration timeout) {
	public DisruptionsConfig {
		Objects.requireNonNull(apiKey, "apiKey");
		if(apiKey.isBlank()) {
			throw new IllegalArgumentException("apiKey can not be blank");
		}
		baseUri = baseUri != null ? baseUri : URI.create("https://api1.raildata.org.uk/1010-disruptions-experience-api-12_1/");
		timeout = (timeout == null) ? Duration.ofSeconds(60) : timeout;
		if (!timeout.isPositive()) {
			throw new IllegalArgumentException("timeout must be a positive Duration");
		}
	}

	public DisruptionsConfig(String apiKey) {
		this(apiKey, null, null);
	}
}