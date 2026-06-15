package com.example.mindvoice.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.mindvoice.data.local.entity.JournalEntry
import com.example.mindvoice.domain.usecase.GetJournalByIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailViewModel(
    private val getJournalByIdUseCase: GetJournalByIdUseCase,
    private val entryId: Long
) : ViewModel() {

    private val _entry = MutableStateFlow<JournalEntry?>(null)
    val entry: StateFlow<JournalEntry?> = _entry.asStateFlow()

    init {
        loadEntry()
    }

    private fun loadEntry() {
        viewModelScope.launch {
            _entry.value = getJournalByIdUseCase(entryId)
        }
    }

    class Factory(
        private val getJournalByIdUseCase: GetJournalByIdUseCase,
        private val entryId: Long
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return DetailViewModel(getJournalByIdUseCase, entryId) as T
        }
    }
}