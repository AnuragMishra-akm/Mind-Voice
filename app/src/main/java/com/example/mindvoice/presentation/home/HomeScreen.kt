package com.example.mindvoice.presentation.home

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.mindvoice.MindVoiceApp

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    voiceToTextParser: VoiceToTextParser,
    onNavigateToResult: () -> Unit,
    onNavigateToHistory: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val voiceState by voiceToTextParser.state.collectAsState()
    val context = LocalContext.current

    var hasRecordPermission by remember {
        mutableStateOf(false)
    }

    val recordAudioLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            hasRecordPermission = isGranted
        }
    )

    LaunchedEffect(key1 = true) {
        recordAudioLauncher.launch(Manifest.permission.RECORD_AUDIO)
    }

    LaunchedEffect(voiceState.spokenText) {
        if (voiceState.spokenText.isNotBlank()) {
            viewModel.onTranscriptionChanged(voiceState.spokenText)
        }
    }

    LaunchedEffect(state.isAnalysisComplete) {
        if (state.isAnalysisComplete) {
            onNavigateToResult()
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
        Text(text = "Mind Voice", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onNavigateToHistory,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) {
            Text(text = "View History")
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (hasRecordPermission) {
                    if (voiceState.isSpeaking) {
                        voiceToTextParser.stopListening()
                    } else {
                        voiceToTextParser.startListening()
                    }
                } else {
                    recordAudioLauncher.launch(Manifest.permission.RECORD_AUDIO)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = if (voiceState.isSpeaking) "Stop Recording" else "Record Journal")
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = state.transcription,
            onValueChange = { viewModel.onTranscriptionChanged(it) },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            label = { Text("Transcription Preview") },
            placeholder = { Text("Your voice journal will appear here...") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (state.isLoading) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = { viewModel.analyzeAndSave() },
                modifier = Modifier.fillMaxWidth(),
                enabled = state.transcription.isNotBlank()
            ) {
                Text(text = "Analyze with AI")
            }
        }

        state.error?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }
        
        voiceState.error?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Voice Error: $it", color = MaterialTheme.colorScheme.error)
        }
    }
}
}