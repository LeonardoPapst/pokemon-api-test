package com.example.pokemonapitest.repository.interfaces;

import com.example.pokemonapitest.model.PokemonListResponse;
import reactor.core.publisher.Mono;

public interface IPokemonRepository {
    Mono<PokemonListResponse> GetPokemonPagination(int start, int limit);
}
