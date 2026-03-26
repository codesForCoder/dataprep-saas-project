package are.inditech.dataprep.backend;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class DemoController {

    @GetMapping("/hello")
    public Map<String, Object> hello(Authentication auth) {
        String token = null;
        if (auth instanceof JwtAuthenticationToken jwtAuthenticationToken) {
            token = jwtAuthenticationToken.getToken().getTokenValue();
        }

        return Map.of(
                "user", auth != null ? auth.getName() : "None",
                "message", "Hello from backend",
                "token", token != null ? token : ""
        );
    }

    @GetMapping("/debug")
    public Map<String, Object> debug(Authentication auth,
                                     @RequestHeader Map<String, String> headers) {

        return Map.of(
                "user", auth.getName(),
                "headers", headers
        );
    }

    @PreAuthorize("hasRole('dataprep-admin')")
    @GetMapping("/admin")
    public String admin() {
        return "Admin only";
    }
}
