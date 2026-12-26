package app.skypper.superdownloader

/** Keeps cancellation and completion tied to the download that created them. */
internal class DownloadJob(val url: String) {
    @Volatile var cancelled: Boolean = false
        private set

    fun cancel() {
        cancelled = true
    }
}

internal class DownloadJobTracker {
    @Volatile private var current: DownloadJob? = null

    @Synchronized
    fun begin(url: String): DownloadJob {
        current?.cancel()
        return DownloadJob(url).also { current = it }
    }

    fun cancelCurrent() {
        current?.cancel()
    }

    fun isCurrent(job: DownloadJob): Boolean = current === job

    @Synchronized
    fun finish(job: DownloadJob): Boolean {
        if (current !== job) return false
        current = null
        return true
    }
}
