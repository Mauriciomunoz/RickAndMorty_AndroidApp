package com.example.rickandmorty_practice.domain.repository

import com.example.rickandmorty_practice.domain.model.Character

interface CharacterRepository {
    suspend fun getAllCharacters(): Result<List<Character>>
}