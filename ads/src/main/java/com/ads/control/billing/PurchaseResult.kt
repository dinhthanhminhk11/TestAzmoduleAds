package com.ads.control.billing

import com.android.billingclient.api.Purchase

class PurchaseResult(
    var orderId: String?,
    var packageName: String?,
    var productId: List<String>?,
    var purchaseTime: Long,
    var purchaseState: Int,
    var purchaseToken: String?,
    var quantity: Int,
    var autoRenewing: Boolean,
    var acknowledged: Boolean
) {
    fun isAutoRenewing(): Boolean = autoRenewing

    fun isAcknowledged(): Boolean = acknowledged

    companion object {
        @JvmStatic
        internal fun fromPurchase(purchase: Purchase): PurchaseResult {
            return PurchaseResult(
                purchase.orderId,
                purchase.packageName,
                purchase.products,
                purchase.purchaseTime,
                purchase.purchaseState,
                purchase.purchaseToken,
                purchase.quantity,
                purchase.isAutoRenewing,
                purchase.isAcknowledged
            )
        }
    }
}
