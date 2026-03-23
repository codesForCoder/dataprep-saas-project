package are.inditech.dataprep.backend;


import com.nimbusds.jwt.SignedJWT;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class MultiTenantJwtDecoder implements JwtDecoder {

    private final Map<String, JwtDecoder> decoders = new ConcurrentHashMap<>();

    @Override
    public Jwt decode(String token) throws JwtException {

        String issuer = extractIssuer(token);

        JwtDecoder decoder = decoders.computeIfAbsent(issuer, this::buildDecoder);

        return decoder.decode(token);
    }

    private String extractIssuer(String token) {
        try {
            SignedJWT jwt = SignedJWT.parse(token);
            return jwt.getJWTClaimsSet().getIssuer();
        } catch (Exception e) {
            throw new RuntimeException("Invalid token");
        }
    }

    private JwtDecoder buildDecoder(String issuer) {

        String jwkSetUri = issuer + "/protocol/openid-connect/certs";

        return NimbusJwtDecoder.withJwkSetUri(jwkSetUri).build();
    }
}
