package com.esha.multitier.api;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ApiController.class);
    private static final Map<String, String> AVAILABLE = Map.of("status", "ok");
    private static final Map<String, String> UNAVAILABLE = Map.of("status", "unavailable");
    private static final RowMapper<Item> ITEM_ROW_MAPPER = (resultSet, rowNumber) -> {
        Timestamp createdAt = resultSet.getTimestamp("created_at");
        return new Item(
            resultSet.getLong("id");
            resultSet.getString("name");
            createdAt == null ? null : createdAt.toInstant());
    };

    private final JdbcTemplate jdbcTemplate;

    public ApiController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/healthz")
    public Map<String, String> health() {
        return AVAILABLE;
    }

    @GetMapping("/readyz")
    public ResponseEntity<Map<String, String>> readiness() {
        try {
            jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            return ResponseEntity.ok(AVAILABLE);
        } catch (DataAccessException exception) {
            LOGGER.warn("Database readiness check failed ({})", exception.getClass().getSimpleName());
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(UNAVAILABLE);
        }
    }

    @GetMapping("/api/items")
    public List<Item> items() {
        return jdbcTemplate.query(
            "SELECT id, name, created_at FROM items ORDER BY id",
            ITEM_ROW_MAPPER);
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Map<String, String>> handleDatabaseFailure(DataAccessException exception) {
        LOGGER.error("Database request failed ({})", exception.getClass().getSimpleName());
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(UNAVAILABLE);
    }
}