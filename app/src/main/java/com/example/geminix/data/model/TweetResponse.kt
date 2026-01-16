package com.example.geminix.data.api

// Ana response modeli
data class TweetResponse(
    val data: List<TweetData>?,
    val includes: Includes? = null
)

// Tweet verileri
data class TweetData(
    val id: String,
    val text: String,
    val attachments: Attachments? = null
)

// Tweet icindeki medya anahtarları
data class Attachments(
    val media_keys: List<String>? = null
)

// includes.media içindeki gerçek medya listesi
data class Includes(
    val media: List<MediaItem>? = null
)

// Tekil medya nesnesi
data class MediaItem(
    val media_key: String,
    val type: String,
    val url: String? = null,
    val preview_image_url: String? = null
)

// Repository'nin döndüğü sade model
data class TweetResult(
    val text: String,
    val mediaUrl: String?
)
