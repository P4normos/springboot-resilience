package com.example.resilient_service.retry;

import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RetryController {

    private final RestTemplate restTemplate;

	public RetryController(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

    @GetMapping("/retry/error")
    @Retry(name = "retryApi", fallbackMethod = "fallbackRetry")
    public String retryError() {
        System.out.println("Calling external API...");
        return restTemplate.getForObject("http://localhost:8080/external/error", String.class);
    }

    @GetMapping("/retry/unstable")
    @Retry(name = "retryApi", fallbackMethod = "fallbackRetry")
    public String retryUnstable() {
        System.out.println("Calling external API...");
        return restTemplate.getForObject("http://localhost:8080/external/unstable", String.class);
    }

    private String fallbackRetry(Throwable t) {
        return "Fallback response";
    }
}
