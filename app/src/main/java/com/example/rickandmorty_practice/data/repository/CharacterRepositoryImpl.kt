package com.example.rickandmorty_practice.data.repository

import com.example.rickandmorty_practice.data.RickAndMortyApi
import com.example.rickandmorty_practice.data.safeApiCall
import com.example.rickandmorty_practice.domain.model.Character
import com.example.rickandmorty_practice.domain.repository.CharacterRepository

class CharacterRepositoryImpl(private val api: RickAndMortyApi): CharacterRepository {
    override suspend fun getAllCharacters(): Result<List<Character>> {
        return safeApiCall {
            val response = api.getCharacters()
            response.results.map { dto -> dto.toDomain() }
        }
    }
}