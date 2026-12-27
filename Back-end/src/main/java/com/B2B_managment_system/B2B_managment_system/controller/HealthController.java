
package com.B2B_managment_system.B2B_managment_system.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public Map<String, String> healthCheck() {

        return Map.of(
            "message", "B2B Marketplace Backend is running!",
            "status", "SUCCESS"
        );
    }
}