package com.ads.control.ads.wrapper

import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.LoadAdError

class ApAdError {
    private var loadAdError: LoadAdError? = null
    private var adError: AdError? = null
    private var message: String = ""

    constructor(adError: AdError?) {
        this.adError = adError
    }

    constructor(loadAdError: LoadAdError?) {
        this.loadAdError = loadAdError
    }

    constructor(message: String) {
        this.message = message
    }

    fun setMessage(message: String) {
        this.message = message
    }

    fun getMessage(): String {
        loadAdError?.let { return it.message }
        adError?.let { return it.message }
        if (message.isNotEmpty()) {
            return message
        }
        return "unknown error"
    }
}
