package com.ads.control.config;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/config/AdjustConfig.class */
public class AdjustConfig {
    private boolean enableAdjust;
    private String adjustToken;
    private String eventNamePurchase = "purchase_item";
    private String eventAdImpressionValue = "";
    private String eventAdImpression = "";
    private String fbAppId = "";

    public AdjustConfig(Boolean enableAdjust, String adjustToken) {
        this.enableAdjust = false;
        this.adjustToken = "";
        this.enableAdjust = enableAdjust.booleanValue();
        this.adjustToken = adjustToken;
    }

    public String getAdjustToken() {
        return this.adjustToken;
    }

    public void setFbAppId(String fbAppId) {
        this.fbAppId = fbAppId;
    }

    public String getFbAppId() {
        return this.fbAppId;
    }

    public void setAdjustToken(String adjustToken) {
        this.adjustToken = adjustToken;
    }

    public String getEventNamePurchase() {
        return this.eventNamePurchase;
    }

    public void setEventNamePurchase(String eventNamePurchase) {
        this.eventNamePurchase = eventNamePurchase;
    }

    public String getEventAdImpressionValue() {
        return this.eventAdImpressionValue;
    }

    public void setEventAdImpressionValue(String eventAdImpressionValue) {
        this.eventAdImpressionValue = eventAdImpressionValue;
    }

    public String getEventAdImpression() {
        return this.eventAdImpression;
    }

    public void setEventAdImpression(String eventAdImpression) {
        this.eventAdImpression = eventAdImpression;
    }

    public void setEnableAdjust(boolean enableAdjust) {
        this.enableAdjust = enableAdjust;
    }

    public Boolean getEnableAdjust() {
        return Boolean.valueOf(this.enableAdjust);
    }
}
