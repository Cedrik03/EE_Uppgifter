package org.example.ee_uppgifter.services;

import org.example.ee_uppgifter.model.Duck;
import reactor.core.publisher.Mono;

public interface DuckService {
    Mono<Duck> getRandomDuck();
}
