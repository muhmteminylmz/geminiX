package com.example.geminix.UseCases

import com.example.geminix.data.api.TweetResult
import com.example.geminix.data.enums.AnalysisType
import com.example.geminix.data.repository.GeminiRepository
import com.example.geminix.util.Utils.downloadImage

class GeminiTwitterUseCase(
    private val geminiRepository: GeminiRepository
) {

    suspend fun execute(
        tweet: TweetResult,
        type: AnalysisType,
        userPrompt: String? = null
    ): String {

        val bitmap = tweet.mediaUrl?.let { downloadImage(it) }

        return when (type) {
            AnalysisType.TEXT -> geminiRepository.analyzeText(tweet.text)

            AnalysisType.IMAGE -> {
                bitmap ?: throw IllegalStateException("Tweet içinde görüntü yok.")
                geminiRepository.analyzeImage(bitmap)
            }

            AnalysisType.BOTH -> {
                bitmap ?: throw IllegalStateException("Görüntü yok.")
                geminiRepository.analyzeTextAndImage(tweet.text, bitmap)
            }

            AnalysisType.CUSTOM -> {
                bitmap ?: throw IllegalStateException("Görüntü yok.")
                geminiRepository.analyzeWithCustomPrompt(userPrompt.toString(),tweet.text, bitmap)
            }
        }
    }
}