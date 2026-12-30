package re.delay.upfast.ldb.staff;

import re.delay.upfast.internal.UpfastHttpTransport;

import java.util.Objects;

class FastestDeparturesBoardOperations {

	private final UpfastHttpTransport transport;

	FastestDeparturesBoardOperations(UpfastHttpTransport transport) {
		this.transport = Objects.requireNonNull(transport);
	}

}
