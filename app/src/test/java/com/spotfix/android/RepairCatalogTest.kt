package com.spotfix.android

import com.spotfix.android.data.RepairCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RepairCatalogTest {

    @Test
    fun `catalog includes the core v1 repair issues`() {
        val ids = RepairCatalog.issues.map { it.id }.toSet()

        assertTrue(ids.contains("drywall_hole"))
        assertTrue(ids.contains("leaky_pipe"))
        assertTrue(ids.contains("faucet_replacement"))
        assertTrue(ids.contains("running_toilet"))
        assertTrue(ids.contains("broken_toilet"))
        assertTrue(ids.contains("clogged_drain"))
        assertTrue(ids.contains("outlet_switch"))
    }

    @Test
    fun `every issue has a complete guide`() {
        RepairCatalog.issues.forEach { issue ->
            val guide = RepairCatalog.guideById(issue.id)
            assertNotNull("Missing guide for ${issue.id}", guide)
            assertEquals(issue, guide!!.issue)
            assertTrue(guide.overview.isNotBlank())
            assertTrue(guide.tools.isNotEmpty())
            assertTrue(guide.materials.isNotEmpty())
            assertTrue(guide.steps.size >= 4)
            assertTrue(guide.safetyTips.isNotEmpty())
            assertTrue(guide.videos.isNotEmpty())
            assertTrue(guide.youtubeSearchQuery.isNotBlank())
            guide.videos.forEach { video ->
                assertTrue(video.title.isNotBlank())
                assertTrue(video.videoId.matches(Regex("^[A-Za-z0-9_-]{11}$")))
            }
        }
    }

    @Test
    fun `issue ids are unique`() {
        val ids = RepairCatalog.issues.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun `unknown issue id returns null`() {
        assertEquals(null, RepairCatalog.guideById("not_a_real_issue"))
        assertEquals(null, RepairCatalog.issueById("not_a_real_issue"))
    }

    @Test
    fun `all guides helper returns one guide per issue`() {
        assertEquals(RepairCatalog.issues.size, RepairCatalog.allGuides().size)
        assertFalse(RepairCatalog.allGuides().isEmpty())
    }
}
