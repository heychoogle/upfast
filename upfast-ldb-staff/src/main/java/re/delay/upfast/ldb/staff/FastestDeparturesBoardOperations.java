package re.delay.upfast.ldb.staff;

import com.fasterxml.jackson.core.type.TypeReference;
import re.delay.upfast.internal.UpfastHttpTransport;
import re.delay.upfast.ldb.staff.model.DepartureBoard;
import re.delay.upfast.ldb.staff.model.DepartureBoardWithDetails;
import re.delay.upfast.ldb.staff.model.DepartureOptions;

import java.util.Map;
import java.util.Objects;

class FastestDeparturesBoardOperations {

	private final UpfastHttpTransport transport;

	FastestDeparturesBoardOperations(UpfastHttpTransport transport) {
		this.transport = Objects.requireNonNull(transport);
	}

	DepartureBoard getByCrs(String crs, String filterList, String time, DepartureOptions options) {
		Map<String, String> params = options != null ? options.toQueryParams() : Map.of();
		return transport.getJson("GetFastestDepartures/" + crs + "/" + filterList + "/" + time, params, new TypeReference<>() {});
	}

	DepartureBoardWithDetails getWithDetails(String crs, String filterList, String time, DepartureOptions options) {
		Map<String, String> params = options != null ? options.toQueryParams() : Map.of();
		return transport.getJson("GetFastestDeparturesWithDetails/" + crs + "/" + filterList + "/" + time, params, new TypeReference<>() {});
	}

}
