package com.ads.control.helper.adnative.params;

import com.ads.control.admob.Admob;
import com.ads.control.ads.wrapper.ApNativeAd;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.params.IAdsParam;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NativeAdParam.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\b6\u0018��2\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/ads/control/helper/adnative/params/NativeAdParam;", "Lcom/ads/control/helper/params/IAdsParam;", "<init>", "()V", "Ready", "Request", "Lcom/ads/control/helper/adnative/params/NativeAdParam$Ready;", "Lcom/ads/control/helper/adnative/params/NativeAdParam$Request;", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/NativeAdParam.class */
public abstract class NativeAdParam implements IAdsParam {
    public /* synthetic */ NativeAdParam(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    private NativeAdParam() {
    }

    /* compiled from: NativeAdParam.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n��\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/ads/control/helper/adnative/params/NativeAdParam$Ready;", "Lcom/ads/control/helper/adnative/params/NativeAdParam;", "nativeAd", "Lcom/ads/control/ads/wrapper/ApNativeAd;", "<init>", "(Lcom/ads/control/ads/wrapper/ApNativeAd;)V", "getNativeAd", "()Lcom/ads/control/ads/wrapper/ApNativeAd;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/NativeAdParam$Ready.class */
    public static final class Ready extends NativeAdParam {

        @NotNull
        private final ApNativeAd nativeAd;

        @NotNull
        public final ApNativeAd component1() {
            return this.nativeAd;
        }

        @NotNull
        public final Ready copy(@NotNull ApNativeAd nativeAd) {
            Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
            return new Ready(nativeAd);
        }

        public static /* synthetic */ Ready copy$default(Ready ready, ApNativeAd apNativeAd, int i, Object obj) {
            if ((i & 1) != 0) {
                apNativeAd = ready.nativeAd;
            }
            return ready.copy(apNativeAd);
        }

        @NotNull
        public String toString() {
            return "Ready(nativeAd=" + this.nativeAd + ")";
        }

        public int hashCode() {
            return this.nativeAd.hashCode();
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ready) && Intrinsics.areEqual(this.nativeAd, ((Ready) other).nativeAd);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ready(@NotNull ApNativeAd nativeAd) {
            super(null);
            Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
            this.nativeAd = nativeAd;
        }

        @NotNull
        public final ApNativeAd getNativeAd() {
            return this.nativeAd;
        }
    }

    /* compiled from: NativeAdParam.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\b6\u0018�� \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/ads/control/helper/adnative/params/NativeAdParam$Request;", "Lcom/ads/control/helper/adnative/params/NativeAdParam;", "<init>", "()V", "CreateRequest", "ResumeRequest", "Companion", "Lcom/ads/control/helper/adnative/params/NativeAdParam$Request$CreateRequest;", "Lcom/ads/control/helper/adnative/params/NativeAdParam$Request$ResumeRequest;", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/NativeAdParam$Request.class */
    public static abstract class Request extends NativeAdParam {

        @NotNull
        public static final Companion Companion = new Companion(null);

        public /* synthetic */ Request(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        private Request() {
            super(null);
        }

        /* compiled from: NativeAdParam.kt */
        @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/adnative/params/NativeAdParam$Request$CreateRequest;", "Lcom/ads/control/helper/adnative/params/NativeAdParam$Request;", "<init>", "()V", "ads_release"})
        /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/NativeAdParam$Request$CreateRequest.class */
        public static final class CreateRequest extends Request {

            @NotNull
            public static final CreateRequest INSTANCE = new CreateRequest();

            private CreateRequest() {
                super(null);
            }
        }

        /* compiled from: NativeAdParam.kt */
        @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/adnative/params/NativeAdParam$Request$ResumeRequest;", "Lcom/ads/control/helper/adnative/params/NativeAdParam$Request;", "<init>", "()V", "ads_release"})
        /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/NativeAdParam$Request$ResumeRequest.class */
        public static final class ResumeRequest extends Request {

            @NotNull
            public static final ResumeRequest INSTANCE = new ResumeRequest();

            private ResumeRequest() {
                super(null);
            }
        }

        /* compiled from: NativeAdParam.kt */
        @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/ads/control/helper/adnative/params/NativeAdParam$Request$Companion;", "", "<init>", "()V", "create", "Lcom/ads/control/helper/adnative/params/NativeAdParam$Request;", "ads_release"})
        /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/NativeAdParam$Request$Companion.class */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
                this();
            }

            private Companion() {
            }

            @JvmStatic
            @NotNull
            public final Request create() {
                return CreateRequest.INSTANCE;
            }
        }

        @JvmStatic
        @NotNull
        public static final Request create() {
            return Companion.create();
        }
    }
}
