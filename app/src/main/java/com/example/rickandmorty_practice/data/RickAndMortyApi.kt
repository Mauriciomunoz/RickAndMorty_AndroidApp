package com.example.rickandmorty_practice.data

import com.example.rickandmorty_practice.data.model.CharacterResponseDto
import retrofit2.http.GET

interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacters(): CharacterResponseDto
}