package re.delay.upfast.hsp;

import re.delay.upfast.hsp.config.HspConfig;
import re.delay.upfast.hsp.internal.HspJsonMapper;
import re.delay.upfast.hsp.model.HspServiceDetailsQuery;
import re.delay.upfast.hsp.model.HspServiceDetailsResponse;
import re.delay.upfast.hsp.model.HspServiceMetricsQuery;
import re.delay.upfast.hsp.model.HspServiceMetricsResponse;
import re.delay.upfast.model.UpfastResponse;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Objects;

public class HspClient {
    private final HspConfig config;
    private final HttpClient http;

    public HspClient(HspConfig config, HttpClient http) {
        this.config = Objects.requireNonNull(config);
        this.http = Objects.requireNonNull(http);
    }

    // TODO: extract basically duplicated methods
    public UpfastResponse<HspServiceMetricsResponse> getServiceMetrics(HspServiceMetricsQuery hspServiceMetricsQuery) throws Exception {
        String json = HspJsonMapper.get().writeValueAsString(hspServiceMetricsQuery);

        HttpRequest req = HttpRequest.newBuilder(config.baseUri().resolve("serviceMetrics"))
                .header("x-apikey", config.apiKey())
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .method("POST", HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> res = http.send(req, HttpResponse.BodyHandlers.ofString());
        // TODO: Abstract HTTP reqs to its own handler & add error handling (currently can NPE on bad response)
        int status = res.statusCode();
        String resBody = res.body();
        HspServiceMetricsResponse serviceMetricsResponse = HspJsonMapper.get().readValue(resBody, HspServiceMetricsResponse.class);
        return new UpfastResponse<>(status, serviceMetricsResponse);
    }

    public UpfastResponse<HspServiceDetailsResponse> getServiceDetails(HspServiceDetailsQuery hspServiceDetailsQuery) throws Exception {
        String json = HspJsonMapper.get().writeValueAsString(hspServiceDetailsQuery);

        HttpRequest req = HttpRequest.newBuilder(config.baseUri().resolve("serviceDetails"))
                .header("x-apikey", config.apiKey())
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .method("POST", HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> res = http.send(req, HttpResponse.BodyHandlers.ofString());
        int status = res.statusCode();
        String resBody = res.body();
        HspServiceDetailsResponse serviceDetailsResponse= HspJsonMapper.get().readValue(resBody, HspServiceDetailsResponse.class);
        return new UpfastResponse<>(status, serviceDetailsResponse);
    }
}
