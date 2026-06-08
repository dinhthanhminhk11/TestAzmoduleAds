package com.ads.control.helper.adnative.params;

import androidx.annotation.LayoutRes;
import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NativeLayoutMediation.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n��\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ads/control/helper/adnative/params/NativeLayoutMediation;", "", "mediationType", "Lcom/ads/control/helper/adnative/params/AdNativeMediation;", "layoutId", "", "<init>", "(Lcom/ads/control/helper/adnative/params/AdNativeMediation;I)V", "getMediationType", "()Lcom/ads/control/helper/adnative/params/AdNativeMediation;", "getLayoutId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/NativeLayoutMediation.class */
public final class NativeLayoutMediation {

    @NotNull
    private final AdNativeMediation mediationType;
    private final int layoutId;

    @NotNull
    public final AdNativeMediation component1() {
        return this.mediationType;
    }

    public final int component2() {
        return this.layoutId;
    }

    @NotNull
    public final NativeLayoutMediation copy(@NotNull AdNativeMediation mediationType, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(mediationType, "mediationType");
        return new NativeLayoutMediation(mediationType, layoutId);
    }

    public static /* synthetic */ NativeLayoutMediation copy$default(NativeLayoutMediation nativeLayoutMediation, AdNativeMediation adNativeMediation, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            adNativeMediation = nativeLayoutMediation.mediationType;
        }
        if ((i2 & 2) != 0) {
            i = nativeLayoutMediation.layoutId;
        }
        return nativeLayoutMediation.copy(adNativeMediation, i);
    }

    @NotNull
    public String toString() {
        return "NativeLayoutMediation(mediationType=" + this.mediationType + ", layoutId=" + this.layoutId + ")";
    }

    public int hashCode() {
        int result = this.mediationType.hashCode();
        return (result * 31) + Integer.hashCode(this.layoutId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeLayoutMediation)) {
            return false;
        }
        NativeLayoutMediation nativeLayoutMediation = (NativeLayoutMediation) other;
        return this.mediationType == nativeLayoutMediation.mediationType && this.layoutId == nativeLayoutMediation.layoutId;
    }

    public NativeLayoutMediation(@NotNull AdNativeMediation mediationType, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(mediationType, "mediationType");
        this.mediationType = mediationType;
        this.layoutId = layoutId;
    }

    @NotNull
    public final AdNativeMediation getMediationType() {
        return this.mediationType;
    }

    public final int getLayoutId() {
        return this.layoutId;
    }
}
