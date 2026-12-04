package app.packingproof.mobile

/**
 * 录制清晰度规格策略。默认保持高清档，未知值一律回退到高清档。
 */
internal data class RecordingSpec(
    val videoWidth: Int,
    val videoHeight: Int,
    val fps: Int,
    val avcBitRate: Int,
    val hevcBitRate: Int,
)

internal object RecordingSpecPolicy {
    const val DEFAULT_SPEC_NAME = "hd1080p30"
    const val SMOOTH_SPEC_NAME = "smooth720p30"
    const val UHD_SPEC_NAME = "uhd4k30"
    const val COMPACT_30_SPEC_NAME = "compact540p30"
    const val COMPACT_15_SPEC_NAME = "compact540p15"

    val UHD = RecordingSpec(
        videoWidth = 3840,
        videoHeight = 2160,
        fps = 30,
        avcBitRate = 35_000_000,
        hevcBitRate = 24_000_000,
    )
    val HD = RecordingSpec(
        videoWidth = 1920,
        videoHeight = 1080,
        fps = 30,
        avcBitRate = 10_000_000,
        hevcBitRate = 7_000_000,
    )
    val SMOOTH = RecordingSpec(
        videoWidth = 1280,
        videoHeight = 720,
        fps = 30,
        avcBitRate = 6_000_000,
        hevcBitRate = 4_500_000,
    )
    val COMPACT_30 = RecordingSpec(
        videoWidth = 960,
        videoHeight = 540,
        fps = 30,
        avcBitRate = 2_500_000,
        hevcBitRate = 1_800_000,
    )
    val COMPACT_15 = RecordingSpec(
        videoWidth = 960,
        videoHeight = 540,
        fps = 15,
        avcBitRate = 1_300_000,
        hevcBitRate = 1_000_000,
    )

    fun resolveName(name: String?): String = when (name?.trim()?.lowercase()) {
        UHD_SPEC_NAME, "4k", "4k30", "2160p30" -> UHD_SPEC_NAME
        SMOOTH_SPEC_NAME, "720p30", "smooth" -> SMOOTH_SPEC_NAME
        COMPACT_30_SPEC_NAME, "540p30", "540p" -> COMPACT_30_SPEC_NAME
        COMPACT_15_SPEC_NAME, "540p15" -> COMPACT_15_SPEC_NAME
        else -> DEFAULT_SPEC_NAME
    }

    fun resolve(name: String?): RecordingSpec = when (resolveName(name)) {
        UHD_SPEC_NAME -> UHD
        SMOOTH_SPEC_NAME -> SMOOTH
        COMPACT_30_SPEC_NAME -> COMPACT_30
        COMPACT_15_SPEC_NAME -> COMPACT_15
        else -> HD
    }
}
