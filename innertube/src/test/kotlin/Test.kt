import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.Assert.assertEquals
import it.vfsfitvnm.innertube.models.PlayerResponse

class Test {
    @Test
    @Throws(Exception::class)
    fun test() = runBlocking {

    }

    @Test
    fun highestQualityFormatOnlyUsesPlayableAudioFormats() {
        fun format(
            itag: Int,
            mimeType: String,
            bitrate: Long,
            url: String?
        ) = PlayerResponse.StreamingData.AdaptiveFormat(
            itag = itag,
            mimeType = mimeType,
            bitrate = bitrate,
            averageBitrate = bitrate,
            contentLength = null,
            audioQuality = null,
            approxDurationMs = null,
            lastModified = null,
            loudnessDb = null,
            audioSampleRate = null,
            url = url,
        )

        val streamingData = PlayerResponse.StreamingData(
            adaptiveFormats = listOf(
                format(140, "audio/mp4", 128_000, "low"),
                format(251, "audio/webm", 160_000, null),
                format(251, "audio/webm", 160_000, "opus"),
                format(22, "video/mp4", 500_000, "video"),
            )
        )

        assertEquals("opus", streamingData.highestQualityFormat?.url)
    }
}
