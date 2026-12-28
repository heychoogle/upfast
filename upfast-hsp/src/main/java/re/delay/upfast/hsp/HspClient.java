package re.delay.upfast.hsp;

import com.fasterxml.jackson.core.type.TypeReference;
import re.delay.upfast.hsp.model.ServiceDetailsQuery;
import re.delay.upfast.hsp.model.ServiceDetailsResponse;
import re.delay.upfast.hsp.model.ServiceMetricsQuery;
import re.delay.upfast.hsp.model.ServiceMetricsResponse;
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

    public ServiceMetricsResponse getServiceMetrics(ServiceMetricsQuery serviceMetricsQuery) {
        Objects.requireNonNull(serviceMetricsQuery, "serviceMetricsQuery");
        return transport.postJson("serviceMetrics", serviceMetricsQuery, new TypeReference<>() {});
    }

    public ServiceDetailsResponse getServiceDetails(String rid) {
        return getServiceDetails(new ServiceDetailsQuery(rid));
    }

    public ServiceDetailsResponse getServiceDetails(ServiceDetailsQuery serviceDetailsQuery) {
        Objects.requireNonNull(serviceDetailsQuery, "serviceDetailsQuery");
        return transport.postJson("serviceDetails", serviceDetailsQuery, new TypeReference<>() {});
    }

}
