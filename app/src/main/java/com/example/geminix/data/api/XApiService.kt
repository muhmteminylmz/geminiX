package com.example.geminix.data.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface XApiService {

    @GET("2/tweets")
    suspend fun getTweet(
        @Query("ids") tweetId: String,
        @Query("expansions") expansions: String = "attachments.media_keys",
        @Query("media.fields") mediaFields: String = "url,preview_image_url,type",
        @Header("Authorization") auth: String
    ): Response<TweetResponse>
}
