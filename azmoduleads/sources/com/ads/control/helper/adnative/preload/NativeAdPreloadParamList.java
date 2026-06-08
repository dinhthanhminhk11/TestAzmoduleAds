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
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n\u0002\u0010\u000e\n��\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n��\n\u0002\u0010��\n\u0002\b\u0003\b\u0080\b\u0018��2\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020��2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n��\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreloadParamList;", "Lcom/ads/control/helper/adnative/preload/NativeAdPreloadParam;", "listId", "", "", "layoutId", "", "<init>", "(Ljava/util/List;I)V", "getListId", "()Ljava/util/List;", "getLayoutId", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadParamList.class */
public final class NativeAdPreloadParamList implements NativeAdPreloadParam {

    @NotNull
    private final List<String> listId;
    private final int layoutId;

    @NotNull
    public final List<String> component1() {
        return this.listId;
    }

    public final int component2() {
        return this.layoutId;
    }

    @NotNull
    public final NativeAdPreloadParamList copy(@NotNull List<String> list, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(list, "listId");
        return new NativeAdPreloadParamList(list, layoutId);
    }

    public static /* synthetic */ NativeAdPreloadParamList copy$default(NativeAdPreloadParamList nativeAdPreloadParamList, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = nativeAdPreloadParamList.listId;
        }
        if ((i2 & 2) != 0) {
            i = nativeAdPreloadParamList.layoutId;
        }
        return nativeAdPreloadParamList.copy(list, i);
    }

    @NotNull
    public String toString() {
        return "NativeAdPreloadParamList(listId=" + this.listId + ", layoutId=" + this.layoutId + ")";
    }

    public int hashCode() {
        int result = this.listId.hashCode();
        return (result * 31) + Integer.hashCode(this.layoutId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeAdPreloadParamList)) {
            return false;
        }
        NativeAdPreloadParamList nativeAdPreloadParamList = (NativeAdPreloadParamList) other;
        return Intrinsics.areEqual(this.listId, nativeAdPreloadParamList.listId) && this.layoutId == nativeAdPreloadParamList.layoutId;
    }

    public NativeAdPreloadParamList(@NotNull List<String> list, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(list, "listId");
        this.listId = list;
        this.layoutId = layoutId;
    }

    @NotNull
    public final List<String> getListId() {
        return this.listId;
    }

    public final int getLayoutId() {
        return this.layoutId;
    }
}
