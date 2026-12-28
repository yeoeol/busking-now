package ticket.reserve.core.apidocs;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;

@AutoConfiguration
@ConditionalOnWebApplication(
		type = ConditionalOnWebApplication.Type.SERVLET
)
@ConditionalOnClass(OpenAPI.class)
public class SwaggerAutoConfiguration {

	private static final String ACCESS_TOKEN = "accessToken";

	@Bean
	@ConditionalOnMissingBean(OpenAPI.class)
	public OpenAPI openAPI(Environment environment) {
		String applicationName = environment.getProperty("spring.application.name", "ticket-reserve");

		return new OpenAPI()
				.info(getInfo(applicationName))
				.components(getComponents());
	}

	private Info getInfo(String applicationName) {
		return new Info()
				.title(applicationName + " API")
				.version("v1");
	}

	private Components getComponents() {
		return new Components()
				.addSecuritySchemes(ACCESS_TOKEN, getSecurityScheme());
	}

	private SecurityScheme getSecurityScheme() {
		return new SecurityScheme()
				.type(SecurityScheme.Type.APIKEY)
				.in(SecurityScheme.In.COOKIE)
				.name(ACCESS_TOKEN);
	}
}
