package com.spotfix.android

import android.graphics.Bitmap
import com.spotfix.android.viewmodel.CameraViewModel
import io.mockk.mockk
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class CameraViewModelTest {

    private lateinit var viewModel: CameraViewModel

    @Before
    fun setUp() {
        viewModel = CameraViewModel()
    }

    @Test
    fun `initial photo and issue are empty`() = runTest {
        assertNull(viewModel.capturedBitmap.first())
        assertNull(viewModel.selectedIssueId.first())
    }

    @Test
    fun `setCapturedBitmap stores the photo`() = runTest {
        val bitmap = mockk<Bitmap>(relaxed = true)

        viewModel.setCapturedBitmap(bitmap)

        assertEquals(bitmap, viewModel.capturedBitmap.first())
    }

    @Test
    fun `selectIssue stores the chosen repair`() = runTest {
        viewModel.selectIssue("clogged_drain")

        assertEquals("clogged_drain", viewModel.selectedIssueId.first())
    }

    @Test
    fun `clearSession resets photo and issue`() = runTest {
        viewModel.setCapturedBitmap(mockk(relaxed = true))
        viewModel.selectIssue("leaky_pipe")

        viewModel.clearSession()

        assertNull(viewModel.capturedBitmap.first())
        assertNull(viewModel.selectedIssueId.first())
    }
}
