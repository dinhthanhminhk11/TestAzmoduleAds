package com.ads.control.config;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/config/AppsflyerConfig.class */
public class AppsflyerConfig {
    private boolean enableAppsflyer;
    private String appsflyerToken;
    private String eventAdImpression;

    public AppsflyerConfig(boolean enableAppsflyer) {
        this.enableAppsflyer = false;
        this.appsflyerToken = "";
        this.eventAdImpression = "";
        this.enableAppsflyer = enableAppsflyer;
    }

    public AppsflyerConfig(boolean enableAppsflyer, String appsflyerToken) {
        this.enableAppsflyer = false;
        this.appsflyerToken = "";
        this.eventAdImpression = "";
        this.enableAppsflyer = enableAppsflyer;
        this.appsflyerToken = appsflyerToken;
    }

    public boolean isEnableAppsflyer() {
        return this.enableAppsflyer;
    }

    public void setEnableAppsflyer(boolean enableAppsflyer) {
        this.enableAppsflyer = enableAppsflyer;
    }

    public String getAppsflyerToken() {
        return this.appsflyerToken;
    }

    public void setAppsflyerToken(String appsflyerToken) {
        this.appsflyerToken = appsflyerToken;
    }

    public String getEventAdImpression() {
        return this.eventAdImpression;
    }

    public void setEventAdImpression(String eventAdImpression) {
        this.eventAdImpression = eventAdImpression;
    }
}
