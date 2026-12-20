package com.spotfix.android

import com.spotfix.android.utils.YouTubeLinks
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class YouTubeLinksTest {

    @Test
    fun `watch url uses the public youtube link`() {
        assertEquals(
            "https://www.youtube.com/watch?v=PLGmTzEGSIY",
            YouTubeLinks.watchUrl("PLGmTzEGSIY")
        )
    }

    @Test
    fun `search url encodes the repair query`() {
        val url = YouTubeLinks.searchUrl("how to patch a hole in drywall")

        assertTrue(url.startsWith("https://www.youtube.com/results?search_query="))
        assertTrue(url.contains("how+to+patch") || url.contains("how%20to%20patch"))
    }

    @Test
    fun `app uri targets the youtube app scheme`() {
        assertEquals("vnd.youtube:PLGmTzEGSIY", YouTubeLinks.appWatchUri("PLGmTzEGSIY"))
    }
}
