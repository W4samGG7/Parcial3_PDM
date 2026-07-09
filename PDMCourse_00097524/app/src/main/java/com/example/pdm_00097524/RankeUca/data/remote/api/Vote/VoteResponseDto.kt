package com.example.pdm_00097524.RankeUca.data.remote.api.Vote

import kotlinx.serialization.Serializable

@Serializable
data class VoteResponseDto(
    val updated: List<UpdateOptionDto>
)

@Serializable
data class UpdateOptionDto(

    val id: Int,
    val questionID: Int,
    val votes: Int
)