package com.example.FileStorage.config;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.util.List;


/**
 * injects the data from application.properties
 * spring reads these values as plain strings
 *
 * FLow:
 * 1. start application
 * 2. read properties
 * 3. spring sees: config properties with prefix app
 * 4. spring binds accordingly
 * 5. validation happens
 * 6. constrcutor runs : it sets default values, makes list immutable
 * 7. other calsses inject the properties
 * @param storageLocation
 * @param baseUrl
 * @param allowedMimeTypes
 */
@ConfigurationProperties(prefix = "app")
@Validated
public record StorageProperties(
        String storageLocation,
        String baseUrl, //needed for generating file access url
        List<String> allowedMimeTypes //defines actual file content type, image/png,jpe,pdf
) {


    public StorageProperties {
        storageLocation = storageLocation != null ? storageLocation : "./file_storage";
        baseUrl = baseUrl != null ? baseUrl.stripTrailing() : "http://localhost:8080";
        allowedMimeTypes = allowedMimeTypes != null ? List.copyOf(allowedMimeTypes) : List.of();
    }


    //all type of files are allowed
    public boolean allowsAllTypes() {
        return allowedMimeTypes.isEmpty();
    }

}
