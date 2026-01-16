package com.example.geminix.Factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.geminix.TweetViewModel
import com.example.geminix.UseCases.GeminiTwitterUseCase

class TweetViewModelFactory(
    private val useCase: GeminiTwitterUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TweetViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TweetViewModel(useCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}