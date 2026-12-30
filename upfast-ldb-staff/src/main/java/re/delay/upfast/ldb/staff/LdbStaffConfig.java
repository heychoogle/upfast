package re.delay.upfast.ldb.staff;

import java.net.URI;
import java.time.Duration;
import java.util.Objects;
import java.util.stream.Stream;

public record LdbStaffConfig(
		EndpointConfig arrivalDepartureBoards,
		EndpointConfig arrivalBoard,
		EndpointConfig departureBoard,
		EndpointConfig fastestDeparturesBoard,
		EndpointConfig nextDeparturesBoard,
		Duration timeout
) {

	private static final URI DEFAULT_ARRIVAL_DEPARTURE_BOARDS_URI = URI.create(
			"https://api1.raildata.org.uk/1010-live-arrival-and-departure-boards---staff-version1_0/LDBSVWS/api/20220120/"
	);

	private static final URI DEFAULT_ARRIVAL_BOARD_URI = URI.create(
			"https://api1.raildata.org.uk/1010-live-arrival-board---staff-version1_0/LDBSVWS/api/20220120/"
	);

	private static final URI DEFAULT_DEPARTURE_BOARD_URI = URI.create(
			"https://api1.raildata.org.uk/1010-live-departure-board---staff-version1_0/LDBSVWS/api/20220120/"
	);

	private static final URI DEFAULT_FASTEST_DEPARTURES_BOARD_URI = URI.create(
			"https://api1.raildata.org.uk/1010-live-fastest-departures---staff-version1_2/LDBSVWS/api/20220120/"
	);

	private static final URI DEFAULT_NEXT_DEPARTURES_BOARD_URI = URI.create(
			"https://api1.raildata.org.uk/1010-live-next-departures-board---staff-version1_1/LDBSVWS/api/20220120/"
	);

	public LdbStaffConfig {
		timeout = (timeout == null) ? Duration.ofSeconds(60) : timeout;
		if (!timeout.isPositive()) {
			throw new IllegalArgumentException("timeout must be a positive Duration");
		}
		if (Stream.of(arrivalDepartureBoards, arrivalBoard, departureBoard, fastestDeparturesBoard, nextDeparturesBoard).noneMatch(Objects::nonNull)) {
			throw new IllegalArgumentException("At least one LDB staff subscription needs to be configured");
		}
	}

	public static Builder builder() {
		return new Builder();
	}

	public record EndpointConfig(String apiKey, URI baseUri) {
		public EndpointConfig {
			Objects.requireNonNull(apiKey, "apiKey");
			if (apiKey.isBlank()) {
				throw new IllegalArgumentException("apiKey cannot be blank");
			}
			Objects.requireNonNull(baseUri, "baseUri");
		}
	}

	public static final class Builder {
		private EndpointConfig arrivalDepartureBoards, arrivalBoard, departureBoard, fastestDeparturesBoard, nextDeparturesBoard;
		private Duration timeout;

		private Builder() {}

		public Builder arrivalDepartureBoardsApiKey(String apiKey) {
			return arrivalDepartureBoards(apiKey, DEFAULT_ARRIVAL_DEPARTURE_BOARDS_URI);
		}

		public Builder arrivalDepartureBoards(String apiKey, URI baseUri) {
			URI resolved = baseUri != null ? baseUri : DEFAULT_ARRIVAL_DEPARTURE_BOARDS_URI;
			this.arrivalDepartureBoards = new EndpointConfig(apiKey, resolved);
			return this;
		}

		public Builder arrivalBoardApiKey(String apiKey) {
			return arrivalBoard(apiKey, DEFAULT_ARRIVAL_BOARD_URI);
		}

		public Builder arrivalBoard(String apiKey, URI baseUri) {
			URI resolved = baseUri != null ? baseUri : DEFAULT_ARRIVAL_BOARD_URI;
			this.arrivalBoard = new EndpointConfig(apiKey, resolved);
			return this;
		}

		public Builder departureBoardApiKey(String apiKey) {
			return departureBoard(apiKey, DEFAULT_DEPARTURE_BOARD_URI);
		}

		public Builder departureBoard(String apiKey, URI baseUri) {
			URI resolved = baseUri != null ? baseUri : DEFAULT_DEPARTURE_BOARD_URI;
			this.departureBoard = new EndpointConfig(apiKey, resolved);
			return this;
		}

		public Builder fastestDeparturesBoardApiKey(String apiKey) {
			return fastestDeparturesBoard(apiKey, DEFAULT_FASTEST_DEPARTURES_BOARD_URI);
		}

		public Builder fastestDeparturesBoard(String apiKey, URI baseUri) {
			URI resolved = baseUri != null ? baseUri : DEFAULT_FASTEST_DEPARTURES_BOARD_URI;
			this.fastestDeparturesBoard = new EndpointConfig(apiKey, resolved);
			return this;
		}

		public Builder nextDeparturesBoardApiKey(String apiKey) {
			return nextDeparturesBoard(apiKey, DEFAULT_NEXT_DEPARTURES_BOARD_URI);
		}

		public Builder nextDeparturesBoard(String apiKey, URI baseUri) {
			URI resolved = baseUri != null ? baseUri : DEFAULT_NEXT_DEPARTURES_BOARD_URI;
			this.nextDeparturesBoard = new EndpointConfig(apiKey, resolved);
			return this;
		}

		public Builder timeout(Duration timeout) {
			this.timeout = timeout;
			return this;
		}

		public LdbStaffConfig build() {
			return new LdbStaffConfig(arrivalDepartureBoards, arrivalBoard, departureBoard, fastestDeparturesBoard, nextDeparturesBoard, timeout);
		}
	}

}
