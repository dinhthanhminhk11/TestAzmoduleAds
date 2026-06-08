package com.ads.control.helper.adnative.preload;

import androidx.annotation.IntRange;
import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NativeAdPreloadClientOption.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018�� \u00182\u00020\u0001:\u0002\u0017\u0018B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreloadClientOption;", "", "preloadAfterShow", "", "preloadBuffer", "", "preloadOnResume", "<init>", "(ZIZ)V", "getPreloadAfterShow", "()Z", "getPreloadBuffer", "()I", "getPreloadOnResume", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "Builder", "Companion", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadClientOption.class */
public final class NativeAdPreloadClientOption {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final boolean preloadAfterShow;
    private final int preloadBuffer;
    private final boolean preloadOnResume;

    public final boolean component1() {
        return this.preloadAfterShow;
    }

    public final int component2() {
        return this.preloadBuffer;
    }

    public final boolean component3() {
        return this.preloadOnResume;
    }

    @NotNull
    public final NativeAdPreloadClientOption copy(boolean preloadAfterShow, @IntRange(from = 1, to = 10) int preloadBuffer, boolean preloadOnResume) {
        return new NativeAdPreloadClientOption(preloadAfterShow, preloadBuffer, preloadOnResume);
    }

    public static /* synthetic */ NativeAdPreloadClientOption copy$default(NativeAdPreloadClientOption nativeAdPreloadClientOption, boolean z, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = nativeAdPreloadClientOption.preloadAfterShow;
        }
        if ((i2 & 2) != 0) {
            i = nativeAdPreloadClientOption.preloadBuffer;
        }
        if ((i2 & 4) != 0) {
            z2 = nativeAdPreloadClientOption.preloadOnResume;
        }
        return nativeAdPreloadClientOption.copy(z, i, z2);
    }

    @NotNull
    public String toString() {
        return "NativeAdPreloadClientOption(preloadAfterShow=" + this.preloadAfterShow + ", preloadBuffer=" + this.preloadBuffer + ", preloadOnResume=" + this.preloadOnResume + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.preloadAfterShow);
        return (((result * 31) + Integer.hashCode(this.preloadBuffer)) * 31) + Boolean.hashCode(this.preloadOnResume);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeAdPreloadClientOption)) {
            return false;
        }
        NativeAdPreloadClientOption nativeAdPreloadClientOption = (NativeAdPreloadClientOption) other;
        return this.preloadAfterShow == nativeAdPreloadClientOption.preloadAfterShow && this.preloadBuffer == nativeAdPreloadClientOption.preloadBuffer && this.preloadOnResume == nativeAdPreloadClientOption.preloadOnResume;
    }

    public NativeAdPreloadClientOption() {
        this(false, 0, false, 7, null);
    }

    public NativeAdPreloadClientOption(boolean preloadAfterShow, @IntRange(from = 1, to = 10) int preloadBuffer, boolean preloadOnResume) {
        this.preloadAfterShow = preloadAfterShow;
        this.preloadBuffer = preloadBuffer;
        this.preloadOnResume = preloadOnResume;
    }

    public /* synthetic */ NativeAdPreloadClientOption(boolean z, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? true : z2);
    }

    public final boolean getPreloadAfterShow() {
        return this.preloadAfterShow;
    }

    public final int getPreloadBuffer() {
        return this.preloadBuffer;
    }

    public final boolean getPreloadOnResume() {
        return this.preloadOnResume;
    }

    /* compiled from: NativeAdPreloadClientOption.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��$\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018��2\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020��2\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020��2\b\b\u0001\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020��2\u0006\u0010\r\u001a\u00020\bJ\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n��¨\u0006\u000f"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreloadClientOption$Builder;", "", "<init>", "()V", "client", "Lcom/ads/control/helper/adnative/preload/NativeAdPreloadClientOption;", "setPreloadAfterShow", "preloadAfterShow", "", "setPreloadBuffer", "preloadBuffer", "", "setPreloadOnResume", "preloadOnResume", "build", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadClientOption$Builder.class */
    public static final class Builder {

        @NotNull
        private NativeAdPreloadClientOption client = new NativeAdPreloadClientOption(false, 0, false, 7, null);

        @NotNull
        public final Builder setPreloadAfterShow(boolean preloadAfterShow) {
            Builder $this$setPreloadAfterShow_u24lambda_u240 = this;
            $this$setPreloadAfterShow_u24lambda_u240.client = NativeAdPreloadClientOption.copy$default($this$setPreloadAfterShow_u24lambda_u240.client, preloadAfterShow, 0, false, 6, null);
            return this;
        }

        @NotNull
        public final Builder setPreloadBuffer(@IntRange(from = 1, to = 10) int preloadBuffer) {
            Builder $this$setPreloadBuffer_u24lambda_u240 = this;
            $this$setPreloadBuffer_u24lambda_u240.client = NativeAdPreloadClientOption.copy$default($this$setPreloadBuffer_u24lambda_u240.client, false, preloadBuffer, false, 5, null);
            return this;
        }

        @NotNull
        public final Builder setPreloadOnResume(boolean preloadOnResume) {
            Builder $this$setPreloadOnResume_u24lambda_u240 = this;
            $this$setPreloadOnResume_u24lambda_u240.client = NativeAdPreloadClientOption.copy$default($this$setPreloadOnResume_u24lambda_u240.client, false, 0, preloadOnResume, 3, null);
            return this;
        }

        @NotNull
        public final NativeAdPreloadClientOption build() {
            return this.client;
        }
    }

    /* compiled from: NativeAdPreloadClientOption.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreloadClientOption$Companion;", "", "<init>", "()V", "builder", "Lcom/ads/control/helper/adnative/preload/NativeAdPreloadClientOption$Builder;", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadClientOption$Companion.class */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Builder builder() {
            return new Builder();
        }
    }

    @JvmStatic
    @NotNull
    public static final Builder builder() {
        return Companion.builder();
    }
}
