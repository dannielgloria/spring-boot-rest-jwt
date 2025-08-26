package com.example.restjwt.config;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

  @Bean
  public OpenAPI customOpenAPI() {
    return new OpenAPI()
      .info(new Info()
        .title("Spring Boot REST API with JWT")
        .version("1.0.0")
        .description("Demo API featuring JWT Auth, CRUD, JPA, H2/Postgres, Flyway and Swagger")
        .contact(new Contact().name("API Support").email("support@example.com")));
  }
}
