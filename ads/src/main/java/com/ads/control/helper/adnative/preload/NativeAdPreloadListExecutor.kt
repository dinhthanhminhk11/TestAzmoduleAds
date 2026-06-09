package com.ads.control.helper.adnative.preload

import android.app.Activity
import com.ads.control.ads.AzAds
import kotlinx.coroutines.launch

class NativeAdPreloadListExecutor(
    val param: NativeAdPreloadParamList
) : NativeAdPreloadTemplate() {

    private val TAG = "NativeAdPreload_List"

    init {
        priorityOrder = param.listId
    }

    override fun getTAG(): String = TAG

    override fun requestAd(activity: Activity, buffer: Int) {
        logD("requestAd: list: ${param.listId} - buffer: $buffer")
        val first = inProgress.compareAndSet(false, true)
        totalBuffer.addAndGet(buffer)
        if (first) {
            action(NativePreloadState.Start)
        }
        for (i in 0 until buffer) {
            coroutineScope.launch {
                AzAds.getInstance().loadNativeList(
                    activity,
                    param.listId,
                    param.layoutId,
                    getNativeAdCallback().invokeListenerAdCallback(getDefaultNativeCallback())
                )
            }
        }
    }

    override fun messageLog(message: String): String = "[INFO] [List] $message"
}
