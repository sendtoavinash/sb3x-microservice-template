package com.avinash.template.controller;

import com.avinash.template.service.AsyncService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class ReactiveController {

    private final AsyncService asyncService;

    @GetMapping("/data/{id}")
    public Mono<String> getData(@PathVariable String id) {
        return asyncService.fetchDataAsync(id);
    }

    @PostMapping("/process")
    public Mono<String> processData(@RequestBody String payload) {
        return asyncService.processAsync(payload);
    }
}
