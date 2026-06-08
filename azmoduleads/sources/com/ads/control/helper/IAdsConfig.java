package com.ads.control.helper;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdsHelper.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018��2\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/ads/control/helper/IAdsConfig;", "", "idAds", "", "getIdAds", "()Ljava/lang/String;", "canShowAds", "", "getCanShowAds", "()Z", "canReloadAds", "getCanReloadAds", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/IAdsConfig.class */
public interface IAdsConfig {
    @NotNull
    String getIdAds();

    boolean getCanShowAds();

    boolean getCanReloadAds();
}
