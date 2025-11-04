package com.example.resilient_service.retry;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestTemplate;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@SpringBootTest
@AutoConfigureMockMvc
public class RetryTest {

    @MockitoBean
    private RestTemplate restTemplate;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testErrorRetry() throws Exception {
        when(restTemplate.getForObject(anyString(), eq(String.class)))
                .thenThrow(new RuntimeException("Service unavailable"));

        mockMvc.perform(get("/retry/error"));

        verify(restTemplate, times(5)).getForObject(anyString(), eq(String.class));
    }

    @RepeatedTest(10)
    void testUnstableRetry() throws Exception {
        when(restTemplate.getForObject(anyString(), eq(String.class)))
                .thenAnswer(invocation -> {
                    if (Math.random() > 0.5) {
                        throw new RuntimeException();
                    }
                    return "";
                });

        mockMvc.perform(get("/retry/unstable"));

        verify(restTemplate, atMost(5)).getForObject(anyString(), eq(String.class));
    }
}
