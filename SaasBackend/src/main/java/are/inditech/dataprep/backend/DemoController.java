package are.inditech.dataprep.backend;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/hello")
    public Map<String, String> hello(Authentication auth) {
        return Map.of(
                // "user", auth.getName(),
                "message", "Hello from backend"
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