package com.example.geminix

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.geminix.Factory.TweetViewModelFactory
import com.example.geminix.UseCases.GeminiTwitterUseCase
import com.example.geminix.data.api.TweetResult
import com.example.geminix.data.enums.AnalysisType
import com.example.geminix.ui.components.AnalysisResult
import com.example.geminix.ui.components.AnalysisTypeDialog
import com.example.geminix.ui.components.CustomPromptDialog
import com.example.geminix.ui.components.ErrorMessage
import com.example.geminix.ui.components.LoadingIndicator
import com.example.geminix.ui.components.TweetContent
import com.example.geminix.ui.components.TweetUrlInput

@Composable
fun TweetScreen(
    useCase: GeminiTwitterUseCase
) {
    val viewModel: TweetViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
        factory = TweetViewModelFactory(useCase)
    )

    val uiState by viewModel.uiState.collectAsState()

    var tweetUrl by remember { mutableStateOf("") }
    var showTypeDialog by remember { mutableStateOf(false) }
    var showPromptDialog by remember { mutableStateOf(false) }
    var userPrompt by remember { mutableStateOf("") }

    val tweetToShow = when (val state = uiState) {
        is UiState.TweetLoaded -> TweetResult(
            text = state.text,
            mediaUrl = state.mediaUrl
        )
        is UiState.AnalysisSuccess -> state.tweet
        else -> null
    }

    // Analiz sonucu
    val analysisLines = remember(uiState) {
        (uiState as? UiState.AnalysisSuccess)?.analysis?.lines().orEmpty()
    }


    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("geminiX", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.error) }

        tweetToShow?.let { t ->
            item { TweetContent(tweet = t, onAnalyzeClick = { showTypeDialog = true }) }
        }

        item {
            TweetUrlInput(
                url = tweetUrl,
                onUrlChange = { tweetUrl = it },
                onLoadClick = {
                    if (tweetUrl.contains("/status/")) viewModel.loadTweetPreview(tweetUrl)
                }
            )
        }

        if (uiState is UiState.Loading) item { LoadingIndicator() }

        if (analysisLines.isNotEmpty()) item { AnalysisResult(analysisLines) }

        if (uiState is UiState.Error) item { ErrorMessage((uiState as UiState.Error).errorMessage) }
    }

    if (showTypeDialog) {
        AnalysisTypeDialog(
            onDismiss = { showTypeDialog = false },
            onSelect = { type ->
                showTypeDialog = false
                viewModel.analyzeTweet(type)
            },
            onCustomPrompt = {
                showTypeDialog = false
                showPromptDialog = true
            }
        )
    }

    if (showPromptDialog) {
        CustomPromptDialog(
            userPrompt = userPrompt,
            onPromptChange = { userPrompt = it },
            onConfirm = {
                showPromptDialog = false
                viewModel.analyzeTweetForUserPrompt(AnalysisType.CUSTOM, userPrompt)
                userPrompt = ""
            },
            onDismiss = {
                showPromptDialog = false
                userPrompt = ""
            }
        )
    }
}