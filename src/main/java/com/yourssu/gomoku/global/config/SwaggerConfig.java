package com.yourssu.gomoku.global.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI openAPI() {
		return new OpenAPI()
			.info(new Info()
				.title("Gomoku Web Server API Docs")
				.description("멀티 유저 오목 웹서버 API 문서입니다.")
				.version("1.0.0"));
	}
}