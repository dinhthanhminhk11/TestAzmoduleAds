package com.ads.control.billing

class PurchaseItem {
    var itemId: String? = null

    @Deprecated("")
    var trialId: String? = null
        set(value) {
            field = value
            offerId = value
        }

    private var offerId: String? = null
    var type: Int = 0
    var isConsumable: Boolean = false

    constructor(itemId: String?, type: Int) {
        this.itemId = itemId
        this.type = type
    }

    @Deprecated("")
    constructor(itemId: String?, trialId: String?, type: Int) {
        this.itemId = itemId
        this.trialId = trialId
        this.offerId = trialId
        this.type = type
    }

    constructor(itemId: String?, offerId: String?, type: Int, ignored: Boolean) {
        this.itemId = itemId
        this.offerId = offerId
        this.type = type
    }

    constructor(itemId: String?, type: Int, isConsumable: Boolean) {
        this.itemId = itemId
        this.type = type
        this.isConsumable = isConsumable
    }

    fun getOfferId(): String? = offerId ?: trialId

    fun setOfferId(offerId: String?) {
        this.offerId = offerId
    }

    override fun toString(): String {
        return "PurchaseItem{itemId='$itemId', trialId='$trialId', offerId='$offerId', type=$type, isConsumable=$isConsumable}"
    }
}
