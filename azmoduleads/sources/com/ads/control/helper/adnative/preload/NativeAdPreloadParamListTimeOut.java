package com.ads.control.helper.adnative.preload;

import androidx.annotation.LayoutRes;
import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NativeAdPreloadExecutor.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��0\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n\u0002\u0010\u000e\n��\n\u0002\u0010\t\n��\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n��\n\u0002\u0010��\n\u0002\b\u0003\b\u0080\b\u0018��2\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J3\u0010\u0013\u001a\u00020��2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0003\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n��\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n��\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreloadParamListTimeOut;", "Lcom/ads/control/helper/adnative/preload/NativeAdPreloadParam;", "listId", "", "", "listTimeOut", "", "layoutId", "", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "getListId", "()Ljava/util/List;", "getListTimeOut", "getLayoutId", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadParamListTimeOut.class */
public final class NativeAdPreloadParamListTimeOut implements NativeAdPreloadParam {

    @NotNull
    private final List<String> listId;

    @NotNull
    private final List<Long> listTimeOut;
    private final int layoutId;

    @NotNull
    public final List<String> component1() {
        return this.listId;
    }

    @NotNull
    public final List<Long> component2() {
        return this.listTimeOut;
    }

    public final int component3() {
        return this.layoutId;
    }

    @NotNull
    public final NativeAdPreloadParamListTimeOut copy(@NotNull List<String> list, @NotNull List<Long> list2, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(list, "listId");
        Intrinsics.checkNotNullParameter(list2, "listTimeOut");
        return new NativeAdPreloadParamListTimeOut(list, list2, layoutId);
    }

    public static /* synthetic */ NativeAdPreloadParamListTimeOut copy$default(NativeAdPreloadParamListTimeOut nativeAdPreloadParamListTimeOut, List list, List list2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = nativeAdPreloadParamListTimeOut.listId;
        }
        if ((i2 & 2) != 0) {
            list2 = nativeAdPreloadParamListTimeOut.listTimeOut;
        }
        if ((i2 & 4) != 0) {
            i = nativeAdPreloadParamListTimeOut.layoutId;
        }
        return nativeAdPreloadParamListTimeOut.copy(list, list2, i);
    }

    @NotNull
    public String toString() {
        return "NativeAdPreloadParamListTimeOut(listId=" + this.listId + ", listTimeOut=" + this.listTimeOut + ", layoutId=" + this.layoutId + ")";
    }

    public int hashCode() {
        int result = this.listId.hashCode();
        return (((result * 31) + this.listTimeOut.hashCode()) * 31) + Integer.hashCode(this.layoutId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeAdPreloadParamListTimeOut)) {
            return false;
        }
        NativeAdPreloadParamListTimeOut nativeAdPreloadParamListTimeOut = (NativeAdPreloadParamListTimeOut) other;
        return Intrinsics.areEqual(this.listId, nativeAdPreloadParamListTimeOut.listId) && Intrinsics.areEqual(this.listTimeOut, nativeAdPreloadParamListTimeOut.listTimeOut) && this.layoutId == nativeAdPreloadParamListTimeOut.layoutId;
    }

    public NativeAdPreloadParamListTimeOut(@NotNull List<String> list, @NotNull List<Long> list2, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(list, "listId");
        Intrinsics.checkNotNullParameter(list2, "listTimeOut");
        this.listId = list;
        this.listTimeOut = list2;
        this.layoutId = layoutId;
    }

    @NotNull
    public final List<String> getListId() {
        return this.listId;
    }

    @NotNull
    public final List<Long> getListTimeOut() {
        return this.listTimeOut;
    }

    public final int getLayoutId() {
        return this.layoutId;
    }
}
