package com.example.pokemonapitest.controller;

import com.example.pokemonapitest.dto.PokemonResponse;
import com.example.pokemonapitest.service.interfaces.IPokemonService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {
    private final IPokemonService pokemonService;
    public PokemonController(IPokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }
    @GetMapping
    public Mono<PokemonResponse> ListPokemon() {
        return pokemonService.GetAllPokemons()
                .collectList() // Flux -> List
                .map(PokemonResponse::new);
    }

}
