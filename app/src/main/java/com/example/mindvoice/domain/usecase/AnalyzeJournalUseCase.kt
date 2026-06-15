package com.example.mindvoice.domain.usecase

import com.example.mindvoice.domain.model.AiAnalysis
import com.example.mindvoice.domain.repository.JournalRepository

class AnalyzeJournalUseCase(private val repository: JournalRepository) {
    suspend operator fun invoke(text: String): Result<AiAnalysis> {
        return repository.analyzeText(text)
    }
}