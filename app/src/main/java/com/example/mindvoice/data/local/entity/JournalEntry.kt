package com.example.mindvoice.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "journal_entries")
data class JournalEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val transcription: String,
    val emotion: String,
    val sentiment: String,
    val stressLevel: String,
    val summary: String,
    val suggestion: String,
    val timestamp: Long = System.currentTimeMillis()
)