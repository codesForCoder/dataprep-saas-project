package are.inditech.dataprep.gateway;

import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class MultiTenantClientRegistrationRepository
        implements ReactiveClientRegistrationRepository {

    private final TenantResolver tenantResolver;
    private final TenantConfigService configService;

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

            //String base = "https://keycloak.dataprep.inditech.art/realms/" + tenant;
            String base = "http://keycloak:8080/realms/" + tenant;
//            String issuer = "http://keycloak:8080/realms/" + tenant;
            return Mono.just(
                    ClientRegistration.withRegistrationId("keycloak")
                            .clientId("dataprep-client")
                            .clientSecret(config.clientSecret())
                            .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                            .redirectUri("{baseUrl}/login/oauth2/code/keycloak")
                            .scope("openid", "profile", "email")

                            // 🔥 REQUIRED for dynamic client
                            .authorizationUri(base + "/protocol/openid-connect/auth")
                            .tokenUri(base + "/protocol/openid-connect/token")
                            .userInfoUri(base + "/protocol/openid-connect/userinfo")
                            .jwkSetUri(base + "/protocol/openid-connect/certs")
                            .userNameAttributeName("preferred_username")
//                            .issuerUri(issuer)
                            .build()
            );
        });
    }
}