package re.delay.upfast.ldb.staff;

import com.fasterxml.jackson.core.type.TypeReference;
import re.delay.upfast.internal.UpfastHttpTransport;
import re.delay.upfast.ldb.staff.model.BoardOptions;
import re.delay.upfast.ldb.staff.model.StationBoard;
import re.delay.upfast.ldb.staff.model.StationBoardWithDetails;

import java.util.Map;
import java.util.Objects;

class ArrivalDepartureBoardOperations {

	private final UpfastHttpTransport transport;

	ArrivalDepartureBoardOperations(UpfastHttpTransport transport) {
		this.transport = Objects.requireNonNull(transport);
	}

	StationBoard getByCrs(String crs, String time, BoardOptions options) {
		Map<String, String> params = options != null ? options.toQueryParams() : Map.of();
		return transport.getJson("GetArrivalDepartureBoardByCRS/" + crs + "/" + time, params, new TypeReference<>() {});
	}

	StationBoard getByTiploc(String tiploc, String time, BoardOptions options) {
		Map<String, String> params = options != null ? options.toQueryParams() : Map.of();
		return transport.getJson("GetArrivalDepartureBoardByTIPLOC/" + tiploc + "/" + time, params, new TypeReference<>() {});
	}

	StationBoardWithDetails getWithDetails(String crs, String time, BoardOptions options) {
		Map<String, String> params = options != null ? options.toQueryParams() : Map.of();
		return transport.getJson("GetArrDepBoardWithDetails/" + crs + "/" + time, params, new TypeReference<>() {});
	}


}
