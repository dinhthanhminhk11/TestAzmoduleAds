package com.ads.control.ads.wrapper;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/ads/wrapper/ApAdBase.class */
public abstract class ApAdBase {
    protected StatusAd status;

    abstract boolean isReady();

    public ApAdBase(StatusAd status) {
        this.status = StatusAd.AD_INIT;
        this.status = status;
    }

    public ApAdBase() {
        this.status = StatusAd.AD_INIT;
    }

    public StatusAd getStatus() {
        return this.status;
    }

    public void setStatus(StatusAd status) {
        this.status = status;
    }

    public boolean isNotReady() {
        return !isReady();
    }

    public boolean isLoading() {
        return this.status == StatusAd.AD_LOADING;
    }

    public boolean isLoadFail() {
        return this.status == StatusAd.AD_LOAD_FAIL;
    }
}
