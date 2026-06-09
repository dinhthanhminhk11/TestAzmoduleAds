package com.ads.control.billing

data class PaywallInfo(
    val isNewUserOffer: Boolean,
    val subTitle: String,
    val subDescription: String,
    val freeTrialPeriod: String?,
    val discountPeriod: String?,
    val discountPice: Double?,
    val discountPiceWithFormatedCurrency: String?,
    val originalPrice: Double,
    val originalPriceWithFormatedCurrency: String,
    val currency: String,
    val productName: String
) {
    companion object {
        @JvmStatic
        fun getDefault(): PaywallInfo {
            return PaywallInfo(false, "", "", null, null, null, null, 0.0, "", "", "")
        }
    }
}
