package re.delay.upfast.internal;

import re.delay.upfast.exception.UpfastException;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Objects;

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

	public <T> T postJson(String path, Object requestBody, Class<T> responseType) {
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

	private <T> T executeHttpRequest(HttpRequest req, Class<T> responseType) {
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

	@Override
	public void close() {
		if(closeClient) {
			http.close();
		}
	}

}
