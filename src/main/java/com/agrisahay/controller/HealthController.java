package com.agrisahay.controller;

import com.agrisahay.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {

    private final DataSource dataSource;

    public HealthController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, Object>>> health() {
        boolean dbUp = false;
        String dbProduct = "unknown";
        try (Connection conn = dataSource.getConnection()) {
            dbUp = conn.isValid(2);
            dbProduct = conn.getMetaData().getDatabaseProductName();
        } catch (Exception ignored) {
        }
        return ResponseEntity.ok(ApiResponse.ok("AgriSahay API is running", Map.of(
                "status", dbUp ? "UP" : "DEGRADED",
                "database", dbProduct,
                "databaseConnected", dbUp
        )));
    }
}
