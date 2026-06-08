package com.ads.control.helper.adnative;

import androidx.annotation.LayoutRes;
import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.IAdsConfig;
import com.ads.control.helper.adnative.params.AdNativeMediation;
import com.ads.control.helper.adnative.params.NativeLayoutMediation;
import com.ads.control.util.AppLogger;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NativeAdConfig.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n��\u0018��2\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u001d\u001a\u00020��2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013J\u0014\u0010\u001f\u001a\u00020��2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0013J\u001f\u0010 \u001a\u00020��2\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\"\"\u00020\u0014¢\u0006\u0002\u0010#J\u0014\u0010 \u001a\u00020��2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013J\u0012\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010'H\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n��\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n��\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\u0011R*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013@BX\u0086\u000e¢\u0006\b\n��\u001a\u0004\b\u0016\u0010\u0017R*\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013@BX\u0086\u000e¢\u0006\b\n��\u001a\u0004\b\u0019\u0010\u0017R*\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0013@BX\u0086\u000e¢\u0006\b\n��\u001a\u0004\b\u001c\u0010\u0017¨\u0006("}, d2 = {"Lcom/ads/control/helper/adnative/NativeAdConfig;", "Lcom/ads/control/helper/IAdsConfig;", "idAds", "", "canShowAds", "", "canReloadAds", "layoutId", "", "<init>", "(Ljava/lang/String;ZZI)V", "getIdAds", "()Ljava/lang/String;", "getCanShowAds", "()Z", "getCanReloadAds", "getLayoutId", "()I", "value", "", "Lcom/ads/control/helper/adnative/params/NativeLayoutMediation;", "listLayoutByMediation", "getListLayoutByMediation", "()Ljava/util/List;", "listId", "getListId", "", "listTimeout", "getListTimeout", "setListId", "list", "setListTimeout", "setLayoutMediation", "layoutMediation", "", "([Lcom/ads/control/helper/adnative/params/NativeLayoutMediation;)Lcom/ads/control/helper/adnative/NativeAdConfig;", "listLayoutMediation", "getLayoutIdByMediationNativeAd", "nativeAd", "Lcom/google/android/gms/ads/nativead/NativeAd;", "ads_release"})
@SourceDebugExtension({"SMAP\nNativeAdConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeAdConfig.kt\ncom/ads/control/helper/adnative/NativeAdConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdConfig.class */
public final class NativeAdConfig implements IAdsConfig {

    @NotNull
    private final String idAds;
    private final boolean canShowAds;
    private final boolean canReloadAds;
    private final int layoutId;

    @NotNull
    private List<NativeLayoutMediation> listLayoutByMediation;

    @NotNull
    private List<String> listId;

    @NotNull
    private List<Long> listTimeout;

    public NativeAdConfig(@NotNull String idAds, boolean canShowAds, boolean canReloadAds, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(idAds, "idAds");
        this.idAds = idAds;
        this.canShowAds = canShowAds;
        this.canReloadAds = canReloadAds;
        this.layoutId = layoutId;
        this.listLayoutByMediation = CollectionsKt.emptyList();
        this.listId = CollectionsKt.emptyList();
        this.listTimeout = CollectionsKt.emptyList();
    }

    @Override // com.ads.control.helper.IAdsConfig
    @NotNull
    public String getIdAds() {
        return this.idAds;
    }

    @Override // com.ads.control.helper.IAdsConfig
    public boolean getCanShowAds() {
        return this.canShowAds;
    }

    @Override // com.ads.control.helper.IAdsConfig
    public boolean getCanReloadAds() {
        return this.canReloadAds;
    }

    public final int getLayoutId() {
        return this.layoutId;
    }

    @NotNull
    public final List<NativeLayoutMediation> getListLayoutByMediation() {
        return this.listLayoutByMediation;
    }

    @NotNull
    public final List<String> getListId() {
        return this.listId;
    }

    @NotNull
    public final List<Long> getListTimeout() {
        return this.listTimeout;
    }

    @NotNull
    public final NativeAdConfig setListId(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        NativeAdConfig $this$setListId_u24lambda_u240 = this;
        $this$setListId_u24lambda_u240.listId = list;
        return this;
    }

    @NotNull
    public final NativeAdConfig setListTimeout(@NotNull List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        NativeAdConfig $this$setListTimeout_u24lambda_u240 = this;
        $this$setListTimeout_u24lambda_u240.listTimeout = list;
        return this;
    }

    @NotNull
    public final NativeAdConfig setLayoutMediation(@NotNull NativeLayoutMediation... layoutMediation) {
        Intrinsics.checkNotNullParameter(layoutMediation, "layoutMediation");
        NativeAdConfig $this$setLayoutMediation_u24lambda_u240 = this;
        $this$setLayoutMediation_u24lambda_u240.listLayoutByMediation = ArraysKt.toList(layoutMediation);
        return this;
    }

    @NotNull
    public final NativeAdConfig setLayoutMediation(@NotNull List<NativeLayoutMediation> list) {
        Intrinsics.checkNotNullParameter(list, "listLayoutMediation");
        NativeAdConfig $this$setLayoutMediation_u24lambda_u241 = this;
        $this$setLayoutMediation_u24lambda_u241.listLayoutByMediation = list;
        return this;
    }

    @LayoutRes
    public final int getLayoutIdByMediationNativeAd(@Nullable NativeAd nativeAd) {
        Object obj;
        List listLayout = this.listLayoutByMediation;
        if (listLayout.isEmpty() || nativeAd == null) {
            return this.layoutId;
        }
        AdNativeMediation currentMediation = AdNativeMediation.Companion.get(nativeAd);
        Iterator<T> it = listLayout.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object next = it.next();
            if (currentMediation == ((NativeLayoutMediation) next).getMediationType()) {
                obj = next;
                break;
            }
        }
        NativeLayoutMediation it2 = (NativeLayoutMediation) obj;
        if (it2 == null) {
            return this.layoutId;
        }
        AppLogger.INSTANCE.d(NativeAdHelper.TAG, "show with mediation " + it2.getMediationType().name());
        return it2.getLayoutId();
    }
}
