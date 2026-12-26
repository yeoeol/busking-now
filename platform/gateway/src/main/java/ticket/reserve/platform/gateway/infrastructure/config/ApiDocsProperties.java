package ticket.reserve.platform.gateway.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "api-docs")
public record ApiDocsProperties(
		List<String> services
) {
}
