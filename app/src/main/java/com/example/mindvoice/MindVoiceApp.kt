package com.example.mindvoice

import android.app.Application
import com.example.mindvoice.data.local.database.AppDatabase
import com.example.mindvoice.data.repository.JournalRepositoryImpl
import com.example.mindvoice.domain.repository.JournalRepository

class MindVoiceApp : Application() {
    
    val database by lazy { AppDatabase.getDatabase(this) }
    
    val repository: JournalRepository by lazy {
        JournalRepositoryImpl(database.journalDao(), BuildConfig.GEMINI_API_KEY)
    }
}