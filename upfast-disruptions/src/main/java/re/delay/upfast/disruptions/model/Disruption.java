package re.delay.upfast.disruptions.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION)
@JsonSubTypes({
		@JsonSubTypes.Type(Incident.class),
		@JsonSubTypes.Type(StationMessage.class),
		@JsonSubTypes.Type(IptisBulletin.class)
})
public sealed interface Disruption permits Incident, StationMessage, IptisBulletin {
}
