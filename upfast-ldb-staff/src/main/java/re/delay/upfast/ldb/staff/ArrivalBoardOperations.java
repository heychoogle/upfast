package re.delay.upfast.ldb.staff;

import re.delay.upfast.internal.UpfastHttpTransport;

import java.util.Objects;

class ArrivalBoardOperations {

	private final UpfastHttpTransport transport;

	ArrivalBoardOperations(UpfastHttpTransport transport) {
		this.transport = Objects.requireNonNull(transport);
	}

}
