package com.example.geminix.util

import android.graphics.Bitmap

object Utils {

    public fun downloadImage(url: String): Bitmap {
        val connection = java.net.URL(url).openConnection()
        connection.connect()
        val input = connection.getInputStream()
        return android.graphics.BitmapFactory.decodeStream(input)
    }
}