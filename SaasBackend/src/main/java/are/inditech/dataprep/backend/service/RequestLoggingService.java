package are.inditech.dataprep.backend.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class RequestLoggingService {
    
    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingService.class);
    
    public void logRequest(String endpoint, String method, String user, Map<String, String> headers) {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
        
        String clientIp = getClientIpAddress(request);
        String userAgent = headers.getOrDefault("user-agent", "Unknown");
        String timestamp = LocalDateTime.now().toString();
        
        logger.info("REQUEST: {} {} | User: {} | IP: {} | UA: {}", 
                   method, endpoint, 
                   user != null ? user : "Anonymous", 
                   clientIp, 
                   userAgent);
    }
    
    private String getClientIpAddress(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty() && !"unknown".equalsIgnoreCase(xForwardedFor)) {
            return xForwardedFor.split(",")[0].trim();
        }
        
        String xRealIp = request.getHeader("X-Real-IP");
        if (xRealIp != null && !xRealIp.isEmpty() && !"unknown".equalsIgnoreCase(xRealIp)) {
            return xRealIp;
        }
        
        return request.getRemoteAddr();
    }
}
