package com.example.geminix.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.geminix.data.enums.AnalysisType

@Composable
fun AnalysisTypeDialog(
    onDismiss: () -> Unit,
    onSelect: (AnalysisType) -> Unit,
    onCustomPrompt: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Analiz Türü") },
        text = { Text("Analiz tipini seçin") },
        confirmButton = {},
        dismissButton = {
            Column {
                Button(onClick = { onSelect(AnalysisType.TEXT) }) { Text("Sadece Metin") }
                Button(onClick = { onSelect(AnalysisType.IMAGE) }) { Text("Sadece Görüntü") }
                Button(onClick = { onSelect(AnalysisType.BOTH) }) { Text("Metin + Görüntü") }
                Button(onClick = { onCustomPrompt() }) { Text("Bir Prompt Gir") }
            }
        }
    )
}

@Composable
fun CustomPromptDialog(
    userPrompt: String,
    onPromptChange: (String) -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Özel Prompt") },
        text = {
            OutlinedTextField(
                value = userPrompt,
                onValueChange = onPromptChange,
                label = { Text("Prompt gir") },
                modifier = Modifier.fillMaxWidth(),
                maxLines = 4
            )
        },
        confirmButton = { Button(onClick = onConfirm) { Text("Analiz Et") } },
        dismissButton = { Button(onClick = onDismiss) { Text("İptal") } }
    )
}