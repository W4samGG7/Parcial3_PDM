package com.example.pdm_00097524.RankeUca.data.remote.api.option

import com.example.pdm_00097524.RankeUca.data.local.database.entities.OptionEntity
import kotlinx.serialization.Serializable

@Serializable
data class OptionwithVotesDto(
    val id: Int,
    val value: String,
    val votes: Int
)

fun OptionwithVotesDto.toEntity(questionId: Int): OptionEntity {
    return OptionEntity(
        id = id,
        value = value,
        votes = votes,
        questionId = questionId,
        imageUrl = null
    )
}