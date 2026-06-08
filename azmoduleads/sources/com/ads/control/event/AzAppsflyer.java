package com.ads.control.event;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.ads.control.funtion.AdType;
import com.ads.control.util.AppLogger;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.adrevenue.AppsFlyerAdRevenue;
import com.appsflyer.adrevenue.adnetworks.generic.MediationNetwork;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.google.android.gms.ads.AdValue;
import java.util.Currency;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/event/AzAppsflyer.class */
public class AzAppsflyer {
    private static final String TAG = "AzAppsflyer";
    private Context context;
    private static AzAppsflyer azAppsflyer;
    public static boolean enableAppsflyer = false;

    public static AzAppsflyer getInstance() {
        if (azAppsflyer == null) {
            azAppsflyer = new AzAppsflyer();
        }
        return azAppsflyer;
    }

    public void init(Application context, String devKey) {
        init(context, devKey, false);
    }

    public void init(Application context, String devKey, boolean enableDebugLog) {
        this.context = context;
        AppsFlyerLib.getInstance().init(devKey, (AppsFlyerConversionListener) null, context);
        AppsFlyerLib.getInstance().start(context);
        AppsFlyerAdRevenue.Builder afRevenueBuilder = new AppsFlyerAdRevenue.Builder(context);
        AppsFlyerAdRevenue.initialize(afRevenueBuilder.build());
        AppsFlyerLib.getInstance().setDebugLog(enableDebugLog);
    }

    public void onTrackEventAddToCard(final String contentId) {
        Map<String, Object> eventValues = new HashMap<>();
        eventValues.put("af_content_id", contentId);
        AppsFlyerLib.getInstance().logEvent(this.context, "af_add_to_cart", eventValues, new AppsFlyerRequestListener() { // from class: com.ads.control.event.AzAppsflyer.1
            public void onSuccess() {
                AppLogger.INSTANCE.i(AzAppsflyer.TAG, "onTrackEventAddToCard contentId:" + contentId + " success ");
            }

            public void onError(int i, @NonNull String s) {
                AppLogger.INSTANCE.i(AzAppsflyer.TAG, "onTrackEventAddToCard contentId:" + contentId + " error: " + s);
            }
        });
    }

    void onTrackRevenuePurchase(float price, String currency, final String contentId, int typeIAP) {
        String type;
        if (typeIAP == 1) {
            type = "inapp";
        } else {
            type = "subs";
        }
        Map<String, Object> eventValues = new HashMap<>();
        eventValues.put("af_revenue", Float.valueOf(price));
        eventValues.put("af_content_id", contentId);
        eventValues.put("af_currency", currency);
        eventValues.put("af_content_type", type);
        AppsFlyerLib.getInstance().logEvent(this.context, "af_purchase", eventValues, new AppsFlyerRequestListener() { // from class: com.ads.control.event.AzAppsflyer.2
            public void onSuccess() {
                AppLogger.INSTANCE.i(AzAppsflyer.TAG, "onTrackRevenuePurchase contentId:" + contentId + " success ");
            }

            public void onError(int i, @NonNull String s) {
                AppLogger.INSTANCE.i(AzAppsflyer.TAG, "onTrackRevenuePurchase contentId:" + contentId + " error: " + s);
            }
        });
    }

    public void pushTrackEventAdmobNew(AdValue adValue, String idAd, AdType adType, String adMediationNetwork) {
        String monetization;
        switch (adMediationNetwork) {
            case "com.google.ads.mediation.applovin.ApplovinAdapter":
            case "com.google.ads.mediation.applovin.AppLovinMediationAdapter":
                monetization = "applovin";
                break;
            case "com.google.ads.mediation.fyber.FyberMediationAdapter":
                monetization = "fyber";
                break;
            case "com.google.ads.mediation.inmobi.InMobiAdapter":
                monetization = "inmobi";
                break;
            case "com.google.ads.mediation.ironsource.IronSourceAdapter":
            case "com.google.ads.mediation.ironsource.IronSourceRewardedAdapter":
                monetization = "ironsource";
                break;
            case "com.vungle.mediation.VungleInterstitialAdapter":
            case "com.vungle.mediation.VungleAdapter":
                monetization = "vungle";
                break;
            case "com.google.ads.mediation.facebook.FacebookAdapter":
            case "com.google.ads.mediation.facebook.FacebookMediationAdapter":
                monetization = "facebook";
                break;
            case "com.mbridge.msdk":
            case "com.google.ads.mediation.mintegral.MintegralMediationAdapter":
                monetization = "mintegral";
                break;
            case "com.pangle.ads":
            case "com.google.ads.mediation.pangle.PangleMediationAdapter":
                monetization = "pangle";
                break;
            case "com.google.ads.mediation.unity.UnityAdapter":
            case "com.google.ads.mediation.unity.UnityMediationAdapter":
                monetization = "unity";
                break;
            default:
                monetization = "admob";
                break;
        }
        AppLogger.INSTANCE.i(TAG, "pushTrackEventAdmob  enableAppsflyer:" + enableAppsflyer + " --- value: " + (adValue.getValueMicros() / 1000000.0d) + " -- adType: " + adType.toString() + " -- monetization: " + monetization);
        if (enableAppsflyer) {
            Map<String, String> customParams = new HashMap<>();
            customParams.put("ad_type", adType.toString());
            AppsFlyerAdRevenue.logAdRevenue(monetization, MediationNetwork.googleadmob, Currency.getInstance(Locale.US), Double.valueOf(adValue.getValueMicros() / 1000000.0d), customParams);
        }
    }

    public void updateServerUninstallToken(Application context, String token) {
        AppsFlyerLib.getInstance().updateServerUninstallToken(context, token);
    }

    public void onTrackRevenue(Context context, String eventName, float revenue, String currency) {
    }

    public void onTrackRevenuePurchase(float revenue, String currency) {
    }
}
