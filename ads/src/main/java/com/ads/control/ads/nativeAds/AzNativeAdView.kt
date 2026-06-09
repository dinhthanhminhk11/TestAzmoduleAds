package com.ads.control.ads.nativeAds

import android.app.Activity
import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import android.widget.RelativeLayout
import com.ads.control.R
import com.ads.control.ads.AzAdCallback
import com.ads.control.ads.AzAds
import com.ads.control.ads.wrapper.ApNativeAd
import com.ads.control.util.AppLogger
import com.facebook.shimmer.ShimmerFrameLayout

class AzNativeAdView : RelativeLayout {
    private var layoutCustomNativeAd = 0
    private var layoutLoading: ShimmerFrameLayout? = null
    private var layoutPlaceHolder: FrameLayout? = null
    private val TAG = "AzNativeAdView"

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
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.AzNativeAdView, 0, 0)
        layoutCustomNativeAd = typedArray.getResourceId(R.styleable.AzNativeAdView_layoutCustomNativeAd, 0)
        val idLayoutLoading = typedArray.getResourceId(R.styleable.AzNativeAdView_layoutLoading, 0)
        if (idLayoutLoading != 0) {
            layoutLoading = LayoutInflater.from(context).inflate(idLayoutLoading, null) as ShimmerFrameLayout
        }
        init()
    }

    private fun init() {
        layoutPlaceHolder = FrameLayout(context)
        addView(layoutPlaceHolder)
        if (layoutLoading != null) {
            addView(layoutLoading)
        }
    }

    fun setLayoutCustomNativeAd(layoutCustomNativeAd: Int) {
        this.layoutCustomNativeAd = layoutCustomNativeAd
    }

    fun setLayoutLoading(idLayoutLoading: Int) {
        layoutLoading = LayoutInflater.from(context).inflate(idLayoutLoading, null) as ShimmerFrameLayout
        addView(layoutLoading)
    }

    fun populateNativeAdView(activity: Activity, nativeAd: ApNativeAd) {
        if (layoutLoading == null) {
            AppLogger.e(TAG, "populateNativeAdView error : layoutLoading not set")
        } else {
            AzAds.getInstance().populateNativeAdView(activity, nativeAd, layoutPlaceHolder!!, layoutLoading!!)
        }
    }

    fun loadNativeAd(activity: Activity, idAd: String) {
        loadNativeAd(activity, idAd, object : AzAdCallback() {})
    }

    fun loadNativeAd(activity: Activity, idAd: String, azAdCallback: AzAdCallback) {
        if (layoutLoading == null) {
            setLayoutLoading(R.layout.loading_native_medium)
        }
        if (layoutCustomNativeAd == 0) {
            layoutCustomNativeAd = R.layout.custom_native_admod_medium_rate
            setLayoutCustomNativeAd(layoutCustomNativeAd)
        }
        AzAds.getInstance().loadNativeAd(activity, idAd, layoutCustomNativeAd, layoutPlaceHolder!!, layoutLoading!!, azAdCallback)
    }

    fun loadNativeAd(activity: Activity, idAd: String, layoutCustomNativeAd: Int, idLayoutLoading: Int) {
        setLayoutLoading(idLayoutLoading)
        setLayoutCustomNativeAd(layoutCustomNativeAd)
        loadNativeAd(activity, idAd)
    }

    fun loadNativeAd(activity: Activity, idAd: String, layoutCustomNativeAd: Int, idLayoutLoading: Int, azAdCallback: AzAdCallback) {
        setLayoutLoading(idLayoutLoading)
        setLayoutCustomNativeAd(layoutCustomNativeAd)
        loadNativeAd(activity, idAd, azAdCallback)
    }
}
