package org.example.ee_uppgifter.services;

import org.example.ee_uppgifter.model.Duck;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service // markerar klassen som ett Spring managed bean
@Primary // om det finns flera implementeringar av Interfacet DuckService, kommer denna används som standard”
public class DefaultDuckService implements DuckService {

    private final WebClient duckWebClient;

    public DefaultDuckService(WebClient duckWebClient) {
        this.duckWebClient = duckWebClient;
    }

    @Override
    public Mono<Duck> getRandomDuck() {
        return duckWebClient
                .get()
                .retrieve()
                .bodyToMono(Duck.class);
    }
}
// service-lagret ansvarar för logiken mellan controllern och APIet