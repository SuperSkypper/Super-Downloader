package app.skypper.superdownloader

import java.io.IOException

/** Applies the commit ordering shared by MediaStore and SAF replacement paths. */
internal object ReplacementCommit {
    fun validateDownload(written: Long, total: Long) {
        if (written <= 0L) throw IOException("the server returned an empty file")
        if (total > 0L && written != total) throw IOException("the download was incomplete")
    }

    fun <T> commit(
        original: T,
        replacement: T,
        expectedBytes: Long,
        copy: () -> Long,
        publish: () -> Boolean,
        deleteReplacement: () -> Unit,
        deleteOriginal: () -> Unit
    ): T {
        if (replacement == original) throw IOException("replacement URI must be distinct")
        try {
            if (expectedBytes <= 0L) throw IOException("replacement file is empty")
            val copied = copy()
            if (copied <= 0L || copied != expectedBytes) {
                throw IOException("replacement file was not fully copied")
            }
            if (!publish()) throw IOException("replacement file could not be published")
        } catch (t: Throwable) {
            runCatching(deleteReplacement)
            throw t
        }
        runCatching(deleteOriginal)
        return replacement
    }
}
