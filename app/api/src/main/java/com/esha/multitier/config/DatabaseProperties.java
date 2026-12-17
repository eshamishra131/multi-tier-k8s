package com.esha.multitier.config;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "app.database")
public record DatabaseProperties(
    @NotBlank(message = "DB_HOST must be set")
    @Pattern(regexp = "[A-Za-z0-9][A-Za-z0-9.-]{0,252}", message = "DB_HOST contains invalid characters")
    String host,
    @Min(value = 1, message = "DB_PORT must be between 1 and 65535")
    @Max(value = 65535, message = "DB_PORT must be between 1 and 65535")
    int port,
    @NotBlank(message = "DB_NAME must be set")
    @Pattern(regexp = "[A-Za-z0-9_]{1,64}", message = "DB_NAME contains invalid characters")
    String name,
    @NotBlank(message = "DB_USER must be set")
    String username,
    @NotBlank(message = "DB_PASSWORD must be set")
    String password) {

    @Override
    public String toString() {
        return "DatabaseProperties[host=%s, port=%d, name=%s, username=%s, password=REDACTED]"
            .formatted(host, port, name, username);
    }
}