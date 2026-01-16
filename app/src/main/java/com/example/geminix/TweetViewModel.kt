package com.example.geminix

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.geminix.UseCases.GeminiTwitterUseCase
import com.example.geminix.data.api.TweetResult
import com.example.geminix.data.enums.AnalysisType
import com.example.geminix.data.repository.PostRepository
import com.example.geminix.util.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.geminix.BuildConfig

class TweetViewModel(
    private val useCase: GeminiTwitterUseCase,
) : ViewModel() {

    private val repository = PostRepository(
        api = RetrofitClient.xApiService
    )

    private var cachedTweet: TweetResult? = null

    private val _uiState: MutableStateFlow<UiState> =
        MutableStateFlow(UiState.Initial)

    val uiState: StateFlow<UiState> =
        _uiState.asStateFlow()


    private fun extractTweetId(url: String): String {
        var fixedUrl = url.trim()

        if (!fixedUrl.startsWith("http")) {
            fixedUrl = "https://$fixedUrl"
        }

        return fixedUrl
            .substringAfter("/status/")
            .substringBefore("?")
    }

    fun analyzeTweet(
        type: AnalysisType,
    ) {
        val tweet = cachedTweet
            ?: run {
                _uiState.value = UiState.Error("Tweet yüklenmedi")
                return
            }

        _uiState.value = UiState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = useCase.execute(tweet, type)
                _uiState.value = UiState.AnalysisSuccess(tweet,result)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Hata")
            }
        }
    }

    fun analyzeTweetForUserPrompt(
        type: AnalysisType,
        userPrompt: String
    ) {
        val tweet = cachedTweet
            ?: run {
                _uiState.value = UiState.Error("Tweet yüklenmedi")
                return
            }

        _uiState.value = UiState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val result = useCase.execute(tweet, type, userPrompt)
                _uiState.value = UiState.AnalysisSuccess(tweet,result)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Hata")
            }
        }
    }

    fun loadTweetPreview(url: String) {
        _uiState.value = UiState.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val tweetId = extractTweetId(url)

                val tweet = repository.getTweet(
                    tweetId,
                    "Bearer ${BuildConfig.TWITTER_BEARER}"
                )


                if (tweet != null) {
                    cachedTweet = tweet
                    _uiState.value = UiState.TweetLoaded(tweet.text, tweet.mediaUrl)
                } else {
                    _uiState.value = UiState.Error("Tweet yok")
                }

            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Hata")
            }
        }
    }

}