package mtriet004.CTS.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {
    @Bean
    public OpenAPI ctsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("CTS Authentication Service API")
                        .description("Centralized Authentication Service API documentation")
                        .version("1.0"));
    }
}
