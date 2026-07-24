package com.example.rickandmorty_practice.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty_practice.domain.repository.CharacterRepository
import com.example.rickandmorty_practice.presentation.CharacterUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CharacterListViewModel(private val repository: CharacterRepository): ViewModel() {

    private  val _uiState = MutableStateFlow<CharacterUiState>(CharacterUiState.Loading)
    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    init {
        loadCharacters()
    }

    private fun loadCharacters(){
        viewModelScope.launch {
            _uiState.value = CharacterUiState.Loading

            repository.getAllCharacters()
                .onSuccess { characters ->
                    _uiState.value = CharacterUiState.Success(characters)
                }
                .onFailure { error ->
                    _uiState.value = CharacterUiState.Error(error.message ?: "Unknown error")
                }
        }
    }
}