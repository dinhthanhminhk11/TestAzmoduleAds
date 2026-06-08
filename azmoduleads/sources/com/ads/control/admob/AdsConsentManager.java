package com.ads.control.admob;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.ads.control.ads.AzAds;
import com.ads.control.event.FirebaseAnalyticsUtil;
import com.ads.control.listener.UMPResultListener;
import com.ads.control.util.AppLogger;
import com.ads.control.util.AppUtil;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import java.util.concurrent.atomic.AtomicBoolean;

@Deprecated
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/AdsConsentManager.class */
public class AdsConsentManager {
    private static String TAG = "AdsConsentManager";
    private ConsentInformation consentInformation;
    private Activity activity;
    private final AtomicBoolean isCallbackUMPSuccess = new AtomicBoolean(false);

    public AdsConsentManager(Activity activity) {
        this.activity = activity;
    }

    public void requestUMP(UMPResultListener umpResultListener) {
        requestUMP(false, "", false, umpResultListener);
    }

    public void requestUMPIfRequired(UMPResultListener umpResultListener) {
        requestUMPIfRequired(false, "", false, umpResultListener);
    }

    public void requestUMP(Boolean enableDebug, String testDevice, Boolean resetData, UMPResultListener umpResultListener) {
        ConsentRequestParameters.Builder builder = new ConsentRequestParameters.Builder();
        if (enableDebug.booleanValue()) {
            ConsentDebugSettings debugSettings = new ConsentDebugSettings.Builder(this.activity).setDebugGeography(1).addTestDeviceHashedId(testDevice).build();
            builder.setConsentDebugSettings(debugSettings);
        }
        ConsentRequestParameters params = builder.setTagForUnderAgeOfConsent(false).build();
        this.consentInformation = UserMessagingPlatform.getConsentInformation(this.activity.getApplicationContext());
        if (resetData.booleanValue()) {
            this.consentInformation.reset();
        }
        this.consentInformation.requestConsentInfoUpdate(this.activity, params, () -> {
            UserMessagingPlatform.loadAndShowConsentFormIfRequired(this.activity, loadAndShowError -> {
                handleDismissConsentForm(loadAndShowError, umpResultListener);
            });
        }, requestConsentError -> {
            handleConsentFormLoadFailure(requestConsentError, umpResultListener);
        });
    }

    public void requestUMPIfRequired(Boolean enableDebug, String testDevice, Boolean resetData, UMPResultListener umpResultListener) {
        ConsentRequestParameters.Builder builder = new ConsentRequestParameters.Builder();
        if (enableDebug.booleanValue()) {
            ConsentDebugSettings debugSettings = new ConsentDebugSettings.Builder(this.activity).setDebugGeography(1).addTestDeviceHashedId(testDevice).build();
            builder.setConsentDebugSettings(debugSettings);
        }
        ConsentRequestParameters params = builder.setTagForUnderAgeOfConsent(false).build();
        this.consentInformation = UserMessagingPlatform.getConsentInformation(this.activity.getApplicationContext());
        if (resetData.booleanValue()) {
            this.consentInformation.reset();
        }
        this.consentInformation.requestConsentInfoUpdate(this.activity, params, () -> {
            if (isCMPConsent(this.activity)) {
                checkAndInitAdsIfCallBackReady(this.isCallbackUMPSuccess, this.activity, umpResultListener);
            } else {
                loadAndShowConsentForm(umpResultListener);
            }
        }, requestConsentError -> {
            handleConsentFormLoadFailure(requestConsentError, umpResultListener);
        });
    }

