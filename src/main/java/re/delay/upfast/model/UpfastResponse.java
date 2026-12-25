package re.delay.upfast.model;

public record UpfastResponse<T>(int statusCode, T body) {
}
