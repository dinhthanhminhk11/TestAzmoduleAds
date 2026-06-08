package com.ads.control.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.appevents.FlushResult;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/broadcast/FacebookBroadcastReceiver.class */
public class FacebookBroadcastReceiver extends BroadcastReceiver {
    private FacebookBroadcastReceiverCallback callback;

    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/broadcast/FacebookBroadcastReceiver$FacebookBroadcastReceiverCallback.class */
    public interface FacebookBroadcastReceiverCallback {
        void callback(FlushResult flushResult);
    }

    public void setFacebookBroadcastReceiver(FacebookBroadcastReceiverCallback callback) {
        this.callback = callback;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("com.facebook.sdk.APP_EVENTS_FLUSHED")) {
            FlushResult result = intent.getSerializableExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT");
            this.callback.callback(result);
        }
    }
}
