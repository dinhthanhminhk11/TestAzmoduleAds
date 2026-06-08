package com.ads.control.helper.adnative.params;

import com.ads.control.admob.Admob;
import com.ads.control.ads.wrapper.ApNativeAd;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AdNativeState.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\b6\u0018��2\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/ads/control/helper/adnative/params/AdNativeState;", "", "<init>", "()V", "None", "Fail", "Loading", "Cancel", "Loaded", "Lcom/ads/control/helper/adnative/params/AdNativeState$Cancel;", "Lcom/ads/control/helper/adnative/params/AdNativeState$Fail;", "Lcom/ads/control/helper/adnative/params/AdNativeState$Loaded;", "Lcom/ads/control/helper/adnative/params/AdNativeState$Loading;", "Lcom/ads/control/helper/adnative/params/AdNativeState$None;", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/AdNativeState.class */
public abstract class AdNativeState {
    public /* synthetic */ AdNativeState(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    private AdNativeState() {
    }

    /* compiled from: AdNativeState.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/adnative/params/AdNativeState$None;", "Lcom/ads/control/helper/adnative/params/AdNativeState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/AdNativeState$None.class */
    public static final class None extends AdNativeState {

        @NotNull
        public static final None INSTANCE = new None();

        private None() {
            super(null);
        }
    }

    /* compiled from: AdNativeState.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/adnative/params/AdNativeState$Fail;", "Lcom/ads/control/helper/adnative/params/AdNativeState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/AdNativeState$Fail.class */
    public static final class Fail extends AdNativeState {

        @NotNull
        public static final Fail INSTANCE = new Fail();

        private Fail() {
            super(null);
        }
    }

    /* compiled from: AdNativeState.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/adnative/params/AdNativeState$Loading;", "Lcom/ads/control/helper/adnative/params/AdNativeState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/AdNativeState$Loading.class */
    public static final class Loading extends AdNativeState {

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* compiled from: AdNativeState.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/adnative/params/AdNativeState$Cancel;", "Lcom/ads/control/helper/adnative/params/AdNativeState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/AdNativeState$Cancel.class */
    public static final class Cancel extends AdNativeState {

        @NotNull
        public static final Cancel INSTANCE = new Cancel();

        private Cancel() {
            super(null);
        }
    }

    /* compiled from: AdNativeState.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n��\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/ads/control/helper/adnative/params/AdNativeState$Loaded;", "Lcom/ads/control/helper/adnative/params/AdNativeState;", "adNative", "Lcom/ads/control/ads/wrapper/ApNativeAd;", "<init>", "(Lcom/ads/control/ads/wrapper/ApNativeAd;)V", "getAdNative", "()Lcom/ads/control/ads/wrapper/ApNativeAd;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/AdNativeState$Loaded.class */
    public static final class Loaded extends AdNativeState {

        @NotNull
        private final ApNativeAd adNative;

        @NotNull
        public final ApNativeAd component1() {
            return this.adNative;
        }

        @NotNull
        public final Loaded copy(@NotNull ApNativeAd adNative) {
            Intrinsics.checkNotNullParameter(adNative, "adNative");
            return new Loaded(adNative);
        }

        public static /* synthetic */ Loaded copy$default(Loaded loaded, ApNativeAd apNativeAd, int i, Object obj) {
            if ((i & 1) != 0) {
                apNativeAd = loaded.adNative;
            }
            return loaded.copy(apNativeAd);
        }

        @NotNull
        public String toString() {
            return "Loaded(adNative=" + this.adNative + ")";
        }

        public int hashCode() {
            return this.adNative.hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loaded) && Intrinsics.areEqual(this.adNative, ((Loaded) other).adNative);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loaded(@NotNull ApNativeAd adNative) {
            super(null);
            Intrinsics.checkNotNullParameter(adNative, "adNative");
            this.adNative = adNative;
        }

        @NotNull
        public final ApNativeAd getAdNative() {
            return this.adNative;
        }
    }
}
