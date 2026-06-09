package com.ads.control.broadcast

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.facebook.appevents.FlushResult

class FacebookBroadcastReceiver : BroadcastReceiver() {
    private var callback: FacebookBroadcastReceiverCallback? = null

    interface FacebookBroadcastReceiverCallback {
        fun callback(flushResult: FlushResult?)
    }

    fun setFacebookBroadcastReceiver(callback: FacebookBroadcastReceiverCallback) {
        this.callback = callback
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == "com.facebook.sdk.APP_EVENTS_FLUSHED") {
            @Suppress("DEPRECATION")
            val result = intent.getSerializableExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT") as? FlushResult
            callback?.callback(result)
        }
    }
}
