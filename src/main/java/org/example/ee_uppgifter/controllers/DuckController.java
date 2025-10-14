package org.example.ee_uppgifter.controllers;

import org.example.ee_uppgifter.model.Duck;
import org.example.ee_uppgifter.services.DuckService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class DuckController {

    private final DuckService duckService;

    public DuckController(DuckService duckService) {
        this.duckService = duckService;
    }

    @GetMapping("/duck")
    public Mono<ResponseEntity<Duck>> getRandomDuck() {
        return duckService.getRandomDuck()
                .map(ResponseEntity::ok);
    }
}
