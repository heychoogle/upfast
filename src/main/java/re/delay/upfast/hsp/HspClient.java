package re.delay.upfast.hsp;

import com.fasterxml.jackson.core.type.TypeReference;
import re.delay.upfast.hsp.model.HspServiceDetailsQuery;
import re.delay.upfast.hsp.model.HspServiceDetailsResponse;
import re.delay.upfast.hsp.model.HspServiceMetricsQuery;
import re.delay.upfast.hsp.model.HspServiceMetricsResponse;
import re.delay.upfast.internal.UpfastHttpTransport;
import re.delay.upfast.internal.UpfastJsonSerialiser;

import java.net.http.HttpClient;
import java.util.Objects;

public class HspClient implements AutoCloseable {
    private final UpfastHttpTransport transport;

    public HspClient(HspConfig config) {
        this(Objects.requireNonNull(config), HttpClient.newHttpClient(), true);
    }

    public HspClient(HspConfig config, HttpClient http) {
        this(Objects.requireNonNull(config), Objects.requireNonNull(http), false);
    }

    HspClient(HspConfig config, HttpClient http, boolean closeClient) {
        this.transport = new UpfastHttpTransport(
                http,
                new UpfastJsonSerialiser(),
                config.baseUri(),
                config.apiKey(),
                config.timeout(),
                closeClient
        );
    }

    @Override
    public void close() {
        transport.close();
    }

    public HspServiceMetricsResponse getServiceMetrics(HspServiceMetricsQuery hspServiceMetricsQuery) {
        Objects.requireNonNull(hspServiceMetricsQuery, "hspServiceMetricsQuery");
        return transport.postJson("serviceMetrics", hspServiceMetricsQuery, new TypeReference<HspServiceMetricsResponse>() {});
    }

    public HspServiceDetailsResponse getServiceDetails(HspServiceDetailsQuery hspServiceDetailsQuery) {
        Objects.requireNonNull(hspServiceDetailsQuery, "hspServiceDetailsQuery");
        return transport.postJson("serviceDetails", hspServiceDetailsQuery, new TypeReference<HspServiceDetailsResponse>() {});
    }

}
