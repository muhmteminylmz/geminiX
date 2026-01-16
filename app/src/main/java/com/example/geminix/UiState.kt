package com.example.geminix

import com.example.geminix.data.api.TweetResult

/**
 * A sealed hierarchy describing the state of the text generation.
 */
sealed interface UiState {

    /**
     * Empty state when the screen is first shown
     */
    object Initial : UiState

    /**
     * Still loading
     */
    object Loading : UiState

    /**
     * Text has been generated
     */
    data class Success(val outputText: String) : UiState

    /**
     * There was an error generating text
     */

    data class Error(val errorMessage: String) : UiState

    data class TweetLoaded(
        val text: String,
        val mediaUrl: String?
    ) : UiState

    data class AnalysisSuccess(
        val tweet: TweetResult,
        val analysis: String
    ) : UiState
}