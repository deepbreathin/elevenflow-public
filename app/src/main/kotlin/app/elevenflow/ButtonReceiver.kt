package app.elevenflow

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/**
 * A hardware dictation button, sent by another app of the same signer (Phone Rules forwards a DJI mic's
 * action button). Each broadcast is one press: start, stop, or (within a second of stopping) send.
 *   adb shell am broadcast -a app.elevenflow.BUTTON -p app.elevenflow   (needs the signature permission)
 */
class ButtonReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        FlowService.instance?.button()
    }
}
