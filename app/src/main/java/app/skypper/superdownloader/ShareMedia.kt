package app.skypper.superdownloader

internal data class ShareMediaDescriptor(val mimeType: String, val chooserTitle: String)

/** Chooser metadata for both the current download and files restored from History. */
internal object ShareMedia {
    fun describe(resolverMime: String?, fileName: String?): ShareMediaDescriptor {
        val extension = fileName?.substringAfterLast('.', "")?.lowercase()
        val mime = when {
            resolverMime?.startsWith("audio/") == true -> resolverMime
            extension == "m4a" -> Downloader.MIME_AUDIO
            resolverMime?.startsWith("video/") == true -> resolverMime
            else -> Downloader.MIME
        }
        return ShareMediaDescriptor(
            mimeType = mime,
            chooserTitle = if (mime.startsWith("audio/")) "Share Audio" else "Share Video"
        )
    }
}
