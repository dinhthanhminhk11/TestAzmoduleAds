package com.ads.control.ads.wrapper;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.LoadAdError;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/ads/wrapper/ApAdError.class */
public class ApAdError {
    private LoadAdError loadAdError;
    private AdError adError;
    private String message;

    public ApAdError(AdError adError) {
        this.message = "";
        this.adError = adError;
    }

    public ApAdError(LoadAdError loadAdError) {
        this.message = "";
        this.loadAdError = loadAdError;
    }

    public ApAdError(String message) {
        this.message = "";
        this.message = message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        if (this.loadAdError != null) {
            return this.loadAdError.getMessage();
        }
        if (this.adError != null) {
            return this.adError.getMessage();
        }
        if (!this.message.isEmpty()) {
            return this.message;
        }
        return "unknown error";
    }
}
