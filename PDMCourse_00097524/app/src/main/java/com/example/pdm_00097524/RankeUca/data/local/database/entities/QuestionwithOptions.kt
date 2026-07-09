package com.example.pdm_00097524.RankeUca.data.local.database.entities

import androidx.room.Embedded
import androidx.room.Relation
import com.example.pdm_00097524.RankeUca.data.model.Question
import com.example.pdm_00097524.RankeUca.data.model.QuestionAndOptions

data class QuestionwithOptions(
    @Embedded val question: QuestionEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "questionId"
    )
    val options: List<OptionEntity>
)

fun QuestionwithOptions.toModel(): Question{
    return Question(
        id = question.id,
        title = question.title,
        optionCount = options.size
    )
}

fun QuestionwithOptions.toModel2(): QuestionAndOptions {
    return QuestionAndOptions(
        question = question.toModel(),
        options = options.map { it ->
            it.toModel()
        }
    )
}