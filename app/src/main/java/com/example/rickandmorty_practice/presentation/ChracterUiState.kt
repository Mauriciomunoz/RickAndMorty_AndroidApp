package com.example.rickandmorty_practice.presentation

import com.example.rickandmorty_practice.domain.model.Character

sealed interface CharacterUiState {
    object Loading : CharacterUiState
    data class Success(val characters: List<Character>) : CharacterUiState
    data class Error(val message: String) : CharacterUiState
}