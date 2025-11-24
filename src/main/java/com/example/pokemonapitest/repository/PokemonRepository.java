package com.example.pokemonapitest.repository;

import com.example.pokemonapitest.model.PokemonListResponse;
import com.example.pokemonapitest.repository.interfaces.IPokemonRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Repository
public class PokemonRepository implements IPokemonRepository {
    private final WebClient webClient;
    public PokemonRepository(WebClient webClient) {
        this.webClient = webClient;
    }
    @Override
    public Mono<PokemonListResponse> GetPokemonPagination(int start, int limit) {
        return webClient
                .get()
                .uri(uriBuilder ->
                        uriBuilder
                                .scheme("https")
                                .host("pokeapi.co")
                                .path("/api/v2/pokemon")
                                .queryParam("limit", limit)
                                .queryParam("offset", start)
                                .build()
                )
                .retrieve()
                .bodyToMono(PokemonListResponse.class);
    }
}
