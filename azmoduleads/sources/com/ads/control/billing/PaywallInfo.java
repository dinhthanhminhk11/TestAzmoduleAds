package com.ads.control.billing;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PaywallInfo.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��(\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018�� 32\u00020\u0001:\u00013Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u0084\u0001\u0010,\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010-J\u0014\u0010.\u001a\u00020\u00032\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0002\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n��\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n��\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n��\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n��\u001a\u0004\b\u0017\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n��\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n��\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n��\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n��\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n��\u001a\u0004\b \u0010\u0014¨\u00064"}, d2 = {"Lcom/ads/control/billing/PaywallInfo;", "", "isNewUserOffer", "", "subTitle", "", "subDescription", "freeTrialPeriod", "discountPeriod", "discountPice", "", "discountPiceWithFormatedCurrency", "originalPrice", "originalPriceWithFormatedCurrency", "currency", "productName", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "getSubTitle", "()Ljava/lang/String;", "getSubDescription", "getFreeTrialPeriod", "getDiscountPeriod", "getDiscountPice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDiscountPiceWithFormatedCurrency", "getOriginalPrice", "()D", "getOriginalPriceWithFormatedCurrency", "getCurrency", "getProductName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ads/control/billing/PaywallInfo;", "equals", "other", "hashCode", "", "toString", "Companion", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/billing/PaywallInfo.class */
public final class PaywallInfo {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final boolean isNewUserOffer;

    @NotNull
    private final String subTitle;

    @NotNull
    private final String subDescription;

    @Nullable
    private final String freeTrialPeriod;

    @Nullable
    private final String discountPeriod;

    @Nullable
    private final Double discountPice;

    @Nullable
    private final String discountPiceWithFormatedCurrency;
    private final double originalPrice;

    @NotNull
    private final String originalPriceWithFormatedCurrency;

    @NotNull
    private final String currency;

    @NotNull
    private final String productName;

    public final boolean component1() {
        return this.isNewUserOffer;
    }

    @NotNull
    public final String component2() {
        return this.subTitle;
    }

    @NotNull
    public final String component3() {
        return this.subDescription;
    }

    @Nullable
    public final String component4() {
        return this.freeTrialPeriod;
    }

    @Nullable
    public final String component5() {
        return this.discountPeriod;
    }

    @Nullable
    public final Double component6() {
        return this.discountPice;
    }

    @Nullable
    public final String component7() {
        return this.discountPiceWithFormatedCurrency;
    }

    public final double component8() {
        return this.originalPrice;
    }

    @NotNull
    public final String component9() {
        return this.originalPriceWithFormatedCurrency;
    }

    @NotNull
    public final String component10() {
        return this.currency;
    }

    @NotNull
    public final String component11() {
        return this.productName;
    }

    @NotNull
    public final PaywallInfo copy(boolean isNewUserOffer, @NotNull String subTitle, @NotNull String subDescription, @Nullable String freeTrialPeriod, @Nullable String discountPeriod, @Nullable Double discountPice, @Nullable String discountPiceWithFormatedCurrency, double originalPrice, @NotNull String originalPriceWithFormatedCurrency, @NotNull String currency, @NotNull String productName) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(subDescription, "subDescription");
        Intrinsics.checkNotNullParameter(originalPriceWithFormatedCurrency, "originalPriceWithFormatedCurrency");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(productName, "productName");
        return new PaywallInfo(isNewUserOffer, subTitle, subDescription, freeTrialPeriod, discountPeriod, discountPice, discountPiceWithFormatedCurrency, originalPrice, originalPriceWithFormatedCurrency, currency, productName);
    }

    public static /* synthetic */ PaywallInfo copy$default(PaywallInfo paywallInfo, boolean z, String str, String str2, String str3, String str4, Double d, String str5, double d2, String str6, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            z = paywallInfo.isNewUserOffer;
        }
        if ((i & 2) != 0) {
            str = paywallInfo.subTitle;
        }
        if ((i & 4) != 0) {
            str2 = paywallInfo.subDescription;
        }
        if ((i & 8) != 0) {
            str3 = paywallInfo.freeTrialPeriod;
        }
        if ((i & 16) != 0) {
            str4 = paywallInfo.discountPeriod;
        }
        if ((i & 32) != 0) {
            d = paywallInfo.discountPice;
        }
        if ((i & 64) != 0) {
            str5 = paywallInfo.discountPiceWithFormatedCurrency;
        }
        if ((i & 128) != 0) {
            d2 = paywallInfo.originalPrice;
        }
        if ((i & 256) != 0) {
            str6 = paywallInfo.originalPriceWithFormatedCurrency;
        }
        if ((i & 512) != 0) {
            str7 = paywallInfo.currency;
        }
        if ((i & 1024) != 0) {
            str8 = paywallInfo.productName;
        }
        return paywallInfo.copy(z, str, str2, str3, str4, d, str5, d2, str6, str7, str8);
    }

    @NotNull
    public String toString() {
        boolean z = this.isNewUserOffer;
        String str = this.subTitle;
        String str2 = this.subDescription;
        String str3 = this.freeTrialPeriod;
        String str4 = this.discountPeriod;
        Double d = this.discountPice;
        String str5 = this.discountPiceWithFormatedCurrency;
        double d2 = this.originalPrice;
        String str6 = this.originalPriceWithFormatedCurrency;
        String str7 = this.currency;
        String str8 = this.productName;
        return "PaywallInfo(isNewUserOffer=" + z + ", subTitle=" + str + ", subDescription=" + str2 + ", freeTrialPeriod=" + str3 + ", discountPeriod=" + str4 + ", discountPice=" + d + ", discountPiceWithFormatedCurrency=" + str5 + ", originalPrice=" + d2 + ", originalPriceWithFormatedCurrency=" + z + ", currency=" + str6 + ", productName=" + str7 + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.isNewUserOffer);
        return (((((((((((((((((((result * 31) + this.subTitle.hashCode()) * 31) + this.subDescription.hashCode()) * 31) + (this.freeTrialPeriod == null ? 0 : this.freeTrialPeriod.hashCode())) * 31) + (this.discountPeriod == null ? 0 : this.discountPeriod.hashCode())) * 31) + (this.discountPice == null ? 0 : this.discountPice.hashCode())) * 31) + (this.discountPiceWithFormatedCurrency == null ? 0 : this.discountPiceWithFormatedCurrency.hashCode())) * 31) + Double.hashCode(this.originalPrice)) * 31) + this.originalPriceWithFormatedCurrency.hashCode()) * 31) + this.currency.hashCode()) * 31) + this.productName.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaywallInfo)) {
            return false;
        }
        PaywallInfo paywallInfo = (PaywallInfo) other;
        return this.isNewUserOffer == paywallInfo.isNewUserOffer && Intrinsics.areEqual(this.subTitle, paywallInfo.subTitle) && Intrinsics.areEqual(this.subDescription, paywallInfo.subDescription) && Intrinsics.areEqual(this.freeTrialPeriod, paywallInfo.freeTrialPeriod) && Intrinsics.areEqual(this.discountPeriod, paywallInfo.discountPeriod) && Intrinsics.areEqual(this.discountPice, paywallInfo.discountPice) && Intrinsics.areEqual(this.discountPiceWithFormatedCurrency, paywallInfo.discountPiceWithFormatedCurrency) && Double.compare(this.originalPrice, paywallInfo.originalPrice) == 0 && Intrinsics.areEqual(this.originalPriceWithFormatedCurrency, paywallInfo.originalPriceWithFormatedCurrency) && Intrinsics.areEqual(this.currency, paywallInfo.currency) && Intrinsics.areEqual(this.productName, paywallInfo.productName);
    }

    public PaywallInfo(boolean isNewUserOffer, @NotNull String subTitle, @NotNull String subDescription, @Nullable String freeTrialPeriod, @Nullable String discountPeriod, @Nullable Double discountPice, @Nullable String discountPiceWithFormatedCurrency, double originalPrice, @NotNull String originalPriceWithFormatedCurrency, @NotNull String currency, @NotNull String productName) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(subDescription, "subDescription");
        Intrinsics.checkNotNullParameter(originalPriceWithFormatedCurrency, "originalPriceWithFormatedCurrency");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(productName, "productName");
        this.isNewUserOffer = isNewUserOffer;
        this.subTitle = subTitle;
        this.subDescription = subDescription;
        this.freeTrialPeriod = freeTrialPeriod;
        this.discountPeriod = discountPeriod;
        this.discountPice = discountPice;
        this.discountPiceWithFormatedCurrency = discountPiceWithFormatedCurrency;
        this.originalPrice = originalPrice;
        this.originalPriceWithFormatedCurrency = originalPriceWithFormatedCurrency;
        this.currency = currency;
        this.productName = productName;
    }

    public final boolean isNewUserOffer() {
        return this.isNewUserOffer;
    }

    @NotNull
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getSubDescription() {
        return this.subDescription;
    }

    @Nullable
    public final String getFreeTrialPeriod() {
        return this.freeTrialPeriod;
    }

    @Nullable
    public final String getDiscountPeriod() {
        return this.discountPeriod;
    }

    @Nullable
    public final Double getDiscountPice() {
        return this.discountPice;
    }

    @Nullable
    public final String getDiscountPiceWithFormatedCurrency() {
        return this.discountPiceWithFormatedCurrency;
    }

    public final double getOriginalPrice() {
        return this.originalPrice;
    }

    @NotNull
    public final String getOriginalPriceWithFormatedCurrency() {
        return this.originalPriceWithFormatedCurrency;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final String getProductName() {
        return this.productName;
    }

    /* compiled from: PaywallInfo.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/ads/control/billing/PaywallInfo$Companion;", "", "<init>", "()V", "getDefault", "Lcom/ads/control/billing/PaywallInfo;", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/billing/PaywallInfo$Companion.class */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        private Companion() {
        }

        @NotNull
        public final PaywallInfo getDefault() {
            return new PaywallInfo(false, "", "", null, null, null, null, 0.0d, "", "", "");
        }
    }
}
