package com.ads.control.helper.adnative.preload;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AdUnitTagger.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��$\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0010%\n��\n\u0002\u0010\u000e\n\u0002\u0010$\n��\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0001RN\u0010\u0004\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00010\u0001\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00070\u0007 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00010\u0001\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0002\n��¨\u0006\u000e"}, d2 = {"Lcom/ads/control/helper/adnative/preload/AdUnitTagger;", "", "<init>", "()V", "map", "", "kotlin.jvm.PlatformType", "", "", "tag", "", "ad", "adUnitId", "idOf", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/AdUnitTagger.class */
public final class AdUnitTagger {

    @NotNull
    public static final AdUnitTagger INSTANCE = new AdUnitTagger();
    private static final Map<Object, String> map = Collections.synchronizedMap(new WeakHashMap());

    private AdUnitTagger() {
    }

    public final void tag(@NotNull Object ad, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Map<Object, String> map2 = map;
        Intrinsics.checkNotNullExpressionValue(map2, "map");
        map2.put(ad, adUnitId);
    }

    @Nullable
    public final String idOf(@NotNull Object ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        return map.get(ad);
    }
}
