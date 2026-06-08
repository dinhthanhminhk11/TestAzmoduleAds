package com.ads.control.admob;

import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UmpError.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = AppPurchase.TYPE_IAP.SUBSCRIPTION, xi = 48, d1 = {"��\u0012\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\u001a\u0010\u0010\u0002\u001a\u00020\u0003*\u00060\u0001j\u0002`\u0004H��*\n\u0010��\"\u00020\u00012\u00020\u0001¨\u0006\u0005"}, d2 = {"UmpErrorCode", "", "toUmpError", "Lcom/ads/control/admob/UmpError;", "Lcom/ads/control/admob/UmpErrorCode;", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/UmpErrorKt.class */
public final class UmpErrorKt {
    @NotNull
    public static final UmpError toUmpError(int $this$toUmpError) {
        switch ($this$toUmpError) {
            case 1:
                return UmpError.INTERNAL_ERROR;
            case AppPurchase.TYPE_IAP.SUBSCRIPTION /* 2 */:
                return UmpError.INTERNET_ERROR;
            case 3:
                return UmpError.INVALID_OPERATION;
            case 4:
                return UmpError.TIME_OUT;
            default:
                throw new IllegalArgumentException("Unknown umpErrorCode " + $this$toUmpError);
        }
    }
}
