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
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\b��\u0018��2\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n��¨\u0006\f"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreloadExecutor;", "Lcom/ads/control/helper/adnative/preload/NativeAdPreloadTemplate;", "param", "Lcom/ads/control/helper/adnative/preload/SingleNativeAdPreloadParam;", "<init>", "(Lcom/ads/control/helper/adnative/preload/SingleNativeAdPreloadParam;)V", "requestAd", "", "activity", "Landroid/app/Activity;", "buffer", "", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadExecutor.class */
public final class NativeAdPreloadExecutor extends NativeAdPreloadTemplate {

    @NotNull
    private final SingleNativeAdPreloadParam param;

    public NativeAdPreloadExecutor(@NotNull SingleNativeAdPreloadParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
    }

    @Override // com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate
    protected void requestAd(@NotNull Activity activity, int buffer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        logD("requestAd: adId:" + this.param.getIdAd() + " - layoutId:" + this.param.getLayoutId() + " - buffer:" + buffer);
        boolean first = getInProgress().compareAndSet(false, true);
        getTotalBuffer().addAndGet(buffer);
        if (first) {
            getAction().invoke(NativePreloadState.Start.INSTANCE);
        }
        for (int i = 0; i < buffer; i++) {
            BuildersKt.launch$default(getCoroutineScope(), (CoroutineContext) null, (CoroutineStart) null, new NativeAdPreloadExecutor$requestAd$1$1(activity, this, null), 3, (Object) null);
        }
    }
}
