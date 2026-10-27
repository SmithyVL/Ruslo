package tech.ruslo.gateway.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static io.swagger.v3.oas.models.security.SecurityScheme.Type.HTTP;

@Configuration
public class WebConfig {
    private static final String SECURITY_BEARER_KEY = "JWT авторизация";
    private static final String SCHEME_BEARER = "bearer";
    private static final String BEARER_FORMAT = "JWT";

    @Bean
    public OpenAPI openApi() {
        return new OpenAPI()
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_BEARER_KEY))
                .components(new Components().addSecuritySchemes(
                        SECURITY_BEARER_KEY,
                        new SecurityScheme().type(HTTP).scheme(SCHEME_BEARER).bearerFormat(BEARER_FORMAT)
                ));
    }
}