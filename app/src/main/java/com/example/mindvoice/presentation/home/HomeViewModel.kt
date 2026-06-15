package com.example.mindvoice.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.mindvoice.data.local.entity.JournalEntry
import com.example.mindvoice.domain.model.AiAnalysis
import com.example.mindvoice.domain.usecase.AnalyzeJournalUseCase
import com.example.mindvoice.domain.usecase.SaveJournalUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val analyzeJournalUseCase: AnalyzeJournalUseCase,
    private val saveJournalUseCase: SaveJournalUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    fun onTranscriptionChanged(text: String) {
        _state.update { it.copy(transcription = text) }
    }

    fun analyzeAndSave() {
        val text = _state.value.transcription
        if (text.isBlank()) {
            _state.update { it.copy(error = "Transcription is empty") }
            return
        }

        _state.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            analyzeJournalUseCase(text)
                .onSuccess { analysis ->
                    val entry = JournalEntry(
                        transcription = text,
                        emotion = analysis.emotion,
                        sentiment = analysis.sentiment,
                        stressLevel = analysis.stressLevel,
                        summary = analysis.summary,
                        suggestion = analysis.suggestion
                    )
                    val id = saveJournalUseCase(entry)
                    _state.update { 
                        it.copy(
                            isLoading = false, 
                            analysisResult = analysis, 
                            isAnalysisComplete = true,
                            savedEntryId = id
                        ) 
                    }
                }
                .onFailure { error ->
                    _state.update { it.copy(isLoading = false, error = error.localizedMessage ?: "Analysis failed") }
                }
        }
    }

    fun resetAnalysis() {
        _state.update { HomeState() }
    }

    class Factory(
        private val analyzeJournalUseCase: AnalyzeJournalUseCase,
        private val saveJournalUseCase: SaveJournalUseCase
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HomeViewModel(analyzeJournalUseCase, saveJournalUseCase) as T
        }
    }
}

data class HomeState(
    val transcription: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val analysisResult: AiAnalysis? = null,
    val isAnalysisComplete: Boolean = false,
    val savedEntryId: Long? = null
)