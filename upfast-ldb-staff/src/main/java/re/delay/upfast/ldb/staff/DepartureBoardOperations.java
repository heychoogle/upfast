package re.delay.upfast.ldb.staff;

import re.delay.upfast.internal.UpfastHttpTransport;

import java.util.Objects;

class DepartureBoardOperations {

	private final UpfastHttpTransport transport;

	DepartureBoardOperations(UpfastHttpTransport transport) {
		this.transport = Objects.requireNonNull(transport);
	}

}
