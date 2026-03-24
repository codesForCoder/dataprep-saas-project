package are.inditech.dataprep.gateway;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class TenantConfigService {

    public Map<String, TenantConfig> tenants = Map.of(
            "tenant1", new TenantConfig("tenant1", "PQsNEIXSfFDRh3o7CxufIZIdMLGs553S"),
            "default", new TenantConfig("default", "default"),
            "tenant2", new TenantConfig("tenant2", "2L8cScVX5cOwL4nDgvX6HMiGzWyLqo4O"),
            "localtenant2", new TenantConfig("localtenant2", "9CpqBUshpDyXZokGN6bkKr3Yhvoqnov0"),
            "localtenant1", new TenantConfig("localtenant1", "Iqszn8bfiSgJd7srgaJbvsWGhKaVXs9N"),
            "localhost" ,new TenantConfig("localhost", "4cBSABH2TJ8M0fzsrpEbIU9ZMW3Ue1oo")

    );

    public TenantConfig get(String tenant) {
        return tenants.get(tenant);
    }
}

