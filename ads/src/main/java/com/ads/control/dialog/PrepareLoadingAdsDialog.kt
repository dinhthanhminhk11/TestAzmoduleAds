package com.ads.control.dialog

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import com.ads.control.R

class PrepareLoadingAdsDialog(context: Context) : Dialog(context, R.style.AppTheme) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dialog_prepair_loading_ads)
    }

    fun hideLoadingAdsText() {
        findViewById<android.view.View>(R.id.loading_dialog_tv).visibility = android.view.View.INVISIBLE
    }
}
