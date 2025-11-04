package com.example.resilient_service.circuit.breaker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CircuitBreakerController {
    private final CircuitBreakerService circuitBreakerService;
    public CircuitBreakerController(CircuitBreakerService circuitBreakerService) {
        this.circuitBreakerService = circuitBreakerService;
    }
    @GetMapping("/circuit-breaker")
    public String testCircuitBreaker() {
        return circuitBreakerService.callExternalService();
    }
}
