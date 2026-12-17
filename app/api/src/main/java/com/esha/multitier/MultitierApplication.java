package com.esha.multitier;

import com.esha.multitier.config.DatabaseProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(DatabaseProperties.class)
public class MultitierApplication {
    public static void main(String[] args) {
        SpringApplication.run(MultitierApplication.class, args);
    }
}