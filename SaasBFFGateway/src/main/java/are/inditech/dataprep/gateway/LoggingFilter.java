package are.inditech.dataprep.gateway;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoggingFilter {

    private static final Logger log = LoggerFactory.getLogger(LoggingFilter.class);

    @Bean
    public GlobalFilter logRequestFilter() {
        return (exchange, chain) -> {
            long start = System.currentTimeMillis();

            String path = exchange.getRequest().getURI().getPath();
            String method = exchange.getRequest().getMethod().name();

            log.info("➡️ {} {}", method, path);

            return chain.filter(exchange)
                    .doOnError(error -> {
                        log.error("❌ ERROR {} {} → {}",
                                method,
                                path,
                                error.getMessage());
                    })
                    .doFinally(signal -> {
                        long time = System.currentTimeMillis() - start;

                        int status = exchange.getResponse().getStatusCode() != null
                                ? exchange.getResponse().getStatusCode().value()
                                : 0;

                        log.info("⬅️ {} {} → {} ({} ms) [{}]",
                                method,
                                path,
                                status,
                                time,
                                signal); // ON_COMPLETE / ON_ERROR / CANCEL
                    });
        };
    }
}