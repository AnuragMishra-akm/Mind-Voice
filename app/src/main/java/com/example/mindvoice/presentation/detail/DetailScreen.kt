package com.example.mindvoice.presentation.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.mindvoice.presentation.components.AnalysisContent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    viewModel: DetailViewModel,
    onBack: () -> Unit
) {
    val entry by viewModel.entry.collectAsState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        topBar = {
            TopAppBar(
                title = { Text("Entry Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        entry?.let {
            androidx.compose.foundation.layout.Box(modifier = Modifier.padding(padding)) {
                AnalysisContent(
                    transcription = it.transcription,
                    emotion = it.emotion,
                    sentiment = it.sentiment,
                    stressLevel = it.stressLevel,
                    summary = it.summary,
                    suggestion = it.suggestion
                )
            }
        } ?: androidx.compose.material3.Text(
            text = "Loading...",
            modifier = Modifier.padding(padding)
        )
    }
}