    public void showPrivacyOption(Activity activity, UMPResultListener umpResultListener) {
        UserMessagingPlatform.showPrivacyOptionsForm(activity, formError -> {
            if (formError != null) {
                logFormError(formError);
                FirebaseAnalyticsUtil.logEventTracking(activity, "ump_consent_failed", new Bundle());
            }
            if (isCMPConsent(activity)) {
                AzAds.getInstance().initAdsNetwork();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("consent", isCMPConsent(activity));
            FirebaseAnalyticsUtil.logEventTracking(activity, "ump_consent_result", bundle);
            umpResultListener.onCheckUMPSuccess(getConsentResult(activity));
        });
    }

    static boolean isCMPConsent(Activity activity) {
        return getConsentResultStatus(activity) == 1;
    }

    private void handleDismissConsentForm(FormError formError, UMPResultListener umpResultListener) {
        if (formError != null) {
            logFormError(formError);
            Bundle bundleError = createBundleErrorForm(formError);
            FirebaseAnalyticsUtil.logEventTracking(this.activity, "ump_consent_failed", bundleError);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("consent", isCMPConsent(this.activity));
        FirebaseAnalyticsUtil.logEventTracking(this.activity, "ump_consent_result", bundle);
        checkAndInitAdsIfCallBackReady(this.isCallbackUMPSuccess, this.activity, umpResultListener);
    }

    private void handleConsentFormLoadFailure(FormError requestConsentError, UMPResultListener umpResultListener) {
        logFormError(requestConsentError);
        Bundle bundleError = createBundleErrorForm(requestConsentError);
        FirebaseAnalyticsUtil.logEventTracking(this.activity, "ump_request_failed", bundleError);
        checkAndInitAdsIfCallBackReady(this.isCallbackUMPSuccess, this.activity, umpResultListener);
    }

    private void logFormError(FormError requestConsentError) {
        AppLogger.INSTANCE.w(TAG, String.format("%s: %s", Integer.valueOf(requestConsentError.getErrorCode()), requestConsentError.getMessage()));
    }

    private Bundle createBundleErrorForm(FormError requestConsentError) {
        Bundle bundle = new Bundle();
        bundle.putInt("error_code", requestConsentError.getErrorCode());
        bundle.putString("error_msg", requestConsentError.getMessage());
        return bundle;
    }

    public void loadAndShowConsentForm(UMPResultListener umpResultListener) {
        UserMessagingPlatform.loadConsentForm(this.activity, consentForm -> {
            if (!isCMPConsent(this.activity)) {
                consentForm.show(this.activity, loadAndShowError -> {
                    handleDismissConsentForm(loadAndShowError, umpResultListener);
                });
            } else {
                checkAndInitAdsIfCallBackReady(this.isCallbackUMPSuccess, this.activity, umpResultListener);
            }
        }, requestConsentError -> {
            handleConsentFormLoadFailure(requestConsentError, umpResultListener);
        });
    }

    private static void checkAndInitAdsIfCallBackReady(AtomicBoolean isCallbackUMPSuccess, Activity activity, UMPResultListener umpResultListener) {
        if (!isCallbackUMPSuccess.getAndSet(true)) {
            umpResultListener.onCheckUMPSuccess(getConsentResult(activity));
            AzAds.getInstance().initAdsNetwork();
        }
    }

    public static boolean getConsentResult(Context context) {
        SharedPreferences sharedPref = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        String purposeConsents = sharedPref.getString("IABTCF_PurposeConsents", "");
        AppLogger.INSTANCE.d(TAG, "consentResult: " + purposeConsents);
        if (!purposeConsents.isEmpty()) {
            String purposeOneString = String.valueOf(purposeConsents.charAt(0));
            return purposeOneString.equals("1");
        }
        return true;
    }

    public static int getConsentResultStatus(Context context) {
        SharedPreferences sharedPref = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        String purposeConsents = sharedPref.getString("IABTCF_PurposeConsents", "");
        String vendorConsents = sharedPref.getString("IABTCF_VendorConsents", "");
        Bundle bundle = new Bundle();
        bundle.putInt("ump_manage_opt_purpose_consent", AppUtil.countCharInStr(purposeConsents, '1'));
        bundle.putInt("ump_manage_opt_vendor_consent", AppUtil.countCharInStr(vendorConsents, '1'));
        FirebaseAnalyticsUtil.logEventTracking(context, "ump_consent_result_status", bundle);
        String resultString = !purposeConsents.isEmpty() ? String.valueOf(purposeConsents.charAt(0)) : null;
        if (resultString != null) {
            return Integer.parseInt(resultString);
        }
        return -1;
    }
}
