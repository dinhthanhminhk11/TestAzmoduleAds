package com.ads.control.helper.adnative.preload;

import com.ads.control.admob.Admob;
import com.ads.control.ads.wrapper.ApNativeAd;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NativeAdPreloadExecutor.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\b6\u0018��2\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativePreloadState;", "", "<init>", "()V", "None", "Start", "Consume", "Complete", "Error", "Lcom/ads/control/helper/adnative/preload/NativePreloadState$Complete;", "Lcom/ads/control/helper/adnative/preload/NativePreloadState$Consume;", "Lcom/ads/control/helper/adnative/preload/NativePreloadState$Error;", "Lcom/ads/control/helper/adnative/preload/NativePreloadState$None;", "Lcom/ads/control/helper/adnative/preload/NativePreloadState$Start;", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativePreloadState.class */
public abstract class NativePreloadState {
    public /* synthetic */ NativePreloadState(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    private NativePreloadState() {
    }

    /* compiled from: NativeAdPreloadExecutor.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativePreloadState$None;", "Lcom/ads/control/helper/adnative/preload/NativePreloadState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativePreloadState$None.class */
    public static final class None extends NativePreloadState {

        @NotNull
        public static final None INSTANCE = new None();

        private None() {
            super(null);
        }
    }

    /* compiled from: NativeAdPreloadExecutor.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativePreloadState$Start;", "Lcom/ads/control/helper/adnative/preload/NativePreloadState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativePreloadState$Start.class */
    public static final class Start extends NativePreloadState {

        @NotNull
        public static final Start INSTANCE = new Start();

        private Start() {
            super(null);
        }
    }

    /* compiled from: NativeAdPreloadExecutor.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n��\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativePreloadState$Consume;", "Lcom/ads/control/helper/adnative/preload/NativePreloadState;", "apNativeAd", "Lcom/ads/control/ads/wrapper/ApNativeAd;", "<init>", "(Lcom/ads/control/ads/wrapper/ApNativeAd;)V", "getApNativeAd", "()Lcom/ads/control/ads/wrapper/ApNativeAd;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativePreloadState$Consume.class */
    public static final class Consume extends NativePreloadState {

        @NotNull
        private final ApNativeAd apNativeAd;

        @NotNull
        public final ApNativeAd component1() {
            return this.apNativeAd;
        }

        @NotNull
        public final Consume copy(@NotNull ApNativeAd apNativeAd) {
            Intrinsics.checkNotNullParameter(apNativeAd, "apNativeAd");
            return new Consume(apNativeAd);
        }

        public static /* synthetic */ Consume copy$default(Consume consume, ApNativeAd apNativeAd, int i, Object obj) {
            if ((i & 1) != 0) {
                apNativeAd = consume.apNativeAd;
            }
            return consume.copy(apNativeAd);
        }

        @NotNull
        public String toString() {
            return "Consume(apNativeAd=" + this.apNativeAd + ")";
        }

        public int hashCode() {
            return this.apNativeAd.hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Consume) && Intrinsics.areEqual(this.apNativeAd, ((Consume) other).apNativeAd);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Consume(@NotNull ApNativeAd apNativeAd) {
            super(null);
            Intrinsics.checkNotNullParameter(apNativeAd, "apNativeAd");
            this.apNativeAd = apNativeAd;
        }

        @NotNull
        public final ApNativeAd getApNativeAd() {
            return this.apNativeAd;
        }
    }

    /* compiled from: NativeAdPreloadExecutor.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativePreloadState$Complete;", "Lcom/ads/control/helper/adnative/preload/NativePreloadState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativePreloadState$Complete.class */
    public static final class Complete extends NativePreloadState {

        @NotNull
        public static final Complete INSTANCE = new Complete();

        private Complete() {
            super(null);
        }
    }

    /* compiled from: NativeAdPreloadExecutor.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativePreloadState$Error;", "Lcom/ads/control/helper/adnative/preload/NativePreloadState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativePreloadState$Error.class */
    public static final class Error extends NativePreloadState {

        @NotNull
        public static final Error INSTANCE = new Error();

        private Error() {
            super(null);
        }
    }
}
