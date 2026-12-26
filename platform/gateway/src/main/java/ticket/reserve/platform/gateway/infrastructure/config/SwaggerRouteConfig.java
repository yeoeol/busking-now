package ticket.reserve.platform.gateway.infrastructure.config;

import org.springdoc.core.properties.AbstractSwaggerUiConfigProperties.SwaggerUrl;
import org.springdoc.core.properties.SwaggerUiConfigProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

@Configuration
@Profile("local")
@EnableConfigurationProperties(ApiDocsProperties.class)
public class SwaggerRouteConfig {

	private static final String DOCS_PATH = "/docs/%s/v3/api-docs";

	@Bean
	public RouteLocator swaggerRoutes(
			RouteLocatorBuilder builder,
			ApiDocsProperties properties
	) {
		RouteLocatorBuilder.Builder routes = builder.routes();

		for (String service : properties.services()) {
			routes.route("swagger-" + service, route -> route
					.path(DOCS_PATH.formatted(service))
					.filters(filter -> filter
							.preserveHostHeader()
							.stripPrefix(2)
					)
					.uri("lb://" + service.toUpperCase(Locale.ROOT) + "-SERVICE")
			);
		}

		return routes.build();
	}

	@Autowired
	public void configureSwaggerUrls(
			SwaggerUiConfigProperties swaggerUiConfigProperties,
			ApiDocsProperties properties
	) {
		Set<SwaggerUrl> urls = new LinkedHashSet<>();

		for (String service : properties.services()) {
			SwaggerUrl swaggerUrl = new SwaggerUrl();

			swaggerUrl.setName(service + "-service");
			swaggerUrl.setUrl(DOCS_PATH.formatted(service));

			urls.add(swaggerUrl);
		}

		swaggerUiConfigProperties.setUrls(urls);
	}
}
