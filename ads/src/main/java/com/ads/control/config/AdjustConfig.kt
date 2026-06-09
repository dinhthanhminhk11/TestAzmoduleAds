package com.ads.control.config

class AdjustConfig(enableAdjust: Boolean?, adjustToken: String?) {
    var enableAdjust: Boolean? = enableAdjust
    var adjustToken: String? = adjustToken
    var eventNamePurchase: String? = "purchase_item"
    var eventAdImpressionValue: String? = ""
    var eventAdImpression: String? = ""
    var fbAppId: String? = ""
}
