package com.ads.control.config;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AzAdCode.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n��¨\u0006\u0007"}, d2 = {"Lcom/ads/control/config/AzAdCode;", "", "<init>", "()V", "PURCHASED", "", "LOAD_FAIL", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/config/AzAdCode.class */
public final class AzAdCode {

    @NotNull
    public static final AzAdCode INSTANCE = new AzAdCode();
    public static final int PURCHASED = 1999;
    public static final int LOAD_FAIL = 1998;

    private AzAdCode() {
    }
}
