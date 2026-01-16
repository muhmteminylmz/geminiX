package com.example.geminix.data.repository

import android.util.Log
import com.example.geminix.data.api.TweetResult
import com.example.geminix.data.api.XApiService

class PostRepository(private val api: XApiService) {

    suspend fun getTweet(tweetId: String, bearer: String): TweetResult? {

        val response = api.getTweet(tweetId, auth = bearer)

        if (!response.isSuccessful) {
            Log.e("PostRepository", "Error: ${response.code()}")
            return null
        }

        val response_body = response.body() ?: return null

        val tweet = response_body.data?.firstOrNull() ?: return null
        val attachments = tweet.attachments?.media_keys

        if (attachments.isNullOrEmpty()) {
            return TweetResult(tweet.text, null)
        }

        val mediaList = response_body.includes?.media ?: emptyList()

        val mediaUrl =
            attachments.firstNotNullOfOrNull { mediaKey ->
                mediaList.find { it.media_key == mediaKey }
                    ?.url
                    ?: mediaList.find { it.media_key == mediaKey }?.preview_image_url
            }


        return TweetResult(tweet.text, mediaUrl)
    }

}
