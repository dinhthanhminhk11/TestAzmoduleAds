package com.ads.control.admob

import android.app.Activity
import androidx.core.os.bundleOf
import arrow.core.Either
import arrow.core.left
import arrow.core.right
import com.ads.control.ads.AzAds
import com.ads.control.event.FirebaseAnalyticsUtil
import com.ads.control.util.AppLogger
import com.google.android.ump.ConsentDebugSettings
import com.google.android.ump.ConsentForm
import com.google.android.ump.ConsentInformation
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.FormError
import com.google.android.ump.UserMessagingPlatform
import kotlin.coroutines.resume
import kotlinx.coroutines.suspendCancellableCoroutine

class AdsConsentManager2(private val activity: Activity) {

    private val consentInformation: ConsentInformation by lazy {
        UserMessagingPlatform.getConsentInformation(activity.applicationContext)
    }

    suspend fun requestUMP(
        enableDebug: Boolean = false,
        testDevice: String = "",
        resetData: Boolean = false
    ): Either<UmpError, Unit> {
        val builder = ConsentRequestParameters.Builder()
        if (enableDebug) {
            val debugSettings = ConsentDebugSettings.Builder(activity)
                .setDebugGeography(ConsentDebugSettings.DebugGeography.DEBUG_GEOGRAPHY_EEA)
                .addTestDeviceHashedId(testDevice)
                .build()
            builder.setConsentDebugSettings(debugSettings)
        }
        val params = builder.setTagForUnderAgeOfConsent(false).build()
        if (resetData) {
            consentInformation.reset()
        }
        return coRequestConsentInfoUpdate(consentInformation, activity, params)
            .let { update ->
                when (update) {
                    is Either.Left -> update
                    is Either.Right -> {
                        val notRequireUmp = !consentInformation.isConsentFormAvailable
                        if (notRequireUmp) Unit.right() else privateLoadAndShowConsentForm()
                    }
                }
            }
            .logConsentGatheringFailed("ump_request_failed")
            .mapLeftUmpError()
    }

    suspend fun loadAndShowConsentForm(): Either<UmpError, Unit> {
        return privateLoadAndShowConsentForm()
            .logConsentGatheringFailed("ump_request_failed")
            .mapLeftUmpError()
    }

    private suspend fun privateLoadAndShowConsentForm(): Either<FormError, Unit> {
        return when (val loaded = coLoadConsentForm()) {
            is Either.Left -> loaded
            is Either.Right -> loaded.value.coShow()
        }
    }

    suspend fun showPrivacyOption(): Either<UmpError, Unit> {
        val result = coShowPrivacyOptionsForm()
        if (AdsConsentManager.isCMPConsent(activity)) {
            AzAds.getInstance().initAdsNetwork()
        }
        return result.logConsentResult().mapLeftUmpError()
    }

    private suspend fun coShowPrivacyOptionsForm(): Either<FormError, Unit> =
        suspendCancellableCoroutine { continuation ->
            UserMessagingPlatform.showPrivacyOptionsForm(activity) { formError ->
                if (continuation.isActive) {
                    continuation.resume(formError?.left() ?: Unit.right())
                }
            }
        }

    private suspend fun coLoadConsentForm(): Either<FormError, ConsentForm> =
        suspendCancellableCoroutine { continuation ->
            UserMessagingPlatform.loadConsentForm(activity, { form ->
                if (continuation.isActive) {
                    continuation.resume(form.right())
                }
            }, { error ->
                if (continuation.isActive) {
                    continuation.resume(error.left())
                }
            })
        }

    private suspend fun ConsentForm.coShow(): Either<FormError, Unit> {
        if (activity.isFinishing || activity.isDestroyed) {
            return FormError(0, "Activity is finishing or destroyed").left()
        }
        return suspendCancellableCoroutine { continuation ->
            show(activity) { formError ->
                if (continuation.isActive) {
                    continuation.resume(formError?.left() ?: Unit.right())
                }
            }
        }
    }

    private fun <R> Either<FormError, R>.logConsentGatheringFailed(eventName: String): Either<FormError, R> {
        onLeft {
            AppLogger.w(TAG, String.format("%s: %s", it.errorCode, it.message))
            val bundle = bundleOf("error_code" to it.errorCode, "error_msg" to it.message)
            FirebaseAnalyticsUtil.logEventTracking(activity, eventName, bundle)
        }
        return this
    }

    private fun <R> Either<FormError, R>.logConsentResult(): Either<FormError, R> {
        val result = logConsentGatheringFailed("ump_consent_failed")
        val bundle = bundleOf("consent" to AdsConsentManager.isCMPConsent(activity))
        FirebaseAnalyticsUtil.logEventTracking(activity, "ump_consent_result", bundle)
        return result
    }

    fun getCanRequestAd(): Boolean {
        val canRequestAd = AdsConsentManager.getConsentResult(activity)
        AzAds.getInstance().initAdsNetwork()
        return canRequestAd
    }

    companion object {
        const val TAG = "AdsConsentManager2"
    }
}

private fun <R> Either<FormError, R>.mapLeftUmpError(): Either<UmpError, R> =
    when (this) {
        is Either.Left -> Either.Left(value.errorCode.toUmpError())
        is Either.Right -> Either.Right(value)
    }

private suspend fun coRequestConsentInfoUpdate(
    consentInformation: ConsentInformation,
    activity: Activity,
    parameters: ConsentRequestParameters
): Either<FormError, Unit> = suspendCancellableCoroutine { continuation ->
    consentInformation.requestConsentInfoUpdate(activity, parameters, {
        if (continuation.isActive) {
            continuation.resume(Unit.right())
        }
    }, { error ->
        if (continuation.isActive) {
            continuation.resume(error.left())
        }
    })
}
