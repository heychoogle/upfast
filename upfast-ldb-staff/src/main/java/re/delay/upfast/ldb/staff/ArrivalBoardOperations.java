package re.delay.upfast.ldb.staff;

import com.fasterxml.jackson.core.type.TypeReference;
import re.delay.upfast.internal.UpfastHttpTransport;
import re.delay.upfast.ldb.staff.model.BoardOptions;
import re.delay.upfast.ldb.staff.model.StationBoard;
import re.delay.upfast.ldb.staff.model.StationBoardWithDetails;

import java.util.Map;
import java.util.Objects;

class ArrivalBoardOperations {

	private final UpfastHttpTransport transport;

	ArrivalBoardOperations(UpfastHttpTransport transport) {
		this.transport = Objects.requireNonNull(transport);
	}

	StationBoard getByCrs(String crs, String time, BoardOptions options) {
		Map<String, String> params = options != null ? options.toQueryParams() : Map.of();
		return transport.getJson("GetArrivalBoardByCRS/" + crs + "/" + time, params, new TypeReference<>() {});
	}

	StationBoard getByTiploc(String tiploc, String time, BoardOptions options) {
		Map<String, String> params = options != null ? options.toQueryParams() : Map.of();
		return transport.getJson("GetArrivalBoardByTIPLOC/" + tiploc + "/" + time, params, new TypeReference<>() {});
	}

	StationBoardWithDetails getWithDetails(String crs, String time, BoardOptions options) {
		Map<String, String> params = options != null ? options.toQueryParams() : Map.of();
		return transport.getJson("GetArrBoardWithDetails/" + crs + "/" + time, params, new TypeReference<>() {});
	}

}
