package are.inditech.dataprep.backend;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

import java.util.*;

public class KeycloakRoleConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {

        Map<String, Object> resourceAccess = jwt.getClaim("resource_access");

        List<String> roles = new ArrayList<>();

        if (resourceAccess != null && resourceAccess.containsKey("dataprep-client")) {
            Map<String, Object> client = (Map<String, Object>) resourceAccess.get("dataprep-client");
            roles = (List<String>) client.get("roles");
        }

        List authorities = roles.stream()
                .map(role -> "ROLE_" + role)
                .map(org.springframework.security.core.authority.SimpleGrantedAuthority::new)
                .toList();

        return new JwtAuthenticationToken(jwt, authorities);
    }
}