package kz.aitu.airline.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI airlineOpenApi() {
        return new OpenAPI().info(new Info()
                .title("Airline REST API")
                .version("1.0")
                .description("Assignment 4 project"));
    }
}
