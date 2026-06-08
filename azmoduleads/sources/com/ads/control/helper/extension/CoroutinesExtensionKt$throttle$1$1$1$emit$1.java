package com.ads.control.helper.extension;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.extension.CoroutinesExtensionKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CoroutinesExtension.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
@DebugMetadata(f = "CoroutinesExtension.kt", l = {22}, nl = {23}, i = {Admob.SPLASH_ADS, Admob.SPLASH_ADS}, s = {"L$0", "J$0"}, n = {"it", "current"}, m = "emit", c = "com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1$1$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/extension/CoroutinesExtensionKt$throttle$1$1$1$emit$1.class */
final class CoroutinesExtensionKt$throttle$1$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    long J$0;
    /* synthetic */ Object result;
    final /* synthetic */ CoroutinesExtensionKt.AnonymousClass1.C00001.C00011<T> this$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CoroutinesExtensionKt$throttle$1$1$1$emit$1(CoroutinesExtensionKt.AnonymousClass1.C00001.C00011<? super T> c00011, Continuation<? super CoroutinesExtensionKt$throttle$1$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c00011;
    }

    public final Object invokeSuspend(Object $result) {
        this.result = $result;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, (Continuation) this);
    }
}
