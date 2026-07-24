package com.example.rickandmorty_practice.data.model

import com.example.rickandmorty_practice.domain.model.Character
import com.squareup.moshi.JsonClass

data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val image: String
) {
    fun toDomain(): Character {
        return Character(
            id = id,
            name = name,
            status = status,
            species = species,
            imageUrl = image
        )
    }
}

@JsonClass(generateAdapter = true)
data class CharacterResponseDto(
    val results: List<CharacterDto>
)