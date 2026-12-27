package re.delay.upfast.internal;

import com.fasterxml.jackson.core.type.TypeReference;
import re.delay.upfast.exception.UpfastException;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class UpfastHttpTransport implements AutoCloseable {
	private final HttpClient http;
	private final boolean closeClient;
	private final UpfastJsonSerialiser serialiser;
	private final URI baseUri;
	private final String apiKey;
	private final Duration timeout;

	public UpfastHttpTransport(HttpClient http, UpfastJsonSerialiser serialiser, URI baseUri, String apiKey, Duration timeout, boolean closeClient) {
		this.http = Objects.requireNonNull(http);
		this.serialiser = Objects.requireNonNull(serialiser);
		this.baseUri = Objects.requireNonNull(baseUri);
		this.apiKey = Objects.requireNonNull(apiKey);
		this.timeout = Objects.requireNonNull(timeout);
		this.closeClient = closeClient;
	}

	public <T> T getJson(String path, TypeReference<T> responseType) {
		return getJson(path, Map.of(), responseType);
	}

	public <T> T getJson(String path, Map<String, String> params, TypeReference<T> responseType) {
		Objects.requireNonNull(path);
		Objects.requireNonNull(params);
		Objects.requireNonNull(responseType);

		HttpRequest req = HttpRequest.newBuilder(buildUri(path, params))
				.header("x-apikey", apiKey)
				.header("Accept", "application/json")
				.GET()
				.timeout(timeout)
				.build();

		return executeHttpRequest(req, responseType);
	}

	public <T> T getExternalJson(URI uri, TypeReference<T> responseType) {
		Objects.requireNonNull(uri);
		Objects.requireNonNull(responseType);

		HttpRequest req = HttpRequest.newBuilder(uri)
				.header("Accept", "application/json")
				.GET()
				.timeout(timeout)
				.build();

		return executeHttpRequest(req, responseType);
	}

	public <T> T postJson(String path, Object requestBody, TypeReference<T> responseType) {
		Objects.requireNonNull(path);
		Objects.requireNonNull(requestBody);
		Objects.requireNonNull(responseType);

		String json = serialiser.toJson(requestBody);

		HttpRequest req = HttpRequest.newBuilder(resolveUri(path))
				.header("x-apikey", apiKey)
				.header("Content-Type", "application/json")
				.header("Accept", "application/json")
				.method("POST", HttpRequest.BodyPublishers.ofString(json))
				.timeout(timeout)
				.build();

		return executeHttpRequest(req, responseType);
	}

	private HttpResponse<String> send(HttpRequest req) {
		try {
			return http.send(req, HttpResponse.BodyHandlers.ofString());
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw new UpfastException(-1, null, "HTTP request interrupted", e);
		} catch (IOException e) {
			throw new UpfastException(-1, null, "HTTP request failed", e);
		}
	}

	private <T> T executeHttpRequest(HttpRequest req, TypeReference<T> responseType) {
		HttpResponse<String> res = send(req);
		int status = res.statusCode();
		String resBody = res.body();

		if(status < 200 || status >= 300) {
			throw new UpfastException(status, resBody, "HTTP " + status);
		}
		return serialiser.fromJson(resBody, responseType, status);
	}

	private URI resolveUri(String path) {
		String base = baseUri.toString();
		String normalisedBase = base.endsWith("/") ? base : base + "/";
		String normalisedPath = path.startsWith("/") ? path.substring(1) : path;
		return URI.create(normalisedBase).resolve(normalisedPath);
	}

	private URI buildUri(String path, Map<String, String> params) {
		URI uri = resolveUri(path);
		if (params == null || params.isEmpty()) {
			return uri;
		}

		String query = params.entrySet().stream()
				.filter(e -> e.getValue() != null)
				.map(e -> encode(e.getKey()) + "=" + encode(e.getValue()))
				.collect(Collectors.joining("&"));

		return query.isEmpty() ? uri : URI.create(uri + "?" + query);
	}

	private static String encode(String value) {
		return URLEncoder.encode(value, StandardCharsets.UTF_8);
	}

	@Override
	public void close() {
		if(closeClient) {
			http.close();
		}
	}

}
