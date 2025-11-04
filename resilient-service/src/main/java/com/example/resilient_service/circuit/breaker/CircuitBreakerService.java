package com.example.resilient_service.circuit.breaker;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class CircuitBreakerService {

    @CircuitBreaker(name = "circuitBreakerApi", fallbackMethod = "fallbackResponse")
    public String callExternalService() {
        if (Math.random() > 0.5) {
            throw new RuntimeException("Service failed");
        }
        return "Service call succeeded";
    }
    public String fallbackResponse(Exception ex) {
        System.out.println(ex.getMessage());
        System.out.println(ex.toString());
        return "Fallback response: " + ex.getMessage();
    }
}
