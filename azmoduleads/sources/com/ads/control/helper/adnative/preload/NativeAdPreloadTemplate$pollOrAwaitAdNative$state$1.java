package com.ads.control.helper.adnative.preload;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.adnative.preload.NativePreloadState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: NativeAdPreloadStrategy.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\f\n��\n\u0002\u0010\u000b\n��\n\u0002\u0018\u0002\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/ads/control/helper/adnative/preload/NativePreloadState;"})
@DebugMetadata(f = "NativeAdPreloadStrategy.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$pollOrAwaitAdNative$state$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadTemplate$pollOrAwaitAdNative$state$1.class */
final class NativeAdPreloadTemplate$pollOrAwaitAdNative$state$1 extends SuspendLambda implements Function2<NativePreloadState, Continuation<? super Boolean>, Object> {
    int label;
    /* synthetic */ Object L$0;

    NativeAdPreloadTemplate$pollOrAwaitAdNative$state$1(Continuation<? super NativeAdPreloadTemplate$pollOrAwaitAdNative$state$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        Continuation<Unit> nativeAdPreloadTemplate$pollOrAwaitAdNative$state$1 = new NativeAdPreloadTemplate$pollOrAwaitAdNative$state$1(continuation);
        nativeAdPreloadTemplate$pollOrAwaitAdNative$state$1.L$0 = value;
        return nativeAdPreloadTemplate$pollOrAwaitAdNative$state$1;
    }

    public final Object invoke(NativePreloadState p1, Continuation<? super Boolean> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        NativePreloadState it = (NativePreloadState) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case Admob.SPLASH_ADS /* 0 */:
                ResultKt.throwOnFailure($result);
                return Boxing.boxBoolean(it instanceof NativePreloadState.Complete);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
