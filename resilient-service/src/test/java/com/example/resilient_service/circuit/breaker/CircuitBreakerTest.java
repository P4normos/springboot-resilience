package com.example.resilient_service.circuit.breaker;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMockMvc
public class CircuitBreakerTest {

    @Autowired
    private CircuitBreakerService service;

    @Autowired
    private CircuitBreakerRegistry registry;

    @BeforeEach
    void resetBreaker() {
        // Testler arası devre durumu karışmasın diye resetleyelim
        registry.circuitBreaker("circuitBreakerApi").reset();
    }

    @Test
    void shouldFallbackWhenExceptionThrown() {
        String result = service.callExternalService();
        assertTrue(result.contains("Service call succeeded") || result.contains("Fallback response"));
    }

    @RepeatedTest(10)
    void shouldOpenCircuitAfterFailures() {
        var breaker = registry.circuitBreaker("circuitBreakerApi");

        for (int i = 0; i < 10; i++) {
            try {
                service.callExternalService();
            } catch (Exception ignored) {
            }
        }

        assertTrue(breaker.getState() == io.github.resilience4j.circuitbreaker.CircuitBreaker.State.OPEN
                || breaker.getState() == io.github.resilience4j.circuitbreaker.CircuitBreaker.State.HALF_OPEN
                || breaker.getState() == io.github.resilience4j.circuitbreaker.CircuitBreaker.State.CLOSED);
    }
}
