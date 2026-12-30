package re.delay.upfast.ldb.staff;

import re.delay.upfast.internal.UpfastHttpTransport;

import java.util.Objects;

class ArrivalDepartureBoardsOperations {

	private final UpfastHttpTransport transport;

	ArrivalDepartureBoardsOperations(UpfastHttpTransport transport) {
		this.transport = Objects.requireNonNull(transport);
	}

}
