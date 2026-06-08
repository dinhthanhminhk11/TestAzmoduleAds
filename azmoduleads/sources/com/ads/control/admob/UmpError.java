package com.ads.control.admob;

import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: UmpError.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018��2\b\u0012\u0004\u0012\u00020��0\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/ads/control/admob/UmpError;", "", "<init>", "(Ljava/lang/String;I)V", "INTERNAL_ERROR", "INTERNET_ERROR", "INVALID_OPERATION", "TIME_OUT", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/UmpError.class */
public enum UmpError {
    INTERNAL_ERROR,
    INTERNET_ERROR,
    INVALID_OPERATION,
    TIME_OUT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    @NotNull
    public static EnumEntries<UmpError> getEntries() {
        return $ENTRIES;
    }
}
