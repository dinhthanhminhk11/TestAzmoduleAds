package com.ads.control.helper.params;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IAdsParam.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\bf\u0018��2\u00020\u0001:\u0001\u0002¨\u0006\u0003À\u0006\u0003"}, d2 = {"Lcom/ads/control/helper/params/IAdsParam;", "", "None", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/params/IAdsParam.class */
public interface IAdsParam {

    /* compiled from: IAdsParam.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ads/control/helper/params/IAdsParam$None;", "Lcom/ads/control/helper/params/IAdsParam;", "<init>", "()V", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/params/IAdsParam$None.class */
    public static final class None implements IAdsParam {

        @NotNull
        public static final None INSTANCE = new None();

        private None() {
        }
    }
}
