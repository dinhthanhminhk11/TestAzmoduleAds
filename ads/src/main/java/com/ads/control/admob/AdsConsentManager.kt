package com.ads.control.admob

import android.app.Activity
import android.content.Context
import android.os.Bundle
import com.ads.control.ads.AzAds
import com.ads.control.event.FirebaseAnalyticsUtil
import com.ads.control.listener.UMPResultListener
import com.ads.control.util.AppLogger
import com.ads.control.util.AppUtil
import com.google.android.ump.ConsentDebugSettings
import com.google.android.ump.ConsentInformation
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.FormError
import com.google.android.ump.UserMessagingPlatform
import java.util.concurrent.atomic.AtomicBoolean

@Deprecated("")
class AdsConsentManager(private val activity: Activity) {
    private var consentInformation: ConsentInformation? = null
    private val isCallbackUMPSuccess = AtomicBoolean(false)

    fun requestUMP(umpResultListener: UMPResultListener) {
        requestUMP(false, "", false, umpResultListener)
    }

    fun requestUMPIfRequired(umpResultListener: UMPResultListener) {
        requestUMPIfRequired(false, "", false, umpResultListener)
    }

    fun requestUMP(enableDebug: Boolean, testDevice: String, resetData: Boolean, umpResultListener: UMPResultListener) {
        val builder = ConsentRequestParameters.Builder()
        if (enableDebug) {
            val debugSettings = ConsentDebugSettings.Builder(activity)
                .setDebugGeography(1)
                .addTestDeviceHashedId(testDevice)
                .build()
            builder.setConsentDebugSettings(debugSettings)
        }
        val params = builder.setTagForUnderAgeOfConsent(false).build()
        consentInformation = UserMessagingPlatform.getConsentInformation(activity.applicationContext)
        if (resetData) {
            consentInformation!!.reset()
        }
        consentInformation!!.requestConsentInfoUpdate(activity, params, {
            UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity) { loadAndShowError ->
                handleDismissConsentForm(loadAndShowError, umpResultListener)
            }
        }, { requestConsentError ->
            handleConsentFormLoadFailure(requestConsentError, umpResultListener)
        })
    }

    fun requestUMPIfRequired(enableDebug: Boolean, testDevice: String, resetData: Boolean, umpResultListener: UMPResultListener) {
        val builder = ConsentRequestParameters.Builder()
        if (enableDebug) {
            val debugSettings = ConsentDebugSettings.Builder(activity)
                .setDebugGeography(1)
                .addTestDeviceHashedId(testDevice)
                .build()
            builder.setConsentDebugSettings(debugSettings)
        }
        val params = builder.setTagForUnderAgeOfConsent(false).build()
        consentInformation = UserMessagingPlatform.getConsentInformation(activity.applicationContext)
        if (resetData) {
            consentInformation!!.reset()
        }
        consentInformation!!.requestConsentInfoUpdate(activity, params, {
            if (isCMPConsent(activity)) {
                checkAndInitAdsIfCallBackReady(isCallbackUMPSuccess, activity, umpResultListener)
            } else {
                loadAndShowConsentForm(umpResultListener)
            }
        }, { requestConsentError ->
            handleConsentFormLoadFailure(requestConsentError, umpResultListener)
        })
    }

    fun showPrivacyOption(activity: Activity, umpResultListener: UMPResultListener) {
        UserMessagingPlatform.showPrivacyOptionsForm(activity) { formError ->
            if (formError != null) {
                logFormError(formError)
                FirebaseAnalyticsUtil.logEventTracking(activity, "ump_consent_failed", Bundle())
            }
            if (isCMPConsent(activity)) {
                AzAds.getInstance().initAdsNetwork()
            }
            val bundle = Bundle()
            bundle.putBoolean("consent", isCMPConsent(activity))
            FirebaseAnalyticsUtil.logEventTracking(activity, "ump_consent_result", bundle)
            umpResultListener.onCheckUMPSuccess(getConsentResult(activity))
        }
    }

    private fun handleDismissConsentForm(formError: FormError?, umpResultListener: UMPResultListener) {
        if (formError != null) {
            logFormError(formError)
            val bundleError = createBundleErrorForm(formError)
            FirebaseAnalyticsUtil.logEventTracking(activity, "ump_consent_failed", bundleError)
        }
        val bundle = Bundle()
        bundle.putBoolean("consent", isCMPConsent(activity))
        FirebaseAnalyticsUtil.logEventTracking(activity, "ump_consent_result", bundle)
        checkAndInitAdsIfCallBackReady(isCallbackUMPSuccess, activity, umpResultListener)
    }

    private fun handleConsentFormLoadFailure(requestConsentError: FormError, umpResultListener: UMPResultListener) {
        logFormError(requestConsentError)
        val bundleError = createBundleErrorForm(requestConsentError)
        FirebaseAnalyticsUtil.logEventTracking(activity, "ump_request_failed", bundleError)
        checkAndInitAdsIfCallBackReady(isCallbackUMPSuccess, activity, umpResultListener)
    }

    private fun logFormError(requestConsentError: FormError) {
        AppLogger.w(TAG, String.format("%s: %s", requestConsentError.errorCode, requestConsentError.message))
    }

    private fun createBundleErrorForm(requestConsentError: FormError): Bundle {
        val bundle = Bundle()
        bundle.putInt("error_code", requestConsentError.errorCode)
        bundle.putString("error_msg", requestConsentError.message)
        return bundle
    }

    fun loadAndShowConsentForm(umpResultListener: UMPResultListener) {
        UserMessagingPlatform.loadConsentForm(activity, { consentForm ->
            if (!isCMPConsent(activity)) {
                consentForm.show(activity) { loadAndShowError ->
                    handleDismissConsentForm(loadAndShowError, umpResultListener)
                }
            } else {
                checkAndInitAdsIfCallBackReady(isCallbackUMPSuccess, activity, umpResultListener)
            }
        }, { requestConsentError ->
            handleConsentFormLoadFailure(requestConsentError, umpResultListener)
        })
    }

    companion object {
        private var TAG = "AdsConsentManager"

        @JvmStatic
        fun isCMPConsent(activity: Activity): Boolean = getConsentResultStatus(activity) == 1

        private fun checkAndInitAdsIfCallBackReady(
            isCallbackUMPSuccess: AtomicBoolean,
            activity: Activity,
            umpResultListener: UMPResultListener
        ) {
            if (!isCallbackUMPSuccess.getAndSet(true)) {
                umpResultListener.onCheckUMPSuccess(getConsentResult(activity))
                AzAds.getInstance().initAdsNetwork()
            }
        }

        @JvmStatic
        fun getConsentResult(context: Context): Boolean {
            val sharedPref = context.getSharedPreferences(context.packageName + "_preferences", 0)
            val purposeConsents = sharedPref.getString("IABTCF_PurposeConsents", "") ?: ""
            AppLogger.d(TAG, "consentResult: $purposeConsents")
            if (purposeConsents.isNotEmpty()) {
                val purposeOneString = purposeConsents[0].toString()
                return purposeOneString == "1"
            }
            return true
        }

        @JvmStatic
        fun getConsentResultStatus(context: Context): Int {
            val sharedPref = context.getSharedPreferences(context.packageName + "_preferences", 0)
            val purposeConsents = sharedPref.getString("IABTCF_PurposeConsents", "") ?: ""
            val vendorConsents = sharedPref.getString("IABTCF_VendorConsents", "") ?: ""
            val bundle = Bundle()
            bundle.putInt("ump_manage_opt_purpose_consent", AppUtil.countCharInStr(purposeConsents, '1'))
            bundle.putInt("ump_manage_opt_vendor_consent", AppUtil.countCharInStr(vendorConsents, '1'))
            FirebaseAnalyticsUtil.logEventTracking(context, "ump_consent_result_status", bundle)
            val resultString = if (purposeConsents.isNotEmpty()) purposeConsents[0].toString() else null
            return resultString?.toInt() ?: -1
        }
    }
}
