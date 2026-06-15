package com.example.mindvoice.presentation.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.mindvoice.data.local.entity.JournalEntry
import com.example.mindvoice.domain.usecase.GetJournalHistoryUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class HistoryViewModel(
    private val getJournalHistoryUseCase: GetJournalHistoryUseCase
) : ViewModel() {

    val entries: StateFlow<List<JournalEntry>> = getJournalHistoryUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    class Factory(
        private val getJournalHistoryUseCase: GetJournalHistoryUseCase
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HistoryViewModel(getJournalHistoryUseCase) as T
        }
    }
}