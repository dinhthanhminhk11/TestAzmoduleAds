package com.ads.control.ads.bannerAds

import android.app.Activity
import android.content.Context
import android.util.AttributeSet
import android.widget.RelativeLayout
import com.ads.control.R
import com.ads.control.admob.Admob
import com.ads.control.ads.AzAdCallback
import com.ads.control.ads.AzAds
import com.ads.control.funtion.AdCallback

class AzBannerAdView : RelativeLayout {
    private val TAG = "AzBannerAdView"

    constructor(context: Context) : super(context) {
        init()
    }

    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs) {
        init(attrs)
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr) {
        init(attrs)
    }

    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(
        context, attrs, defStyleAttr, defStyleRes
    ) {
        init(attrs)
    }

    private fun init(attrs: AttributeSet?) {
        init()
    }

    private fun init() {
        inflate(context, R.layout.layout_banner_control, this)
    }

    fun loadBanner(activity: Activity, idBanner: String) {
        loadBanner(activity, idBanner, AzAdCallback())
    }

    fun loadBanner(activity: Activity, idBanner: String, azAdCallback: AzAdCallback) {
        AzAds.getInstance().loadBanner(activity, idBanner, azAdCallback)
    }

    fun loadInlineBanner(activity: Activity, idBanner: String) {
        Admob.getInstance().loadInlineBanner(activity, idBanner)
    }

    fun loadInlineBanner(activity: Activity, idBanner: String, adCallback: AdCallback) {
        Admob.getInstance().loadInlineBanner(activity, idBanner, adCallback)
    }

    fun loadBannerFragment(activity: Activity, idBanner: String) {
        AzAds.getInstance().loadBannerFragment(activity, idBanner, rootView)
    }

    fun loadBannerFragment(activity: Activity, idBanner: String, adCallback: AdCallback) {
        AzAds.getInstance().loadBannerFragment(activity, idBanner, rootView, adCallback)
    }

    fun loadInlineBannerFragment(activity: Activity, idBanner: String) {
        Admob.getInstance().loadInlineBannerFragment(activity, idBanner, rootView)
    }

    fun loadInlineBannerFragment(activity: Activity, idBanner: String, adCallback: AdCallback) {
        Admob.getInstance().loadInlineBannerFragment(activity, idBanner, rootView, adCallback)
    }
}
