package com.example.resilient_service.rate.limit;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class RateLimitingTest {

    @Value("${resilience4j.ratelimiter.instances.rateLimiterApi.limit-for-period}")
    private int limitForPeriod;

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testRateLimiting() throws Exception {
        System.out.println("Configured rate limit = " + limitForPeriod);

        for (int i = 1; i <= limitForPeriod; i++) {
            mockMvc.perform(get("/rate-limited"))
                    .andExpect(status().isOk());
        }

        mockMvc.perform(get("/rate-limited"))
                .andExpect(status().is(429));
    }
}
