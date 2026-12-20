package com.spotfix.android.model

/**
 * A home-repair issue the user can pick after capturing or importing a photo.
 */
data class RepairIssue(
    val id: String,
    val title: String,
    val summary: String,
    val category: String,
    val iconName: String
)

/**
 * A featured YouTube video for a repair guide.
 */
data class RepairVideo(
    val title: String,
    val videoId: String
)

/**
 * Step-by-step repair instructions shown after an issue is selected.
 */
data class RepairGuide(
    val issue: RepairIssue,
    val overview: String,
    val tools: List<String>,
    val materials: List<String>,
    val steps: List<String>,
    val safetyTips: List<String>,
    val videos: List<RepairVideo>,
    val youtubeSearchQuery: String
)
