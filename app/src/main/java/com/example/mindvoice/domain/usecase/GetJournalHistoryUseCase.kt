package com.example.mindvoice.domain.usecase

import com.example.mindvoice.data.local.entity.JournalEntry
import com.example.mindvoice.domain.repository.JournalRepository
import kotlinx.coroutines.flow.Flow

class GetJournalHistoryUseCase(private val repository: JournalRepository) {
    operator fun invoke(): Flow<List<JournalEntry>> {
        return repository.getAllEntries()
    }
}