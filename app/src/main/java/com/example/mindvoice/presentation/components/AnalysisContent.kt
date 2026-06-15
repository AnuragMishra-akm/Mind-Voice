package com.example.mindvoice.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AnalysisContent(
    transcription: String?,
    emotion: String,
    sentiment: String,
    stressLevel: String,
    summary: String,
    suggestion: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        if (transcription != null) {
            Text(text = "Transcription", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(text = transcription, style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(16.dp))
        }

        AnalysisCard(label = "Emotion", value = emotion)
        AnalysisCard(label = "Sentiment", value = sentiment)
        AnalysisCard(label = "Stress Level", value = stressLevel)
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(text = "AI Summary", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text(text = summary, style = MaterialTheme.typography.bodyMedium)
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(text = "AI Suggestion", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Text(text = suggestion, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun AnalysisCard(label: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, fontWeight = FontWeight.Bold)
            Text(text = value)
        }
    }
}