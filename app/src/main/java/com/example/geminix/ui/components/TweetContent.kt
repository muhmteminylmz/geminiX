package com.example.geminix.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.geminix.data.api.TweetResult
import com.example.geminix.ui.components.TweetImage

@Composable
fun TweetContent(tweet: TweetResult, onAnalyzeClick: () -> Unit) {
    Column {
        Text("Tweet:", style = MaterialTheme.typography.titleMedium)
        Text(tweet.text, style = MaterialTheme.typography.bodyMedium)

        tweet.mediaUrl?.let {
            Spacer(Modifier.height(8.dp))
            TweetImage(it)
        }

        Spacer(Modifier.height(8.dp))
        Button(onClick = onAnalyzeClick, modifier = Modifier.fillMaxWidth()) {
            Text("Analiz Et")
        }
    }
}

@Composable
fun TweetUrlInput(url: String, onUrlChange: (String) -> Unit, onLoadClick: () -> Unit) {
    Column {
        OutlinedTextField(
            value = url,
            onValueChange = onUrlChange,
            label = { Text("Tweet URL Yapıştır") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(Modifier.height(8.dp))
        Button(onClick = onLoadClick, modifier = Modifier.fillMaxWidth()) {
            Text("Tweet’i Getir")
        }
    }
}

@Composable
fun AnalysisResult(analysisLines: List<String>) {
    Column {
        Text("Gemini Analizi:",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(Modifier.height(4.dp))
        analysisLines.forEach { line ->
            Text(line, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
fun LoadingIndicator() {
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorMessage(message: String) {
    Text(message, color = MaterialTheme.colorScheme.error)
}
