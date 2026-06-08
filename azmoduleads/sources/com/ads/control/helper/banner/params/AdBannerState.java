package com.ads.control.helper.banner.params;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import com.google.android.gms.ads.AdView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AdBannerState.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\b6\u0018��2\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/ads/control/helper/banner/params/AdBannerState;", "", "<init>", "()V", "None", "Fail", "Loading", "Cancel", "Loaded", "Lcom/ads/control/helper/banner/params/AdBannerState$Cancel;", "Lcom/ads/control/helper/banner/params/AdBannerState$Fail;", "Lcom/ads/control/helper/banner/params/AdBannerState$Loaded;", "Lcom/ads/control/helper/banner/params/AdBannerState$Loading;", "Lcom/ads/control/helper/banner/params/AdBannerState$None;", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/params/AdBannerState.class */
public abstract class AdBannerState {
    public /* synthetic */ AdBannerState(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    private AdBannerState() {
    }

    /* compiled from: AdBannerState.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/banner/params/AdBannerState$None;", "Lcom/ads/control/helper/banner/params/AdBannerState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/params/AdBannerState$None.class */
    public static final class None extends AdBannerState {

        @NotNull
        public static final None INSTANCE = new None();

        private None() {
            super(null);
        }
    }

    /* compiled from: AdBannerState.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/banner/params/AdBannerState$Fail;", "Lcom/ads/control/helper/banner/params/AdBannerState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/params/AdBannerState$Fail.class */
    public static final class Fail extends AdBannerState {

        @NotNull
        public static final Fail INSTANCE = new Fail();

        private Fail() {
            super(null);
        }
    }

    /* compiled from: AdBannerState.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/banner/params/AdBannerState$Loading;", "Lcom/ads/control/helper/banner/params/AdBannerState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/params/AdBannerState$Loading.class */
    public static final class Loading extends AdBannerState {

        @NotNull
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* compiled from: AdBannerState.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/banner/params/AdBannerState$Cancel;", "Lcom/ads/control/helper/banner/params/AdBannerState;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/params/AdBannerState$Cancel.class */
    public static final class Cancel extends AdBannerState {

        @NotNull
        public static final Cancel INSTANCE = new Cancel();

        private Cancel() {
            super(null);
        }
    }

    /* compiled from: AdBannerState.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n��\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/ads/control/helper/banner/params/AdBannerState$Loaded;", "Lcom/ads/control/helper/banner/params/AdBannerState;", "adBanner", "Lcom/google/android/gms/ads/AdView;", "<init>", "(Lcom/google/android/gms/ads/AdView;)V", "getAdBanner", "()Lcom/google/android/gms/ads/AdView;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/params/AdBannerState$Loaded.class */
    public static final class Loaded extends AdBannerState {

        @NotNull
        private final AdView adBanner;

        @NotNull
        public final AdView component1() {
            return this.adBanner;
        }

        @NotNull
        public final Loaded copy(@NotNull AdView adBanner) {
            Intrinsics.checkNotNullParameter(adBanner, "adBanner");
            return new Loaded(adBanner);
        }

        public static /* synthetic */ Loaded copy$default(Loaded loaded, AdView adView, int i, Object obj) {
            if ((i & 1) != 0) {
                adView = loaded.adBanner;
            }
            return loaded.copy(adView);
        }

        @NotNull
        public String toString() {
            return "Loaded(adBanner=" + this.adBanner + ")";
        }

        public int hashCode() {
            return this.adBanner.hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loaded) && Intrinsics.areEqual(this.adBanner, ((Loaded) other).adBanner);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loaded(@NotNull AdView adBanner) {
            super(null);
            Intrinsics.checkNotNullParameter(adBanner, "adBanner");
            this.adBanner = adBanner;
        }

        @NotNull
        public final AdView getAdBanner() {
            return this.adBanner;
        }
    }
}
