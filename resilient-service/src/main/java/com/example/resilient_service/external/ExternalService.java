package com.example.resilient_service.external;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExternalService {

    @GetMapping("/external/error")
    public ResponseEntity<String> error() {
        return ResponseEntity.status(500).body("Service unavailable");
    }

    @GetMapping("/external/unstable")
    public ResponseEntity<String> unstable() {
        if(Math.random() > 0.5){
            return ResponseEntity.status(500).body("Service unavailable");
        }
        return ResponseEntity.status(200).body("Success");
    }
}
