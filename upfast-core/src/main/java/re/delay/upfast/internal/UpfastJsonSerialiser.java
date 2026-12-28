package re.delay.upfast.internal;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import re.delay.upfast.exception.UpfastException;

import java.util.Objects;

public class UpfastJsonSerialiser {

	private final ObjectMapper mapper;

	public UpfastJsonSerialiser() {
		this(UpfastJsonMapper.get());
	}

	public UpfastJsonSerialiser(ObjectMapper mapper) {
		Objects.requireNonNull(mapper, "mapper");
		this.mapper = mapper;
	}

	public String toJson(Object request) {
		String json;
		try {
			json = mapper.writeValueAsString(request);
		} catch (JsonProcessingException e) {
			throw new UpfastException(-1, null, "Failed to serialise request", e);
		}
		return json;
	}

	public <T> T fromJson(String body, TypeReference<T> type, int statusCode) {
		try {
			return mapper.readValue(body, type);
		} catch (JsonProcessingException e) {
			throw new UpfastException(statusCode, body, "Failed to deserialise " + type.getType().getTypeName(), e);
		}
	}

}
