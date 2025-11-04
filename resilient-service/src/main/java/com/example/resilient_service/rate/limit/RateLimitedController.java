package com.example.resilient_service.rate.limit;

import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RateLimitedController {

    @GetMapping("/rate-limited")
    @RateLimiter(name = "rateLimiterApi", fallbackMethod = "rateLimiterFallback")
    public ResponseEntity<String> limitedEndpoint() {
        System.out.println("Request accepted at " + System.currentTimeMillis());
        return ResponseEntity.ok("Request processed successfully!");
    }

    public ResponseEntity<String> rateLimiterFallback(RequestNotPermitted ex) {
        return ResponseEntity
                .status(HttpStatus.TOO_MANY_REQUESTS)
                .body("Too many requests - please try again later.");
    }
}
