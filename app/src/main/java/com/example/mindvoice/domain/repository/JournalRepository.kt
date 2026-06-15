package com.example.mindvoice.domain.repository

import com.example.mindvoice.data.local.entity.JournalEntry
import com.example.mindvoice.domain.model.AiAnalysis
import kotlinx.coroutines.flow.Flow

interface JournalRepository {
    fun getAllEntries(): Flow<List<JournalEntry>>
    suspend fun getEntryById(id: Long): JournalEntry?
    suspend fun saveEntry(entry: JournalEntry): Long
    suspend fun analyzeText(text: String): Result<AiAnalysis>
}