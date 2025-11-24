package com.example.pokemonapitest.service;

import com.example.pokemonapitest.model.PokemonModel;
import com.example.pokemonapitest.repository.interfaces.IPokemonRepository;
import com.example.pokemonapitest.service.interfaces.IPokemonService;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@Service
public class PokemonService implements IPokemonService {
    private final IPokemonRepository pokemonRepository;
    private final WebClient webClient;

    public PokemonService(IPokemonRepository pokemonRepository, WebClient webClient) {
        this.pokemonRepository = pokemonRepository;
        this.webClient = webClient;
    }

    @Override
    public Flux<PokemonModel> GetAllPokemons() {
        return loadPage(0, 100);
    }

    private Flux<PokemonModel> loadPage(int offset, int limit) {
        return pokemonRepository.GetPokemonPagination(offset, limit)
                .flatMapMany(response -> {

                    // Se a página for nula ou vazia → parar recursão
                    if (response == null || response.getResults() == null || response.getResults().isEmpty()) {
                        return Flux.empty();
                    }

                    Flux<PokemonModel> current = Flux.fromIterable(response.getResults());

                    // Se não houver next → só retorna a página atual
                    if (response.getNext() == null) {
                        return current;
                    }

                    // Se tem next → retorna atual + próxima página (recursivo)
                    return current.concatWith(loadPage(offset + limit, limit));
                });
    }

}
