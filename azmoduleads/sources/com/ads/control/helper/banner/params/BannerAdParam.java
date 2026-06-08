package com.ads.control.helper.banner.params;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.params.IAdsParam;
import com.google.android.gms.ads.AdView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BannerAdParam.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\b6\u0018��2\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/ads/control/helper/banner/params/BannerAdParam;", "Lcom/ads/control/helper/params/IAdsParam;", "<init>", "()V", "Ready", "Request", "Clickable", "Lcom/ads/control/helper/banner/params/BannerAdParam$Clickable;", "Lcom/ads/control/helper/banner/params/BannerAdParam$Ready;", "Lcom/ads/control/helper/banner/params/BannerAdParam$Request;", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/params/BannerAdParam.class */
public abstract class BannerAdParam implements IAdsParam {
    public /* synthetic */ BannerAdParam(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    private BannerAdParam() {
    }

    /* compiled from: BannerAdParam.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n��\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/ads/control/helper/banner/params/BannerAdParam$Ready;", "Lcom/ads/control/helper/banner/params/BannerAdParam;", "bannerAds", "Lcom/google/android/gms/ads/AdView;", "<init>", "(Lcom/google/android/gms/ads/AdView;)V", "getBannerAds", "()Lcom/google/android/gms/ads/AdView;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/params/BannerAdParam$Ready.class */
    public static final class Ready extends BannerAdParam {

        @NotNull
        private final AdView bannerAds;

        @NotNull
        public final AdView component1() {
            return this.bannerAds;
        }

        @NotNull
        public final Ready copy(@NotNull AdView bannerAds) {
            Intrinsics.checkNotNullParameter(bannerAds, "bannerAds");
            return new Ready(bannerAds);
        }

        public static /* synthetic */ Ready copy$default(Ready ready, AdView adView, int i, Object obj) {
            if ((i & 1) != 0) {
                adView = ready.bannerAds;
            }
            return ready.copy(adView);
        }

        @NotNull
        public String toString() {
            return "Ready(bannerAds=" + this.bannerAds + ")";
        }

        public int hashCode() {
            return this.bannerAds.hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ready) && Intrinsics.areEqual(this.bannerAds, ((Ready) other).bannerAds);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ready(@NotNull AdView bannerAds) {
            super(null);
            Intrinsics.checkNotNullParameter(bannerAds, "bannerAds");
            this.bannerAds = bannerAds;
        }

        @NotNull
        public final AdView getBannerAds() {
            return this.bannerAds;
        }
    }

    /* compiled from: BannerAdParam.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020��H\u0007¨\u0006\u0005"}, d2 = {"Lcom/ads/control/helper/banner/params/BannerAdParam$Request;", "Lcom/ads/control/helper/banner/params/BannerAdParam;", "<init>", "()V", "create", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/params/BannerAdParam$Request.class */
    public static final class Request extends BannerAdParam {

        @NotNull
        public static final Request INSTANCE = new Request();

        private Request() {
            super(null);
        }

        @JvmStatic
        @NotNull
        public static final Request create() {
            return INSTANCE;
        }
    }

    /* compiled from: BannerAdParam.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n��\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/ads/control/helper/banner/params/BannerAdParam$Clickable;", "Lcom/ads/control/helper/banner/params/BannerAdParam;", "minimumTimeKeepAdsDisplay", "", "<init>", "(J)V", "getMinimumTimeKeepAdsDisplay", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/params/BannerAdParam$Clickable.class */
    public static final class Clickable extends BannerAdParam {
        private final long minimumTimeKeepAdsDisplay;

        public final long component1() {
            return this.minimumTimeKeepAdsDisplay;
        }

        @NotNull
        public final Clickable copy(long minimumTimeKeepAdsDisplay) {
            return new Clickable(minimumTimeKeepAdsDisplay);
        }

        public static /* synthetic */ Clickable copy$default(Clickable clickable, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = clickable.minimumTimeKeepAdsDisplay;
            }
            return clickable.copy(j);
        }

        @NotNull
        public String toString() {
            return "Clickable(minimumTimeKeepAdsDisplay=" + this.minimumTimeKeepAdsDisplay + ")";
        }

        public int hashCode() {
            return Long.hashCode(this.minimumTimeKeepAdsDisplay);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Clickable) && this.minimumTimeKeepAdsDisplay == ((Clickable) other).minimumTimeKeepAdsDisplay;
        }

        public Clickable(long minimumTimeKeepAdsDisplay) {
            super(null);
            this.minimumTimeKeepAdsDisplay = minimumTimeKeepAdsDisplay;
        }

        public final long getMinimumTimeKeepAdsDisplay() {
            return this.minimumTimeKeepAdsDisplay;
        }
    }
}
