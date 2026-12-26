package ticket.reserve.core.apidocs;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@AutoConfiguration
@Profile("local")
@ConditionalOnWebApplication(
		type = ConditionalOnWebApplication.Type.SERVLET
)
@ConditionalOnClass(SecurityFilterChain.class)
public class SwaggerSecurityAutoConfiguration {

	@Bean
	@Order(1)
	public SecurityFilterChain swaggerSecurityFilterChain(HttpSecurity http) throws Exception {
		return http
				.securityMatcher("/v3/api-docs/**")
				.authorizeHttpRequests(auth -> auth
						.anyRequest().permitAll()
				)
				.build();
	}
}
