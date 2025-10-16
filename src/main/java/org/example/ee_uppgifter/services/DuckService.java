package org.example.ee_uppgifter.services;

import org.example.ee_uppgifter.model.Duck;
import reactor.core.publisher.Mono;
// Interfacet definerar metoderna som ska finas i tjänsten
public interface DuckService {
    Mono<Duck> getRandomDuck();
}
