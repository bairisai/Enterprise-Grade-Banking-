package com.bank.api.controller.v1;

import com.bank.service.HealthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HealthController {


    private final HealthService healthService;

    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }


    @GetMapping("/api/v1/health-check")
    public String healthCheck() {
        return healthService.getStatus();
    }
}
