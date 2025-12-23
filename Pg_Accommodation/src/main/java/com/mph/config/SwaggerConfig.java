package com.mph.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
	@Bean
	public OpenAPI pgAccommodationOpenAPI() {
		return new OpenAPI().info(new Info().title("PG Accommodation API")
				.description("API documentation for PG Accommodation system").version("1.0.0"));
	}
}
