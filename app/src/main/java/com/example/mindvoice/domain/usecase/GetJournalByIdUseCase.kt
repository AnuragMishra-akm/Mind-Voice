package com.example.mindvoice.domain.usecase

import com.example.mindvoice.data.local.entity.JournalEntry
import com.example.mindvoice.domain.repository.JournalRepository

class GetJournalByIdUseCase(private val repository: JournalRepository) {
    suspend operator fun invoke(id: Long): JournalEntry? {
        return repository.getEntryById(id)
    }
}