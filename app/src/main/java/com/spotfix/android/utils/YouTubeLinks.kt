package com.spotfix.android.utils

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

object YouTubeLinks {
    fun watchUrl(videoId: String): String = "https://www.youtube.com/watch?v=$videoId"

    fun searchUrl(query: String): String {
        val encoded = URLEncoder.encode(query, StandardCharsets.UTF_8.toString())
        return "https://www.youtube.com/results?search_query=$encoded"
    }

    fun appWatchUri(videoId: String): String = "vnd.youtube:$videoId"
}

fun Context.openYouTubeVideo(videoId: String) {
    val appIntent = Intent(Intent.ACTION_VIEW, Uri.parse(YouTubeLinks.appWatchUri(videoId)))
    val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(YouTubeLinks.watchUrl(videoId)))
    try {
        startActivity(appIntent)
    } catch (_: ActivityNotFoundException) {
        startActivity(webIntent)
    }
}

fun Context.openYouTubeSearch(query: String) {
    val searchIntent = Intent(Intent.ACTION_VIEW, Uri.parse(YouTubeLinks.searchUrl(query)))
    startActivity(searchIntent)
}
