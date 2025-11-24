package com.example.pokemonapitest.dto;

import com.example.pokemonapitest.model.PokemonModel;

import java.util.List;

public class PokemonResponse {
    private List<PokemonModel> pokemons;

    public PokemonResponse(List<PokemonModel> pokemons) {
        this.pokemons = pokemons;
    }

    public List<PokemonModel> getPokemons() {
        return pokemons;
    }
}
