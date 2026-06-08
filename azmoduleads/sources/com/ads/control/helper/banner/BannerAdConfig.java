package com.ads.control.helper.banner;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.IAdsConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BannerAdConfig.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\b\u0016\u0018��2\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010#\u001a\u00020��2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013J\u000e\u0010\u0019\u001a\u00020��2\u0006\u0010%\u001a\u00020\u0005J\u000e\u0010\u001f\u001a\u00020��2\u0006\u0010&\u001a\u00020\u001cJ\u0010\u0010'\u001a\u00020��2\b\b\u0002\u0010&\u001a\u00020\u001cJ\u000e\u0010(\u001a\u00020��2\u0006\u0010)\u001a\u00020\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n��\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n��\u001a\u0004\b\r\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\u0011R*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013@BX\u0086\u000e¢\u0006\b\n��\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n��\u001a\u0004\b\"\u0010\f¨\u0006*"}, d2 = {"Lcom/ads/control/helper/banner/BannerAdConfig;", "Lcom/ads/control/helper/IAdsConfig;", "idAds", "", "canShowAds", "", "canReloadAds", "<init>", "(Ljava/lang/String;ZZ)V", "getIdAds", "()Ljava/lang/String;", "getCanShowAds", "()Z", "getCanReloadAds", "collapsibleGravity", "getCollapsibleGravity", "setCollapsibleGravity", "(Ljava/lang/String;)V", "value", "", "listId", "getListId", "()Ljava/util/List;", "usingInlineBanner", "getUsingInlineBanner", "setUsingInlineBanner", "(Z)V", "maxHeight", "", "getMaxHeight", "()I", "setMaxHeight", "(I)V", "usingLargeAnchoredBanner", "getUsingLargeAnchoredBanner", "setListId", "list", "usingInline", "maxHeightDp", "asInlineBanner", "setUsingLargeAnchoredBanner", "enable", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/BannerAdConfig.class */
public class BannerAdConfig implements IAdsConfig {

    @NotNull
    private final String idAds;
    private final boolean canShowAds;
    private final boolean canReloadAds;

    @Nullable
    private String collapsibleGravity;

    @NotNull
    private List<String> listId;
    private boolean usingInlineBanner;
    private int maxHeight;
    private boolean usingLargeAnchoredBanner;

    public BannerAdConfig(@NotNull String idAds, boolean canShowAds, boolean canReloadAds) {
        Intrinsics.checkNotNullParameter(idAds, "idAds");
        this.idAds = idAds;
        this.canShowAds = canShowAds;
        this.canReloadAds = canReloadAds;
        this.listId = CollectionsKt.emptyList();
        this.maxHeight = 50;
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

    @Nullable
    public final String getCollapsibleGravity() {
        return this.collapsibleGravity;
    }

    public final void setCollapsibleGravity(@Nullable String str) {
        this.collapsibleGravity = str;
    }

    @NotNull
    public final List<String> getListId() {
        return this.listId;
    }

    public final boolean getUsingInlineBanner() {
        return this.usingInlineBanner;
    }

    public final void setUsingInlineBanner(boolean z) {
        this.usingInlineBanner = z;
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    public final void setMaxHeight(int i) {
        this.maxHeight = i;
    }

    public final boolean getUsingLargeAnchoredBanner() {
        return this.usingLargeAnchoredBanner;
    }

    @NotNull
    public final BannerAdConfig setListId(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        BannerAdConfig $this$setListId_u24lambda_u240 = this;
        $this$setListId_u24lambda_u240.listId = list;
        return this;
    }

    @NotNull
    /* renamed from: setUsingInlineBanner, reason: collision with other method in class */
    public final BannerAdConfig m57setUsingInlineBanner(boolean usingInline) {
        BannerAdConfig $this$setUsingInlineBanner_u24lambda_u240 = this;
        $this$setUsingInlineBanner_u24lambda_u240.usingInlineBanner = usingInline;
        return this;
    }

    @NotNull
    /* renamed from: setMaxHeight, reason: collision with other method in class */
    public final BannerAdConfig m58setMaxHeight(int maxHeightDp) {
        BannerAdConfig $this$setMaxHeight_u24lambda_u240 = this;
        $this$setMaxHeight_u24lambda_u240.maxHeight = maxHeightDp;
        return this;
    }

    @NotNull
    public final BannerAdConfig asInlineBanner(int maxHeightDp) {
        BannerAdConfig $this$asInlineBanner_u24lambda_u240 = this;
        $this$asInlineBanner_u24lambda_u240.usingInlineBanner = true;
        $this$asInlineBanner_u24lambda_u240.maxHeight = maxHeightDp;
        return this;
    }

    public static /* synthetic */ BannerAdConfig asInlineBanner$default(BannerAdConfig bannerAdConfig, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: asInlineBanner");
        }
        if ((i2 & 1) != 0) {
            i = bannerAdConfig.maxHeight;
        }
        return bannerAdConfig.asInlineBanner(i);
    }

    @NotNull
    public final BannerAdConfig setUsingLargeAnchoredBanner(boolean enable) {
        BannerAdConfig $this$setUsingLargeAnchoredBanner_u24lambda_u240 = this;
        $this$setUsingLargeAnchoredBanner_u24lambda_u240.usingLargeAnchoredBanner = enable;
        return this;
    }
}
