package com.ads.control.helper.adnative

import androidx.annotation.LayoutRes
import com.ads.control.helper.IAdsConfig
import com.ads.control.helper.adnative.params.AdNativeMediation
import com.ads.control.helper.adnative.params.NativeLayoutMediation
import com.ads.control.util.AppLogger
import com.google.android.gms.ads.nativead.NativeAd

class NativeAdConfig(
    override val idAds: String,
    override val canShowAds: Boolean,
    override val canReloadAds: Boolean,
    @param:LayoutRes val layoutId: Int
) : IAdsConfig {

    var listLayoutByMediation: List<NativeLayoutMediation> = emptyList()
        private set

    var listId: List<String> = emptyList()
        private set

    var listTimeout: List<Long> = emptyList()
        private set

    fun setListId(list: List<String>): NativeAdConfig = apply {
        this.listId = list
    }

    fun setListTimeout(list: List<Long>): NativeAdConfig = apply {
        this.listTimeout = list
    }

    fun setLayoutMediation(vararg layoutMediation: NativeLayoutMediation): NativeAdConfig = apply {
        this.listLayoutByMediation = layoutMediation.toList()
    }

    fun setLayoutMediation(listLayoutMediation: List<NativeLayoutMediation>): NativeAdConfig = apply {
        this.listLayoutByMediation = listLayoutMediation
    }

    @LayoutRes
    fun getLayoutIdByMediationNativeAd(nativeAd: NativeAd?): Int {
        val listLayout = listLayoutByMediation
        if (listLayout.isEmpty() || nativeAd == null) {
            return layoutId
        }
        val currentMediation = AdNativeMediation.get(nativeAd)
        val layout = listLayout.firstOrNull { currentMediation == it.mediationType }
            ?: return layoutId
        AppLogger.d(NativeAdHelper.TAG, "show with mediation ${layout.mediationType.name}")
        return layout.layoutId
    }
}
