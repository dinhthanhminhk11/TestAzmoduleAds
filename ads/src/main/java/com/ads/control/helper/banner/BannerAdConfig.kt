package com.ads.control.helper.banner

import com.ads.control.helper.IAdsConfig

open class BannerAdConfig(
    override val idAds: String,
    override val canShowAds: Boolean,
    override val canReloadAds: Boolean
) : IAdsConfig {

    var collapsibleGravity: String? = null

    var listId: List<String> = emptyList()
        private set

    var usingInlineBanner: Boolean = false

    var maxHeight: Int = 50

    var usingLargeAnchoredBanner: Boolean = false
        private set

    fun setListId(list: List<String>): BannerAdConfig = apply {
        this.listId = list
    }

    fun setUsingInlineBanner(usingInline: Boolean): BannerAdConfig = apply {
        this.usingInlineBanner = usingInline
    }

    fun setMaxHeight(maxHeightDp: Int): BannerAdConfig = apply {
        this.maxHeight = maxHeightDp
    }

    fun asInlineBanner(maxHeightDp: Int = maxHeight): BannerAdConfig = apply {
        this.usingInlineBanner = true
        this.maxHeight = maxHeightDp
    }

    fun setUsingLargeAnchoredBanner(enable: Boolean): BannerAdConfig = apply {
        this.usingLargeAnchoredBanner = enable
    }
}
