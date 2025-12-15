package com.example.demo;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

    private final Counter requestCounter;

    public DemoApplication(MeterRegistry registry) {
        requestCounter = Counter.builder("http_requests_total")
                .description("Total HTTP requests")
                .register(registry);
    }

    @GetMapping("/")
    public String home() {
        requestCounter.increment();
        return "Hello Prometheus";
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
