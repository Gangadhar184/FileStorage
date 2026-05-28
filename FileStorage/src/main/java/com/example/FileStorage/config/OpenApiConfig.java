package com.example.FileStorage.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.*;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    private final StorageProperties storageProperties;

    public OpenApiConfig(StorageProperties storageProperties) {
        this.storageProperties = storageProperties;
    }

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Java File Storage API")
                        .description("RESTful file upload, download, listing, and deletion service built with Java 21 + Spring Boot 3")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Abhinav Jha")
                                .url("https://github.com/AbhinavXJ")))
                .servers(List.of(
                        new Server().url(storageProperties.baseUrl()).description("Current server")
                ));
    }
}
