package com.ads.control.helper.adnative.preload

import androidx.annotation.IntRange

data class NativeAdPreloadClientOption(
    val preloadAfterShow: Boolean = false,
    @param:IntRange(from = 1, to = 10) val preloadBuffer: Int = 1,
    val preloadOnResume: Boolean = true
) {

    class Builder {
        private var client = NativeAdPreloadClientOption()

        fun setPreloadAfterShow(preloadAfterShow: Boolean): Builder = apply {
            client = client.copy(preloadAfterShow = preloadAfterShow)
        }

        fun setPreloadBuffer(@IntRange(from = 1, to = 10) preloadBuffer: Int): Builder = apply {
            client = client.copy(preloadBuffer = preloadBuffer)
        }

        fun setPreloadOnResume(preloadOnResume: Boolean): Builder = apply {
            client = client.copy(preloadOnResume = preloadOnResume)
        }

        fun build(): NativeAdPreloadClientOption = client
    }

    companion object {
        @JvmStatic
        fun builder(): Builder = Builder()
    }
}
