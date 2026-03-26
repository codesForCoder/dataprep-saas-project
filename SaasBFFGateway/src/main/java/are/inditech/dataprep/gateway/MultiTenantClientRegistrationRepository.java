package are.inditech.dataprep.gateway;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
public class MultiTenantClientRegistrationRepository
        implements ReactiveClientRegistrationRepository {

    private final TenantResolver tenantResolver;
    private final TenantConfigService configService;

    @Value("${keycloak.base-url}")
    private String keycloakBaseUrl;

    @Value("${keycloak.client-id}")
    private String keycloakClientId;


    public MultiTenantClientRegistrationRepository(
            TenantResolver tenantResolver,
            TenantConfigService configService) {
        this.tenantResolver = tenantResolver;
        this.configService = configService;
    }

    @Override
    public Mono<ClientRegistration> findByRegistrationId(String registrationId) {

        return Mono.deferContextual(ctx -> {

            String tenant = ctx.getOrDefault("tenant", "default");

            TenantConfig config = configService.get(tenant);


            String base = keycloakBaseUrl + tenant;

            return Mono.just(
                    ClientRegistration.withRegistrationId("keycloak")
                            .clientId(keycloakClientId)
                            .clientSecret(config.clientSecret())
                            .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                            .redirectUri("{baseUrl}/login/oauth2/code/keycloak")
                            .scope("openid", "profile", "email")

                            // 🔥 REQUIRED for dynamic client
                            .authorizationUri(base + "/protocol/openid-connect/auth")
                            .tokenUri(base + "/protocol/openid-connect/token")
                            .userInfoUri(base + "/protocol/openid-connect/userinfo")
                            .jwkSetUri(base + "/protocol/openid-connect/certs")
                            .issuerUri(base)
                            .providerConfigurationMetadata(Map.of(
                                    "end_session_endpoint", base + "/protocol/openid-connect/logout"
                            ))
                            .userNameAttributeName("preferred_username")
                            .build()
            );
        });
    }
}
