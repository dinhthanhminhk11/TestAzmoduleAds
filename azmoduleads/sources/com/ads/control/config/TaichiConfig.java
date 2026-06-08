package com.ads.control.config;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/config/TaichiConfig.class */
public class TaichiConfig {
    private boolean enableTaichi;
    private int day2ImpressionThreshold;
    private double revenueThresholdUsd;

    public TaichiConfig() {
        this.enableTaichi = true;
        this.day2ImpressionThreshold = 10;
        this.revenueThresholdUsd = 0.01d;
    }

    public TaichiConfig(boolean enableTaichi) {
        this.enableTaichi = true;
        this.day2ImpressionThreshold = 10;
        this.revenueThresholdUsd = 0.01d;
        this.enableTaichi = enableTaichi;
    }

    public boolean isEnableTaichi() {
        return this.enableTaichi;
    }

    public void setEnableTaichi(boolean enableTaichi) {
        this.enableTaichi = enableTaichi;
    }

    public int getDay2ImpressionThreshold() {
        return this.day2ImpressionThreshold;
    }

    public void setDay2ImpressionThreshold(int day2ImpressionThreshold) {
        this.day2ImpressionThreshold = day2ImpressionThreshold;
    }

    public double getRevenueThresholdUsd() {
        return this.revenueThresholdUsd;
    }

    public void setRevenueThresholdUsd(double revenueThresholdUsd) {
        this.revenueThresholdUsd = revenueThresholdUsd;
    }
}
