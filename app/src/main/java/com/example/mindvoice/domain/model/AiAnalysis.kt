package com.example.mindvoice.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class AiAnalysis(
    val emotion: String,
    val sentiment: String,
    val stressLevel: String,
    val summary: String,
    val suggestion: String
)