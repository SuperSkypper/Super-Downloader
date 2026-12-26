package app.skypper.superdownloader

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DownloadJobTrackerTest {
    @Test
    fun newerLinkKeepsItsOwnCancellationAndIgnoresOldCompletion() {
        val tracker = DownloadJobTracker()
        val first = tracker.begin("https://x.com/first/status/1")
        tracker.cancelCurrent()
        val second = tracker.begin("https://x.com/second/status/2")

        assertTrue(first.cancelled)
        assertFalse(tracker.isCurrent(first))
        assertTrue(tracker.isCurrent(second))
        assertFalse(tracker.finish(first))
        assertTrue(tracker.isCurrent(second))
        assertTrue(tracker.finish(second))
    }

    @Test
    fun lateCancellationCanStillFinishTheCompletedTask() {
        val tracker = DownloadJobTracker()
        val job = tracker.begin("https://x.com/user/status/3")

        tracker.cancelCurrent()

        assertTrue(job.cancelled)
        assertTrue(tracker.isCurrent(job))
        assertTrue(tracker.finish(job))
        assertFalse(tracker.isCurrent(job))
    }
}
