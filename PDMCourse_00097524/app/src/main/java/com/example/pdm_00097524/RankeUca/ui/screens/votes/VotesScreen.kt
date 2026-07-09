package com.example.pdm_00097524.RankeUca.ui.screens.votes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pdm_00097524.RankeUca.ui.components.QuestionCard
import com.example.pdm_00097524.RankeUca.ui.components.QuestionwithOptions

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VoteScreen(
    viewModel: VotesViewModel = viewModel(factory = VotesViewModel.Factory)
){
    val questions by viewModel.questions.collectAsStateWithLifecycle()
    val options by viewModel.questions.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsState()
    val refresh by viewModel.refreshing.collectAsState()

    if (error != null){
        Scaffold(
            topBar = {
                TopAppBar(
                    colors = topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.primary,
                    ),
                    title = { Text("Administrar opciones") },
                )
            }
        ) { paddingValues ->
            Column(modifier =
                Modifier.padding(paddingValues).padding(16.dp).background(Color.White),
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "${error}")
                Button(onClick = {
                    viewModel.refreshQuestions()
                }) {
                    Text(
                        text = "Reintentar",
                        color = Color.Cyan
                    )
                }
            }
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        topBar = {
            TopAppBar(
                title = { Text("Votos") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(items = questions, key = { it.id }) { question ->

//                    QuestionwithOptions(
//                        question = question.id,
//                        options = viewModel.
//                    ) { }
//
//                    QuestionCard(
//                        question, onDelete = { viewModel.deleteQuestion(question) },
//                        onClick = { navigateToDetail(question.id) },
//                        onEdit = {
//                            editQuestion = question
//                            showSheet = true
//                        }
//                    )
                }
            }
        }
    }
}