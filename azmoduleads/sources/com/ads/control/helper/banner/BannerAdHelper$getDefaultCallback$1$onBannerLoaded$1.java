package com.ads.control.helper.banner;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.banner.params.AdBannerState;
import com.google.android.gms.ads.AdView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BannerAdHelper.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
@DebugMetadata(f = "BannerAdHelper.kt", l = {362}, nl = {364}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.banner.BannerAdHelper$getDefaultCallback$1$onBannerLoaded$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/BannerAdHelper$getDefaultCallback$1$onBannerLoaded$1.class */
final class BannerAdHelper$getDefaultCallback$1$onBannerLoaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BannerAdHelper this$0;
    final /* synthetic */ AdView $adView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BannerAdHelper$getDefaultCallback$1$onBannerLoaded$1(BannerAdHelper $receiver, AdView $adView, Continuation<? super BannerAdHelper$getDefaultCallback$1$onBannerLoaded$1> continuation) {
        super(2, continuation);
        this.this$0 = $receiver;
        this.$adView = $adView;
    }

    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
        return new BannerAdHelper$getDefaultCallback$1$onBannerLoaded$1(this.this$0, this.$adView, continuation);
    }

    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case Admob.SPLASH_ADS /* 0 */:
                ResultKt.throwOnFailure($result);
                this.this$0.setBannerAdView(this.$adView);
                if (this.$adView != null) {
                    this.label = 1;
                    if (this.this$0.getAdBannerState().emit(new AdBannerState.Loaded(this.$adView), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
