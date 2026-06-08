package com.ads.control.util;

import android.util.Log;
import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AppLogger.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fJ\u0018\u0010\u000e\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fJ\u0018\u0010\u000f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fJ\u0018\u0010\u0010\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fJ\u0018\u0010\u0011\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/ads/control/util/AppLogger;", "", "<init>", "()V", "isEnabled", "", "()Z", "setEnabled", "(Z)V", "d", "", "tag", "", "message", "i", "w", "e", "v", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/util/AppLogger.class */
public final class AppLogger {

    @NotNull
    public static final AppLogger INSTANCE = new AppLogger();
    private static boolean isEnabled;

    private AppLogger() {
    }

    public final boolean isEnabled() {
        return isEnabled;
    }

    public final void setEnabled(boolean z) {
        isEnabled = z;
    }

    public final void d(@Nullable String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (isEnabled) {
            Log.d(tag, message);
        }
    }

    public final void i(@Nullable String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (isEnabled) {
            Log.i(tag, message);
        }
    }

    public final void w(@Nullable String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (isEnabled) {
            Log.w(tag, message);
        }
    }

    public final void e(@Nullable String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (isEnabled) {
            Log.e(tag, message);
        }
    }

    public final void v(@Nullable String tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (isEnabled) {
            Log.v(tag, message);
        }
    }
}
