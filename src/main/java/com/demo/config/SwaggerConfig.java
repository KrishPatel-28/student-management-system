package com.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

/**
 * OpenAPI / Swagger UI configuration for documenting REST endpoints.
 *
 * Author: Kody Technolab Ltd. <br/>
 * Date : 09-May-2024
 */
@Configuration
public class SwaggerConfig {

	@Value("${swagger.info.title}")
	private String title;

	@Value("${swagger.info.description}")
	private String description;

	@Value("${swagger.info.version}")
	private String version;

	/**
	 * Defines API metadata displayed in Swagger UI.
	 *
	 * @return configured {@link OpenAPI} instance
	 */
	@Bean
	OpenAPI openAPI() {
		return new OpenAPI().info(new Info().title(title).description(description).version(version));
	}
}