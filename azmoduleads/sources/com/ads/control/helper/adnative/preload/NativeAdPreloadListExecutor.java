package com.ads.control.helper.adnative.preload;

import android.app.Activity;
import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.adnative.preload.NativePreloadState;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;

/* compiled from: NativeAdPreloadStrategy.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0003\b��\u0018��2\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0094D¢\u0006\b\n��\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreloadListExecutor;", "Lcom/ads/control/helper/adnative/preload/NativeAdPreloadTemplate;", "param", "Lcom/ads/control/helper/adnative/preload/NativeAdPreloadParamList;", "<init>", "(Lcom/ads/control/helper/adnative/preload/NativeAdPreloadParamList;)V", "getParam", "()Lcom/ads/control/helper/adnative/preload/NativeAdPreloadParamList;", "TAG", "", "getTAG", "()Ljava/lang/String;", "requestAd", "", "activity", "Landroid/app/Activity;", "buffer", "", "messageLog", "message", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadListExecutor.class */
public final class NativeAdPreloadListExecutor extends NativeAdPreloadTemplate {

    @NotNull
    private final NativeAdPreloadParamList param;

    @NotNull
    private final String TAG;

    public NativeAdPreloadListExecutor(@NotNull NativeAdPreloadParamList param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.TAG = "NativeAdPreload_List";
        setPriorityOrder(this.param.getListId());
    }

    @NotNull
    public final NativeAdPreloadParamList getParam() {
        return this.param;
    }

    @Override // com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate
    @NotNull
    protected String getTAG() {
        return this.TAG;
    }

    @Override // com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate
    protected void requestAd(@NotNull Activity activity, int buffer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        logD("requestAd: list: " + this.param.getListId() + " - buffer: " + buffer);
        boolean first = getInProgress().compareAndSet(false, true);
        getTotalBuffer().addAndGet(buffer);
        if (first) {
            getAction().invoke(NativePreloadState.Start.INSTANCE);
        }
        for (int i = 0; i < buffer; i++) {
            BuildersKt.launch$default(getCoroutineScope(), (CoroutineContext) null, (CoroutineStart) null, new NativeAdPreloadListExecutor$requestAd$1$1(activity, this, null), 3, (Object) null);
        }
    }

    @Override // com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate
    @NotNull
    protected String messageLog(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return "[INFO] [List] " + message;
    }
}
