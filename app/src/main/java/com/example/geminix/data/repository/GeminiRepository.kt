package com.example.geminix.data.repository

import android.graphics.Bitmap
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content

class GeminiRepository(
    private val generativeModel: GenerativeModel
) {

    suspend fun analyzeText(text: String): String {
        val response = generativeModel.generateContent(
            content {
                text(text)
                text("Bu metni analiz et.")
            }
        )
        return response.text ?: "Boş çıktı"
    }

    suspend fun analyzeImage(bitmap: Bitmap): String {
        val response = generativeModel.generateContent(
            content {
                image(bitmap)
                text("Bu görüntüyü analiz et.")
            }
        )
        return response.text ?: "Boş çıktı"
    }

    suspend fun analyzeTextAndImage(text: String, bitmap: Bitmap): String {
        val response = generativeModel.generateContent(
            content {
                text(text)
                image(bitmap)
                text("Bu tweet içeriğini ve görüntüsünü birlikte analiz et.")
            }
        )
        return response.text ?: "Boş çıktı"
    }

    suspend fun analyzeWithCustomPrompt(
        userPrompt: String,
        text: String? = null,
        bitmap: Bitmap? = null
    ): String {
        val response = generativeModel.generateContent(
            content {
                text?.let { text(it) }
                bitmap?.let { image(it) }
                text(userPrompt)
            }
        )
        return response.text ?: "Boş çıktı"
    }

}
