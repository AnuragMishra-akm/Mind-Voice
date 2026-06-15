package com.example.mindvoice.data.repository

import com.example.mindvoice.data.local.dao.JournalDao
import com.example.mindvoice.data.local.entity.JournalEntry
import com.example.mindvoice.domain.model.AiAnalysis
import com.example.mindvoice.domain.repository.JournalRepository
import com.google.ai.client.generativeai.GenerativeModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

class JournalRepositoryImpl(
    private val journalDao: JournalDao,
    private val apiKey: String
) : JournalRepository {

    private val generativeModel = GenerativeModel(
        modelName = "gemini-2.5-flash",
        apiKey = apiKey
    )

    private val json = Json { ignoreUnknownKeys = true }

    override fun getAllEntries(): Flow<List<JournalEntry>> = journalDao.getAllEntries()

    override suspend fun getEntryById(id: Long): JournalEntry? = withContext(Dispatchers.IO) {
        journalDao.getEntryById(id)
    }

    override suspend fun saveEntry(entry: JournalEntry): Long = withContext(Dispatchers.IO) {
        journalDao.insertEntry(entry)
    }

    override suspend fun analyzeText(text: String): Result<AiAnalysis> {
        return try {
            val prompt = """
                Analyze the following voice journal text and provide a structured JSON response.
                
                Fields:
                - emotion: Primary emotion (e.g., Happy, Sad, Anxious, etc.)
                - sentiment: Overall sentiment (Positive, Negative, Neutral)
                - stressLevel: Stress indicators (Low, Moderate, High)
                - summary: A brief emotional summary
                - suggestion: A simple AI-generated suggestion for the user
                
                Text: "$text"
                
                Return ONLY the JSON object.
            """.trimIndent()

            val response = generativeModel.generateContent(prompt)
            val responseText = response.text ?: throw Exception("Empty response from AI")
            
            // Extract JSON from the response text
            val jsonRegex = Regex("""\{.*\}""", RegexOption.DOT_MATCHES_ALL)
            val finalJson = jsonRegex.find(responseText)?.value?.trim() ?: responseText.trim()
            
            val analysis = json.decodeFromString<AiAnalysis>(finalJson)
            Result.success(analysis)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}