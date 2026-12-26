package app.skypper.superdownloader

import org.junit.Assert.assertEquals
import org.junit.Test

class ShareMediaTest {
    @Test
    fun historyAudioUriUsesAudioChooserMetadata() {
        val descriptor = ShareMedia.describe("audio/mp4", "user_123_audio.m4a")

        assertEquals(Downloader.MIME_AUDIO, descriptor.mimeType)
        assertEquals("Share Audio", descriptor.chooserTitle)
    }

    @Test
    fun historyAudioFallsBackToM4aExtensionWhenProviderHasNoMime() {
        val descriptor = ShareMedia.describe(null, "user_123_audio.m4a")

        assertEquals(Downloader.MIME_AUDIO, descriptor.mimeType)
        assertEquals("Share Audio", descriptor.chooserTitle)
    }

    @Test
    fun videoKeepsVideoChooserMetadata() {
        val descriptor = ShareMedia.describe("video/mp4", "user_123_720p.mp4")

        assertEquals(Downloader.MIME, descriptor.mimeType)
        assertEquals("Share Video", descriptor.chooserTitle)
    }
}
