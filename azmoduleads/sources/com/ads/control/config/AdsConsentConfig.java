package com.ads.control.config;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/config/AdsConsentConfig.class */
public class AdsConsentConfig {
    private Boolean enableUMP;
    private Boolean enableDebug = false;
    private String testDevice = "";
    private Boolean resetData = false;

    public AdsConsentConfig(Boolean enableUMP) {
        this.enableUMP = enableUMP;
    }

    public Boolean getEnableDebug() {
        return this.enableDebug;
    }

    public void setEnableDebug(Boolean enableDebug) {
        this.enableDebug = enableDebug;
    }

    public String getTestDevice() {
        return this.testDevice;
    }

    public void setTestDevice(String testDevice) {
        this.testDevice = testDevice;
    }

    public Boolean getResetData() {
        return this.resetData;
    }

    public void setResetData(Boolean resetData) {
        this.resetData = resetData;
    }
}
