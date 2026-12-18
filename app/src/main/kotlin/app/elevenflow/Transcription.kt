package app.elevenflow

/** Provider boundary: new services implement both live and saved-file transcription. */
interface TranscriptionListener {
    fun onPartial(text: String)
    fun onCommitted(text: String)
    fun onError(msg: String)
}

interface LiveTranscription {
    val closed: Boolean
    fun send(pcm: ByteArray, commit: Boolean)
    fun close()
}

interface TranscriptionProvider {
    fun live(listener: TranscriptionListener, apiKey: String, model: TranscriptionModel,
             keyterms: List<String>, autoLanguage: Boolean, noVerbatim: Boolean): LiveTranscription
    fun file(apiKey: String, wav: java.io.File, model: TranscriptionModel,
             keyterms: List<String>, autoLanguage: Boolean, noVerbatim: Boolean): String
}

/** Model pairs: live streaming and the corresponding whole-file retry model. */
enum class TranscriptionModel(val label: String, val liveId: String, val fileId: String) {
    V2("ElevenLabs Scribe v2", "scribe_v2_realtime", "scribe_v2"),
    V3("ElevenLabs Scribe v3", "scribe_v3_live", "scribe_v3");

    companion object {
        fun fromSetting(value: String?) = values().firstOrNull { it.name == value } ?: V3
    }
}

object ElevenLabsProvider : TranscriptionProvider {
    override fun live(listener: TranscriptionListener, apiKey: String, model: TranscriptionModel,
                      keyterms: List<String>, autoLanguage: Boolean, noVerbatim: Boolean): LiveTranscription =
        Scribe(listener, apiKey, keyterms, autoLanguage, noVerbatim, model.liveId)

    override fun file(apiKey: String, wav: java.io.File, model: TranscriptionModel,
                      keyterms: List<String>, autoLanguage: Boolean, noVerbatim: Boolean): String =
        Batch.transcribe(apiKey, wav, keyterms, autoLanguage, noVerbatim, model.fileId)
}
