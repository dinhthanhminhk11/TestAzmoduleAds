package com.ads.control.config;

import android.app.Application;
import java.util.ArrayList;
import java.util.List;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/config/AzAdConfig.class */
public class AzAdConfig {
    public static final String ENVIRONMENT_DEVELOP = "develop";
    public static final String ENVIRONMENT_PRODUCTION = "production";
    public static final String DEFAULT_TOKEN_FACEBOOK_SDK = "client_token";
    private int numberOfTimesReloadAds;
    private boolean isVariantDev;
    private AdjustConfig adjustConfig;
    private AdsConsentConfig adsConsentConfig;
    private AppsflyerConfig appsflyerConfig;
    private TaichiConfig taichiConfig;
    private String eventNamePurchase;
    private String idAdResume;
    private List<String> listIdAdResume;
    private List<String> listDeviceTest;
    private final Application application;
    private boolean enableAdResume;
    private String facebookClientToken;
    private int intervalInterstitialAd;

    public int getNumberOfTimesReloadAds() {
        return this.numberOfTimesReloadAds;
    }

    public void setNumberOfTimesReloadAds(int numberOfTimesReloadAds) {
        this.numberOfTimesReloadAds = numberOfTimesReloadAds;
    }

    public AzAdConfig(Application application) {
        this.numberOfTimesReloadAds = 0;
        this.isVariantDev = false;
        this.eventNamePurchase = "";
        this.listDeviceTest = new ArrayList();
        this.enableAdResume = false;
        this.facebookClientToken = DEFAULT_TOKEN_FACEBOOK_SDK;
        this.intervalInterstitialAd = 0;
        this.application = application;
    }

    public AzAdConfig(Application application, String environment) {
        this.numberOfTimesReloadAds = 0;
        this.isVariantDev = false;
        this.eventNamePurchase = "";
        this.listDeviceTest = new ArrayList();
        this.enableAdResume = false;
        this.facebookClientToken = DEFAULT_TOKEN_FACEBOOK_SDK;
        this.intervalInterstitialAd = 0;
        this.isVariantDev = environment.equals(ENVIRONMENT_DEVELOP);
        this.application = application;
    }

    public void setEnvironment(String environment) {
        this.isVariantDev = environment.equals(ENVIRONMENT_DEVELOP);
    }

    public AdjustConfig getAdjustConfig() {
        return this.adjustConfig;
    }

    public void setAdjustConfig(AdjustConfig adjustConfig) {
        this.adjustConfig = adjustConfig;
    }

    public AdsConsentConfig getAdsConsentConfig() {
        return this.adsConsentConfig;
    }

    public void setAdsConsentConfig(AdsConsentConfig adsConsentConfig) {
        this.adsConsentConfig = adsConsentConfig;
    }

    public AppsflyerConfig getAppsflyerConfig() {
        return this.appsflyerConfig;
    }

    public void setAppsflyerConfig(AppsflyerConfig appsflyerConfig) {
        this.appsflyerConfig = appsflyerConfig;
    }

    public TaichiConfig getTaichiConfig() {
        return this.taichiConfig;
    }

    public void setTaichiConfig(TaichiConfig taichiConfig) {
        this.taichiConfig = taichiConfig;
    }

    public String getEventNamePurchase() {
        return this.eventNamePurchase;
    }

    public void setEventNamePurchase(String name) {
        this.eventNamePurchase = name;
    }

    public Application getApplication() {
        return this.application;
    }

    public Boolean isVariantDev() {
        return Boolean.valueOf(this.isVariantDev);
    }

    public String getIdAdResume() {
        return this.idAdResume;
    }

    public List<String> getListIdAdResume() {
        return this.listIdAdResume;
    }

    public List<String> getListDeviceTest() {
        return this.listDeviceTest;
    }

    public void setListDeviceTest(List<String> listDeviceTest) {
        this.listDeviceTest = listDeviceTest;
    }

    public void setIdAdResume(String idAdResume) {
        this.idAdResume = idAdResume;
        this.enableAdResume = true;
    }

    public void setListIdAdResume(List<String> listIdAdResume) {
        this.listIdAdResume = listIdAdResume;
        this.enableAdResume = true;
    }

    public Boolean isEnableAdResume() {
        return Boolean.valueOf(this.enableAdResume);
    }

    public boolean isEnableAppsflyer() {
        if (this.appsflyerConfig == null) {
            return false;
        }
        return this.appsflyerConfig.isEnableAppsflyer();
    }

    public int getIntervalInterstitialAd() {
        return this.intervalInterstitialAd;
    }

    public void setIntervalInterstitialAd(int intervalInterstitialAd) {
        this.intervalInterstitialAd = intervalInterstitialAd;
    }

    public void setFacebookClientToken(String token) {
        this.facebookClientToken = token;
    }

    public String getFacebookClientToken() {
        return this.facebookClientToken;
    }
}
