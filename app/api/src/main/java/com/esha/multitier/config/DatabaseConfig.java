package com.esha.multitier.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration(proxyBeanMethods = false)
public class DatabaseConfig {

    @Bean
    HikariDataSource dataSource(DatabaseProperties properties) {
        String jdbcUrl = "jdbc:mysql://%s:%d/%s?connectTimeout=2000&socketTimeout=3000&characterEncoding=UTF-8"
            .formatted(properties.host(), properties.port(), properties.name());
        
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setPoolName(poolName: "multitier-api");
        dataSource.setDriverClassName(driverClassName: "com.mysql.cj.jdbc.Driver");
        dataSource.setJdbcUrl(jdbcUrl);
        dataSource.setUserName(properties.username());
        dataSource.setPassword(properties.password());
        dataSource.setMaximumPoolSize(maxPoolSize: 5);
        dataSource.setMinimumIdle(minIdle: 0);
        dataSource.setConnectionTimeout(connectionTimeoutMs: 2000);
        dataSource.setValidationTimeout(validationTimeoutMs: 1000);
        dataSource.setInitializationFailTimeout(initializationFailTimeout: 0);
        return dataSource;
    }

    @Bean
    JdbcTemplate jdbcTemplate(HikariDataSource dataSource) {
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        jdbcTemplate.setQueryTimeout(2);
        return jdbcTemplate;
    }
}