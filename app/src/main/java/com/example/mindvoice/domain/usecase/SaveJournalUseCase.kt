package com.example.mindvoice.domain.usecase

import com.example.mindvoice.data.local.entity.JournalEntry
import com.example.mindvoice.domain.repository.JournalRepository

class SaveJournalUseCase(private val repository: JournalRepository) {
    suspend operator fun invoke(entry: JournalEntry): Long {
        return repository.saveEntry(entry)
    }
}