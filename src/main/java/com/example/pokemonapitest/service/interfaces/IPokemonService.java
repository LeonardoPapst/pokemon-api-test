package com.example.pokemonapitest.service.interfaces;

import com.example.pokemonapitest.model.PokemonModel;
import reactor.core.publisher.Flux;

public interface IPokemonService {
    Flux<PokemonModel> GetAllPokemons();
}
