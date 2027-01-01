package re.delay.upfast.ldb.staff;

import re.delay.upfast.internal.UpfastHttpTransport;
import re.delay.upfast.internal.UpfastJsonSerialiser;
import re.delay.upfast.internal.UpfastValidation;
import re.delay.upfast.ldb.staff.model.*;

import java.net.http.HttpClient;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class LdbStaffClient implements AutoCloseable {
	private final HttpClient http;
	private final boolean closeClient;
	private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss");

	private final ArrivalDepartureBoardOperations arrivalDepartureBoard;
	private final ArrivalBoardOperations arrivalBoard;
	private final DepartureBoardOperations departureBoard;
	private final FastestDeparturesBoardOperations fastestDeparturesBoard;
	private final NextDeparturesBoardOperations nextDeparturesBoard;

	public LdbStaffClient(LdbStaffConfig config) {
		this(Objects.requireNonNull(config, "config"), HttpClient.newHttpClient(), true);
	}

	public LdbStaffClient(LdbStaffConfig config, HttpClient http) {
		this(Objects.requireNonNull(config, "config"), Objects.requireNonNull(http, "http"), false);
	}

	LdbStaffClient(LdbStaffConfig config, HttpClient http, boolean closeClient) {
		this.http = http;
		this.closeClient = closeClient;

		UpfastJsonSerialiser serialiser = new UpfastJsonSerialiser();
		this.arrivalDepartureBoard =
				config.arrivalDepartureBoard() != null
						? new ArrivalDepartureBoardOperations(transportFor(config.arrivalDepartureBoard(), config.timeout(), serialiser))
						: null;

		this.arrivalBoard =
				config.arrivalBoard() != null
						? new ArrivalBoardOperations(transportFor(config.arrivalBoard(), config.timeout(), serialiser))
						: null;

		this.departureBoard =
				config.departureBoard() != null
						? new DepartureBoardOperations(transportFor(config.departureBoard(), config.timeout(), serialiser))
						: null;

		this.fastestDeparturesBoard =
				config.fastestDeparturesBoard() != null
						? new FastestDeparturesBoardOperations(transportFor(config.fastestDeparturesBoard(), config.timeout(), serialiser))
						: null;

		this.nextDeparturesBoard =
				config.nextDeparturesBoard() != null
						? new NextDeparturesBoardOperations(transportFor(config.nextDeparturesBoard(), config.timeout(), serialiser))
						: null;

	}

	public StationBoard getDepartureBoardByCrs(String crs, LocalDateTime time) {
		return getDepartureBoardByCrs(crs, time, BoardOptions.empty());
	}

	public StationBoard getDepartureBoardByCrs(String crs, LocalDateTime time, BoardOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(departureBoard, "Departure Board").getByCrs(UpfastValidation.requireCrs(crs, "crs"), time.format(FORMATTER), options);
	}

	public StationBoard getDepartureBoardByTiploc(String tiploc, LocalDateTime time) {
		return getDepartureBoardByTiploc(tiploc, time, BoardOptions.empty());
	}

	public StationBoard getDepartureBoardByTiploc(String tiploc, LocalDateTime time, BoardOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(departureBoard, "Departure Board").getByTiploc(UpfastValidation.requireTiploc(tiploc, "tiploc"), time.format(FORMATTER), options);
	}

	public StationBoardWithDetails getDepartureBoardWithDetails(String crs, LocalDateTime time) {
		return getDepartureBoardWithDetails(crs, time, BoardOptions.empty());
	}

	public StationBoardWithDetails getDepartureBoardWithDetails(String crs, LocalDateTime time, BoardOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(departureBoard, "Departure Board").getWithDetails(UpfastValidation.requireCrs(crs, "crs"), time.format(FORMATTER), options);
	}

	public StationBoard getArrivalBoardByCrs(String crs, LocalDateTime time) {
		return getArrivalBoardByCrs(crs, time, BoardOptions.empty());
	}

	public StationBoard getArrivalBoardByCrs(String crs, LocalDateTime time, BoardOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(arrivalBoard, "Arrival Board").getByCrs(UpfastValidation.requireCrs(crs, "crs"), time.format(FORMATTER), options);
	}

	public StationBoard getArrivalBoardByTiploc(String tiploc, LocalDateTime time) {
		return getArrivalBoardByTiploc(tiploc, time, BoardOptions.empty());
	}

	public StationBoard getArrivalBoardByTiploc(String tiploc, LocalDateTime time, BoardOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(arrivalBoard, "Arrival Board").getByTiploc(UpfastValidation.requireTiploc(tiploc, "tiploc"), time.format(FORMATTER), options);
	}

	public StationBoardWithDetails getArrivalBoardWithDetails(String crs, LocalDateTime time) {
		return getArrivalBoardWithDetails(crs, time, BoardOptions.empty());
	}

	public StationBoardWithDetails getArrivalBoardWithDetails(String crs, LocalDateTime time, BoardOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(arrivalBoard, "Arrival Board").getWithDetails(UpfastValidation.requireCrs(crs, "crs"), time.format(FORMATTER), options);
	}

	public StationBoard getArrivalDepartureBoardByCrs(String crs, LocalDateTime time) {
		return getArrivalDepartureBoardByCrs(crs, time, BoardOptions.empty());
	}

	public StationBoard getArrivalDepartureBoardByCrs(String crs, LocalDateTime time, BoardOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(arrivalDepartureBoard, "Arrival & Departure Board").getByCrs(UpfastValidation.requireCrs(crs, "crs"), time.format(FORMATTER), options);
	}

	public StationBoard getArrivalDepartureBoardByTiploc(String tiploc, LocalDateTime time) {
		return getArrivalDepartureBoardByTiploc(tiploc, time, BoardOptions.empty());
	}

	public StationBoard getArrivalDepartureBoardByTiploc(String tiploc, LocalDateTime time, BoardOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(arrivalDepartureBoard, "Arrival & Departure Board").getByTiploc(UpfastValidation.requireTiploc(tiploc, "tiploc"), time.format(FORMATTER), options);
	}

	public StationBoardWithDetails getArrivalDepartureBoardWithDetails(String crs, LocalDateTime time) {
		return getArrivalDepartureBoardWithDetails(crs, time, BoardOptions.empty());
	}

	public StationBoardWithDetails getArrivalDepartureBoardWithDetails(String crs, LocalDateTime time, BoardOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(arrivalDepartureBoard, "Arrival & Departure Board").getWithDetails(UpfastValidation.requireCrs(crs, "crs"), time.format(FORMATTER), options);
	}

	public DepartureBoard getNextDeparturesByCrs(String crs, List<String> filterList, LocalDateTime time) {
		return getNextDeparturesByCrs(crs, filterList, time, DepartureOptions.empty());
	}

	public DepartureBoard getNextDeparturesByCrs(String crs, List<String> filterList, LocalDateTime time, DepartureOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(nextDeparturesBoard, "Next Departures Board").getByCrs(UpfastValidation.requireCrs(crs, "crs"), requireCrsList(filterList, "filterList"), time.format(FORMATTER), options);
	}

	public DepartureBoardWithDetails getNextDeparturesWithDetails(String crs, List<String> filterList, LocalDateTime time) {
		return getNextDeparturesWithDetails(crs, filterList, time, DepartureOptions.empty());
	}

	// NextDeparturesWithDetails doesn't actually provide any extra details (e.g. previous/subsequent locations)
	// the schema says it's meant to, so it's typed as if it does and will work in future with no changes
	public DepartureBoardWithDetails getNextDeparturesWithDetails(String crs, List<String> filterList, LocalDateTime time, DepartureOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(nextDeparturesBoard, "Next Departures Board").getWithDetails(UpfastValidation.requireCrs(crs, "crs"), requireCrsList(filterList, "filterList"), time.format(FORMATTER), options);
	}

	public DepartureBoard getFastestDeparturesByCrs(String crs, List<String> filterList, LocalDateTime time) {
		return getFastestDeparturesByCrs(crs, filterList, time, DepartureOptions.empty());
	}

	public DepartureBoard getFastestDeparturesByCrs(String crs, List<String> filterList, LocalDateTime time, DepartureOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(fastestDeparturesBoard, "Fastest Departures Board").getByCrs(UpfastValidation.requireCrs(crs, "crs"), requireCrsList(filterList, "filterList"), time.format(FORMATTER), options);
	}

	public DepartureBoardWithDetails getFastestDeparturesWithDetails(String crs, List<String> filterList, LocalDateTime time) {
		return getFastestDeparturesWithDetails(crs, filterList, time, DepartureOptions.empty());
	}

	// FastestDeparturesWithDetails doesn't actually provide any extra details (e.g. previous/subsequent locations)
	// the schema says it's meant to, so it's typed as if it does and will work in future with no changes
	public DepartureBoardWithDetails getFastestDeparturesWithDetails(String crs, List<String> filterList, LocalDateTime time, DepartureOptions options) {
		Objects.requireNonNull(time, "time");
		return requireConfigured(fastestDeparturesBoard, "Fastest Departures Board").getWithDetails(UpfastValidation.requireCrs(crs, "crs"), requireCrsList(filterList, "filterList"), time.format(FORMATTER), options);
	}

	private UpfastHttpTransport transportFor(LdbStaffConfig.EndpointConfig endpoint, Duration timeout, UpfastJsonSerialiser serialiser) {
		return new UpfastHttpTransport(http, serialiser, endpoint.baseUri(), endpoint.apiKey(), timeout, false);
	}

	private <T> T requireConfigured(T operations, String name) {
		if (operations == null) {
			throw new IllegalStateException(name + " is not configured in LdbStaffConfig");
		}
		return operations;
	}


	private static String requireCrsList(List<String> filterList, String field) {
		Objects.requireNonNull(filterList, field);
		if (filterList.isEmpty()) {
			throw new IllegalArgumentException(field + " must not be empty");
		}
		return filterList.stream()
				.map(crs -> UpfastValidation.requireCrs(crs, field))
				.collect(Collectors.joining(","));
	}

	@Override
	public void close() {
		if (closeClient) {
			http.close();
		}
	}

}
