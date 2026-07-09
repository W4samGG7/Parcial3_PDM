package com.example.pdm_00097524.RankeUca.ui.screens.votes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.pdm_00097524.RankeUca.RankeUcaApplication
import com.example.pdm_00097524.RankeUca.data.local.database.entities.QuestionwithOptions
import com.example.pdm_00097524.RankeUca.data.model.Option
import com.example.pdm_00097524.RankeUca.data.model.Question
import com.example.pdm_00097524.RankeUca.data.repositories.repositoryOfflineFirst.QuestionOfflineFirstRepository
import com.example.pdm_00097524.RankeUca.data.repositories.repositoryOfflineFirst.QuestionOfflineFirstRepositoryImpl
import com.example.pdm_00097524.RankeUca.ui.screens.questions.QuestionViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VotesViewModel (
    private val questionOfflineFirstRepository: QuestionOfflineFirstRepository,
): ViewModel() {

    val questions: StateFlow<List<Question>> =
        questionOfflineFirstRepository.getQuestions()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    private val _refreshing = MutableStateFlow<Boolean>(false)

    val refreshing = _refreshing.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)

    val error = _error.asStateFlow()

    private val _optionsFiltered = MutableStateFlow<List<Option>>(emptyList())

    val optionsFiltered = _optionsFiltered.asStateFlow()

    init {
        refreshQuestions()
    }


    val options: StateFlow<List<Option>> =
        questionOfflineFirstRepository.getAllOptions()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )


    fun refreshQuestions(){
        viewModelScope.launch {
            _error.value = null
            _refreshing.value = true

            questionOfflineFirstRepository.refreshParcial3()
                .onSuccess {

                }
                .onFailure { error ->
                    _error.value = "Error al cargar "
                }

            _refreshing.value = false

        }
    }


    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as RankeUcaApplication
                VotesViewModel(app.appProvider.provideQuestionOfflineFirstRepository())
            }
        }
    }

//    fun getOptionsById(questionId: Int): List<Option>{
//        viewModelScope.launch {
//            _error.value = null
//            _refreshing.value = true
//
//            val Options: List<Option>
//
//             Options = questionOfflineFirstRepository.refreshQuestionOptions2(questionId)
//
//
//
//            _refreshing.value = false
//
//        }
//    }

}