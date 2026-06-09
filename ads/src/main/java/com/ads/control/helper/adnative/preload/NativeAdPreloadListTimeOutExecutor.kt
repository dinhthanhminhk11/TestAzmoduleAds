package com.ads.control.helper.adnative.preload

import android.app.Activity
import com.ads.control.ads.AzAds
import kotlinx.coroutines.launch

class NativeAdPreloadListTimeOutExecutor(
    val param: NativeAdPreloadParamListTimeOut
) : NativeAdPreloadTemplate() {

    private val TAG = "NativeAdPreload_List_Timeout"

    init {
        priorityOrder = param.listId
    }

    override fun getTAG(): String = TAG

    override fun requestAd(activity: Activity, buffer: Int) {
        logD("requestAd: list_timeout: ${param.listId} - buffer: $buffer")
        val first = inProgress.compareAndSet(false, true)
        totalBuffer.addAndGet(buffer)
        if (first) {
            action(NativePreloadState.Start)
        }
        for (i in 0 until buffer) {
            coroutineScope.launch {
                AzAds.getInstance().loadNativeListTimeOut(
                    activity,
                    param.listId,
                    param.listTimeOut,
                    param.layoutId,
                    getNativeAdCallback().invokeListenerAdCallback(getDefaultNativeCallback())
                )
            }
        }
    }

    override fun messageLog(message: String): String = "[INFO] [List_Timeout] $message"
}
