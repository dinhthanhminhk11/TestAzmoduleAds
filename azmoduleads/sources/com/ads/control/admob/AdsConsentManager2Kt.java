package com.ads.control.admob;

import android.app.Activity;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.ads.control.billing.AppPurchase;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: AdsConsentManager2.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = AppPurchase.TYPE_IAP.SUBSCRIPTION, xi = 48, d1 = {"��*\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010��\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b��\u0010\u0003*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00030\u0001H\u0002\u001a.\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"mapLeftUmpError", "Larrow/core/Either;", "Lcom/ads/control/admob/UmpError;", "R", "Lcom/google/android/ump/FormError;", "coRequestConsentInfoUpdate", "", "Lcom/google/android/ump/ConsentInformation;", "activity", "Landroid/app/Activity;", "parameters", "Lcom/google/android/ump/ConsentRequestParameters;", "(Lcom/google/android/ump/ConsentInformation;Landroid/app/Activity;Lcom/google/android/ump/ConsentRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ads_release"})
@SourceDebugExtension({"SMAP\nAdsConsentManager2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdsConsentManager2.kt\ncom/ads/control/admob/AdsConsentManager2Kt\n+ 2 Either.kt\narrow/core/Either\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,187:1\n662#2,3:188\n426#3,11:191\n*S KotlinDebug\n*F\n+ 1 AdsConsentManager2.kt\ncom/ads/control/admob/AdsConsentManager2Kt\n*L\n168#1:188,3\n175#1:191,11\n*E\n"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/AdsConsentManager2Kt.class */
public final class AdsConsentManager2Kt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final <R> Either<UmpError, R> mapLeftUmpError(Either<? extends FormError, ? extends R> either) throws NoWhenBranchMatchedException {
        if (either instanceof Either.Left) {
            FormError it = (FormError) ((Either.Left) either).getValue();
            return new Either.Left<>(UmpErrorKt.toUmpError(it.getErrorCode()));
        }
        if (either instanceof Either.Right) {
            return new Either.Right<>(((Either.Right) either).getValue());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object coRequestConsentInfoUpdate(ConsentInformation $this$coRequestConsentInfoUpdate, Activity activity, ConsentRequestParameters parameters, Continuation<? super Either<? extends FormError, Unit>> continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuation continuation2 = cancellableContinuationImpl;
        $this$coRequestConsentInfoUpdate.requestConsentInfoUpdate(activity, parameters, new ConsentInformation.OnConsentInfoUpdateSuccessListener() { // from class: com.ads.control.admob.AdsConsentManager2Kt$coRequestConsentInfoUpdate$2$1
            public final void onConsentInfoUpdateSuccess() {
                if (continuation2.isActive()) {
                    Continuation continuation3 = continuation2;
                    Result.Companion companion = Result.Companion;
                    continuation3.resumeWith(Result.constructor-impl(EitherKt.right(Unit.INSTANCE)));
                }
            }
        }, new ConsentInformation.OnConsentInfoUpdateFailureListener() { // from class: com.ads.control.admob.AdsConsentManager2Kt$coRequestConsentInfoUpdate$2$2
            public final void onConsentInfoUpdateFailure(FormError error) {
                if (continuation2.isActive()) {
                    Continuation continuation3 = continuation2;
                    Result.Companion companion = Result.Companion;
                    continuation3.resumeWith(Result.constructor-impl(EitherKt.left(error)));
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
