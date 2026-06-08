package com.ads.control.helper.adnative.preload;

import android.app.Activity;
import com.ads.control.admob.Admob;
import com.ads.control.ads.AzAds;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NativeAdPreloadStrategy.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "NativeAdPreloadStrategy.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.preload.NativeAdPreloadListTimeOutExecutor$requestAd$1$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadListTimeOutExecutor$requestAd$1$1.class */
final class NativeAdPreloadListTimeOutExecutor$requestAd$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ Activity $activity;
    final /* synthetic */ NativeAdPreloadListTimeOutExecutor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NativeAdPreloadListTimeOutExecutor$requestAd$1$1(Activity $activity, NativeAdPreloadListTimeOutExecutor $receiver, Continuation<? super NativeAdPreloadListTimeOutExecutor$requestAd$1$1> continuation) {
        super(2, continuation);
        this.$activity = $activity;
        this.this$0 = $receiver;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new NativeAdPreloadListTimeOutExecutor$requestAd$1$1(this.$activity, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case Admob.SPLASH_ADS /* 0 */:
                ResultKt.throwOnFailure($result);
                AzAds.getInstance().loadNativeListTimeOut(this.$activity, this.this$0.getParam().getListId(), this.this$0.getParam().getListTimeOut(), this.this$0.getParam().getLayoutId(), this.this$0.getNativeAdCallback().invokeListenerAdCallback(this.this$0.getDefaultNativeCallback()));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
