package com.esha.multitier.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.dao.QueryTimeoutException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

class ApiControllerTest {
    private JdbcTemplate jdbcTemplate;
    private ApiController controller;

    @BeforeEach
    void setUp(){
        jdbcTemplate = mock(JdbcTemplate.class);
        controller = new ApiController(jdbcTemplate);
    }

    @Test
    void healthDoesNotDependOnDatabase() {
        assertEquals("ok", controller.health().get("status"));
    }

    @Test
    void readinessReturnsOkWhenDatabaseIsReachable() {
        when(jdbcTemplate.queryForObject("SELECT 1", Integer.class)).thenReturn(1);

        assertEquals(HttpStatus.OK, controller.readiness().getStatusCode());
    }

    @Test
    void readinessReturnsServiceUnavailableWhenDatabaseIsUnreachable() {
        when(jdbcTemplate.queryForObject("SELECT 1", Integer.class))
            .thenThrow(new QueryTimeoutException("test-only failure"));

        var response = controller.readiness();
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, response.getStatusCode());
        assertEquals("unavailable", response.getBody().get("status"));
    }

    @Test
    void itemsReturnsDatabaseRows(){
        Item expected = new Item(id: 1, name: "first-row", Instant.parse("2026-01-01T00:00:00Z"));
        when(jdbcTemplate.query(anyString(), ArgumentMatchers.<RowMapper<Item>>any()))
            .thenReturn(List.of(expected));

        assertEquals(List.of(expected), controller.items());
    }
}