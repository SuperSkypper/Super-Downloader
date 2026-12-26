package app.skypper.superdownloader

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException

class ReplacementCommitTest {
    @Test
    fun partialDownloadsAreRejectedEvenWhenTheServerClosesNormally() {
        for ((written, expected) in listOf(0L to -1L, 9L to 10L)) {
            val failure = runCatching { ReplacementCommit.validateDownload(written, expected) }.exceptionOrNull()
            assertTrue(failure is IOException)
        }
        ReplacementCommit.validateDownload(8L, 8L)
        ReplacementCommit.validateDownload(8L, -1L)
    }

    @Test
    fun zeroRowCountPublishDeletesOnlyReplacementAndKeepsOriginal() {
        var originalDeleted = false
        var replacementDeleted = false

        try {
            ReplacementCommit.commit(
                original = "content://media/old",
                replacement = "content://media/new",
                expectedBytes = 12L,
                copy = { 12L },
                publish = { false },
                deleteReplacement = { replacementDeleted = true },
                deleteOriginal = { originalDeleted = true }
            )
        } catch (error: IOException) {
            assertEquals("replacement file could not be published", error.message)
        }

        assertTrue(replacementDeleted)
        assertFalse(originalDeleted)
    }

    @Test
    fun sameUriIsRejectedWithoutDeletingOriginal() {
        var deleted = false

        try {
            ReplacementCommit.commit(
                original = "content://media/same",
                replacement = "content://media/same",
                expectedBytes = 12L,
                copy = { 12L },
                publish = { true },
                deleteReplacement = { deleted = true },
                deleteOriginal = { deleted = true }
            )
        } catch (error: IOException) {
            assertEquals("replacement URI must be distinct", error.message)
        }

        assertFalse(deleted)
    }

    @Test
    fun zeroOrShortCopyCannotPublishOrDeleteOriginal() {
        var published = false
        var originalDeleted = false
        var replacementDeleted = false

        try {
            ReplacementCommit.commit(
                original = "old",
                replacement = "new",
                expectedBytes = 12L,
                copy = { 0L },
                publish = { published = true; true },
                deleteReplacement = { replacementDeleted = true },
                deleteOriginal = { originalDeleted = true }
            )
        } catch (_: IOException) {
            // A zero byte copy is not a usable replacement.
        }

        assertFalse(published)
        assertTrue(replacementDeleted)
        assertFalse(originalDeleted)
    }

    @Test
    fun thrownCopyFailureDeletesReplacementAndKeepsOriginal() {
        var originalDeleted = false
        var replacementDeleted = false

        try {
            ReplacementCommit.commit(
                original = "old",
                replacement = "new",
                expectedBytes = 12L,
                copy = { throw IOException("simulated write failure") },
                publish = { true },
                deleteReplacement = { replacementDeleted = true },
                deleteOriginal = { originalDeleted = true }
            )
        } catch (error: IOException) {
            assertEquals("simulated write failure", error.message)
        }

        assertTrue(replacementDeleted)
        assertFalse(originalDeleted)
    }
}
