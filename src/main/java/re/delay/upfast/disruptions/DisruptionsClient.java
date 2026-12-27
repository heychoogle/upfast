package re.delay.upfast.disruptions;

import com.fasterxml.jackson.core.type.TypeReference;
import re.delay.upfast.disruptions.model.StationDisruptions;
import re.delay.upfast.internal.UpfastHttpTransport;
import re.delay.upfast.internal.UpfastJsonSerialiser;

import java.net.http.HttpClient;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class DisruptionsClient implements AutoCloseable {
	private final UpfastHttpTransport transport;

	public DisruptionsClient(DisruptionsConfig config) {
		this(Objects.requireNonNull(config), HttpClient.newHttpClient(), true);
	}

	public DisruptionsClient(DisruptionsConfig config, HttpClient http) {
		this(Objects.requireNonNull(config), Objects.requireNonNull(http), false);
	}

	DisruptionsClient(DisruptionsConfig config, HttpClient http, boolean closeClient) {
		this.transport = new UpfastHttpTransport(
				http,
				new UpfastJsonSerialiser(),
				config.baseUri(),
				config.apiKey(),
				config.timeout(),
				closeClient
		);
	}

	@Override
	public void close() {
		transport.close();
	}

	public List<StationDisruptions> getStationDisruptions(List<String> crsCodes) {
		Objects.requireNonNull(crsCodes, "crsCodes");
		if(crsCodes.isEmpty() || crsCodes.size() > 10) {
		    throw new IllegalArgumentException("crsCodes must have between 1 and 10 CRS codes");
		}
		return transport.getJson("/stations/disruptions", Map.of("crsCode", (String.join(",", crsCodes))), new TypeReference<List<StationDisruptions>>() {});
	}

}

