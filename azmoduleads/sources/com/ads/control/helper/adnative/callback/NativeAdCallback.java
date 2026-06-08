package com.ads.control.helper.adnative.callback;

import com.ads.control.admob.Admob;
import com.ads.control.ads.AzAdCallback;
import com.ads.control.ads.wrapper.ApAdError;
import com.ads.control.ads.wrapper.ApInterstitialAd;
import com.ads.control.ads.wrapper.ApNativeAd;
import com.ads.control.ads.wrapper.ApRewardItem;
import com.ads.control.billing.AppPurchase;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NativeAdCallback.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b��\u0018��2\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\u000b\u001a\u00020\bJ+\u0010\f\u001a\u00020\b2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\b0\u000eH\u0002J\u0012\u0010\u0011\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n��¨\u0006\u0013"}, d2 = {"Lcom/ads/control/helper/adnative/callback/NativeAdCallback;", "", "<init>", "()V", "listAdCallback", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/ads/control/ads/AzAdCallback;", "registerAdListener", "", "adCallback", "unregisterAdListener", "unregisterAllAdListener", "invokeAdListener", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "invokeListenerAdCallback", "internalAdCallback", "ads_release"})
@SourceDebugExtension({"SMAP\nNativeAdCallback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeAdCallback.kt\ncom/ads/control/helper/adnative/callback/NativeAdCallback\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1915#2,2:107\n*S KotlinDebug\n*F\n+ 1 NativeAdCallback.kt\ncom/ads/control/helper/adnative/callback/NativeAdCallback\n*L\n27#1:107,2\n*E\n"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/callback/NativeAdCallback.class */
public final class NativeAdCallback {

    @NotNull
    private final CopyOnWriteArrayList<AzAdCallback> listAdCallback = new CopyOnWriteArrayList<>();

    public final void registerAdListener(@NotNull AzAdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        this.listAdCallback.add(adCallback);
    }

    public final void unregisterAdListener(@NotNull AzAdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        this.listAdCallback.remove(adCallback);
    }

    public final void unregisterAllAdListener() {
        this.listAdCallback.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeAdListener(Function1<? super AzAdCallback, Unit> function1) {
        Iterable $this$forEach$iv = this.listAdCallback;
        for (Object element$iv : $this$forEach$iv) {
            function1.invoke(element$iv);
        }
    }

    public static /* synthetic */ AzAdCallback invokeListenerAdCallback$default(NativeAdCallback nativeAdCallback, AzAdCallback azAdCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            azAdCallback = null;
        }
        return nativeAdCallback.invokeListenerAdCallback(azAdCallback);
    }

    @NotNull
    public final AzAdCallback invokeListenerAdCallback(@Nullable final AzAdCallback internalAdCallback) {
        return new AzAdCallback() { // from class: com.ads.control.helper.adnative.callback.NativeAdCallback.invokeListenerAdCallback.1
            @Override // com.ads.control.ads.AzAdCallback
            public void onNextAction() {
                super.onNextAction();
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onNextAction();
                }
                this.invokeAdListener(AnonymousClass1::onNextAction$lambda$0);
            }

            private static final Unit onNextAction$lambda$0(AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onNextAction();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdClosed() {
                super.onAdClosed();
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onAdClosed();
                }
                this.invokeAdListener(AnonymousClass1::onAdClosed$lambda$1);
            }

            private static final Unit onAdClosed$lambda$1(AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdClosed();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdFailedToLoad(ApAdError adError) {
                super.onAdFailedToLoad(adError);
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onAdFailedToLoad(adError);
                }
                this.invokeAdListener((v1) -> {
                    return onAdFailedToLoad$lambda$2(r1, v1);
                });
            }

            private static final Unit onAdFailedToLoad$lambda$2(ApAdError $adError, AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdFailedToLoad($adError);
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdFailedToShow(ApAdError adError) {
                super.onAdFailedToShow(adError);
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onAdFailedToShow(adError);
                }
                this.invokeAdListener((v1) -> {
                    return onAdFailedToShow$lambda$3(r1, v1);
                });
            }

            private static final Unit onAdFailedToShow$lambda$3(ApAdError $adError, AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdFailedToShow($adError);
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdLoaded() {
                super.onAdLoaded();
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onAdLoaded();
                }
                this.invokeAdListener(AnonymousClass1::onAdLoaded$lambda$4);
            }

            private static final Unit onAdLoaded$lambda$4(AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdLoaded();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdSplashReady() {
                super.onAdSplashReady();
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onAdSplashReady();
                }
                this.invokeAdListener(AnonymousClass1::onAdSplashReady$lambda$5);
            }

            private static final Unit onAdSplashReady$lambda$5(AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdSplashReady();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onInterstitialLoad(ApInterstitialAd interstitialAd) {
                super.onInterstitialLoad(interstitialAd);
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onInterstitialLoad(interstitialAd);
                }
                this.invokeAdListener((v1) -> {
                    return onInterstitialLoad$lambda$6(r1, v1);
                });
            }

            private static final Unit onInterstitialLoad$lambda$6(ApInterstitialAd $interstitialAd, AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onInterstitialLoad($interstitialAd);
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdClicked() {
                super.onAdClicked();
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onAdClicked();
                }
                this.invokeAdListener(AnonymousClass1::onAdClicked$lambda$7);
            }

            private static final Unit onAdClicked$lambda$7(AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdClicked();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdImpression() {
                super.onAdImpression();
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onAdImpression();
                }
                this.invokeAdListener(AnonymousClass1::onAdImpression$lambda$8);
            }

            private static final Unit onAdImpression$lambda$8(AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdImpression();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onNativeAdLoaded(ApNativeAd nativeAd) {
                Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
                super.onNativeAdLoaded(nativeAd);
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onNativeAdLoaded(nativeAd);
                }
                this.invokeAdListener((v1) -> {
                    return onNativeAdLoaded$lambda$9(r1, v1);
                });
            }

            private static final Unit onNativeAdLoaded$lambda$9(ApNativeAd $nativeAd, AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onNativeAdLoaded($nativeAd);
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onUserEarnedReward(ApRewardItem rewardItem) {
                Intrinsics.checkNotNullParameter(rewardItem, "rewardItem");
                super.onUserEarnedReward(rewardItem);
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onUserEarnedReward(rewardItem);
                }
                this.invokeAdListener((v1) -> {
                    return onUserEarnedReward$lambda$10(r1, v1);
                });
            }

            private static final Unit onUserEarnedReward$lambda$10(ApRewardItem $rewardItem, AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onUserEarnedReward($rewardItem);
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onInterstitialShow() {
                super.onInterstitialShow();
                AzAdCallback azAdCallback = internalAdCallback;
                if (azAdCallback != null) {
                    azAdCallback.onInterstitialShow();
                }
                this.invokeAdListener(AnonymousClass1::onInterstitialShow$lambda$11);
            }

            private static final Unit onInterstitialShow$lambda$11(AzAdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onInterstitialShow();
                return Unit.INSTANCE;
            }
        };
    }
}
