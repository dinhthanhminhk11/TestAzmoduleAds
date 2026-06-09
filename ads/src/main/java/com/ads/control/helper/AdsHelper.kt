package com.ads.control.helper

import android.content.Context
import android.net.ConnectivityManager
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import com.ads.control.admob.AdsConsentManager
import com.ads.control.billing.AppPurchase
import com.ads.control.helper.params.IAdsParam
import com.ads.control.util.AppLogger
import java.util.concurrent.atomic.AtomicBoolean
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

abstract class AdsHelper<C : IAdsConfig, P : IAdsParam>(
    private val context: Context,
    private val lifecycleOwner: LifecycleOwner,
    private val config: C
) {

    private var tag: String = context.javaClass.simpleName

    internal val flagActive: AtomicBoolean = AtomicBoolean(false)

    internal val lifecycleEventState: MutableStateFlow<Lifecycle.Event> =
        MutableStateFlow(Lifecycle.Event.ON_ANY)

    var flagUserEnableReload: Boolean = true
        set(value) {
            field = value
            logZ("setFlagUserEnableReload($field)")
        }

    init {
        lifecycleOwner.lifecycle.addObserver(object : LifecycleEventObserver {
            override fun onStateChanged(source: LifecycleOwner, event: Lifecycle.Event) {
                lifecycleEventState.update { event }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    lifecycleOwner.lifecycle.removeObserver(this)
                }
            }
        })
    }

    abstract fun requestAds(param: P)

    abstract fun cancel()

    open fun canShowAds(): Boolean {
        return !AppPurchase.getInstance().isPurchased() &&
            config.canShowAds &&
            AdsConsentManager.getConsentResult(context)
    }

    open fun canRequestAds(): Boolean {
        return canShowAds() && isOnline()
    }

    fun setTagForDebug(tag: String) {
        this.tag = tag
    }

    fun isActiveState(): Boolean = flagActive.get()

    fun canReloadAd(): Boolean = config.canReloadAds && flagUserEnableReload

    internal fun logZ(message: String) {
        AppLogger.d(javaClass.simpleName, "$tag: $message")
    }

    internal fun logInterruptExecute(message: String) {
        logZ("$message not execute because has called cancel()")
    }

    internal fun isOnline(): Boolean {
        val netInfo = runCatching {
            (context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager)
                .activeNetworkInfo
        }.getOrNull()
        return netInfo != null && netInfo.isConnected
    }
}
