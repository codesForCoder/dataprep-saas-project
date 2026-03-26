package are.inditech.dataprep.gateway;

import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.Map;

@RestController
public class AuthController {

    @GetMapping("/auth/login")
    public Mono<Void> login(ServerHttpResponse response) {
        response.setStatusCode(HttpStatus.FOUND);
        response.getHeaders().setLocation(URI.create("/oauth2/authorization/keycloak"));
        return response.setComplete();
    }

    @GetMapping("/auth/me")
    public Mono<Map<String, Object>> me(@AuthenticationPrincipal OidcUser user) {
        if (user == null) {
            return Mono.just(Map.of("authenticated", false));
        }

        return Mono.just(Map.of(
                "authenticated", true,
                "name", user.getFullName() != null ? user.getFullName() : user.getPreferredUsername(),
                "username", user.getPreferredUsername(),
                "email", user.getEmail() != null ? user.getEmail() : "",
                "claims", user.getClaims()
        ));
    }
}
