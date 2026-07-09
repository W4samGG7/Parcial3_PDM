package com.example.pdm_00097524.RankeUca.data.remote.api.Vote

import kotlinx.serialization.Serializable

@Serializable
data class VoteRequestDto(
    val votes: List<VoteItemDto>
)

@Serializable
data class VoteItemDto(
    val questionId: Int,
    val optionId: Int
)