package app.elevenflow

import org.junit.Assert.assertEquals
import org.junit.Test

class TranscriptionModelTest {
    @Test fun modelPairsAndFallback() {
        assertEquals(TranscriptionModel.V3, TranscriptionModel.fromSetting(null))
        assertEquals(TranscriptionModel.V3, TranscriptionModel.fromSetting("unknown"))
        assertEquals(TranscriptionModel.V3, TranscriptionModel.fromSetting("V3"))
        assertEquals(TranscriptionModel.V2, TranscriptionModel.fromSetting("V2"))
        assertEquals("scribe_v2_realtime", TranscriptionModel.V2.liveId)
        assertEquals("scribe_v2", TranscriptionModel.V2.fileId)
        assertEquals("scribe_v3_live", TranscriptionModel.V3.liveId)
        assertEquals("scribe_v3", TranscriptionModel.V3.fileId)
    }
}
