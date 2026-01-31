package com.avinash.template.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.micrometer.observation.annotation.Observed;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
@RequiredArgsConstructor
@Slf4j
public class AsyncService {

    private final WebClient webClient;

    @CircuitBreaker(name = "externalService", fallbackMethod = "fallbackFetch")
    @Observed(name = "async.fetch")
    public Mono<String> fetchDataAsync(String id) {
        return Mono.just("Data for " + id)
                .delayElement(Duration.ofMillis(100))
                .doOnSuccess(data -> log.info("Fetched data for id: {}", id));
    }

    @Observed(name = "async.process")
    public Mono<String> processAsync(String payload) {
        return Mono.just(payload)
                .delayElement(Duration.ofMillis(100))
                .map(String::toUpperCase)
                .doOnSuccess(result -> log.info("Processed payload"));
    }

    private Mono<String> fallbackFetch(String id, Exception ex) {
        log.error("Circuit breaker activated for id: {}", id, ex);
        return Mono.just("Fallback response for " + id);
    }
}
