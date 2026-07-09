package com.example.pdm_00097524.RankeUca.data.remote.api.question

import com.example.pdm_00097524.RankeUca.data.local.database.entities.QuestionEntity
import com.example.pdm_00097524.RankeUca.data.remote.api.option.OptionwithVotesDto
import kotlinx.serialization.Serializable

@Serializable
data class QuestionwithVotesDto(
    val id: Int,
    val text: String,
    val options: List<OptionwithVotesDto>
)

fun QuestionwithVotesDto.toEntity(): QuestionEntity {
    return QuestionEntity(
        id = id,
        title = text,
    )
}