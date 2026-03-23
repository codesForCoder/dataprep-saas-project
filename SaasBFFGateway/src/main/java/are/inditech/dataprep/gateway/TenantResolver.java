package are.inditech.dataprep.gateway;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class TenantResolver {

    public String resolve(ServerHttpRequest request) {
        String host = Objects.requireNonNull(request.getHeaders().getHost()).getHostName();
        return host.split("\\.")[0];
    }
}