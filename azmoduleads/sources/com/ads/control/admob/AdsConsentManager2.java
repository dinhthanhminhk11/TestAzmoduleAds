package com.ads.control.admob;

import android.app.Activity;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import arrow.core.Either;
import arrow.core.EitherKt;
import com.ads.control.ads.AzAds;
import com.ads.control.billing.AppPurchase;
import com.ads.control.event.FirebaseAnalyticsUtil;
import com.ads.control.util.AppLogger;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AdsConsentManager2.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��F\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\n\u0002\u0010\u000b\n��\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018�� &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J8\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\u0016J\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@¢\u0006\u0002\u0010\u0018J\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00100\u000eH\u0082@¢\u0006\u0002\u0010\u0018J\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0086@¢\u0006\u0002\u0010\u0018J\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00100\u000eH\u0082@¢\u0006\u0002\u0010\u0018J\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001e0\u000eH\u0082@¢\u0006\u0002\u0010\u0018J\u001e\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00100\u000e*\u00020\u001eH\u0082@¢\u0006\u0002\u0010 J2\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u0002H\"0\u000e\"\u0004\b��\u0010\"*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u0002H\"0\u000e2\u0006\u0010#\u001a\u00020\u0014H\u0002J*\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u0002H\"0\u000e\"\u0004\b��\u0010\"*\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u0002H\"0\u000eH\u0002J\u0006\u0010%\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n��R#\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006'"}, d2 = {"Lcom/ads/control/admob/AdsConsentManager2;", "", "activity", "Landroid/app/Activity;", "<init>", "(Landroid/app/Activity;)V", "consentInformation", "Lcom/google/android/ump/ConsentInformation;", "kotlin.jvm.PlatformType", "getConsentInformation", "()Lcom/google/android/ump/ConsentInformation;", "consentInformation$delegate", "Lkotlin/Lazy;", "requestUMP", "Larrow/core/Either;", "Lcom/ads/control/admob/UmpError;", "", "enableDebug", "", "testDevice", "", "resetData", "(ZLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadAndShowConsentForm", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "privateLoadAndShowConsentForm", "Lcom/google/android/ump/FormError;", "showPrivacyOption", "coShowPrivacyOptionsForm", "coLoadConsentForm", "Lcom/google/android/ump/ConsentForm;", "coShow", "(Lcom/google/android/ump/ConsentForm;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logConsentGatheringFailed", "R", "eventName", "logConsentResult", "getCanRequestAd", "Companion", "ads_release"})
@SourceDebugExtension({"SMAP\nAdsConsentManager2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdsConsentManager2.kt\ncom/ads/control/admob/AdsConsentManager2\n+ 2 Either.kt\narrow/core/EitherKt__EitherKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 Either.kt\narrow/core/Either\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1327#2,3:188\n1327#2,3:191\n426#3,11:194\n426#3,11:205\n426#3,11:216\n711#4:227\n1#5:228\n*S KotlinDebug\n*F\n+ 1 AdsConsentManager2.kt\ncom/ads/control/admob/AdsConsentManager2\n*L\n58#1:188,3\n77#1:191,3\n99#1:194,11\n109#1:205,11\n126#1:216,11\n137#1:227\n137#1:228\n*E\n"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/AdsConsentManager2.class */
public final class AdsConsentManager2 {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final Activity activity;

    @NotNull
    private final Lazy consentInformation$delegate;

    @NotNull
    public static final String TAG = "AdsConsentManager2";

    /* compiled from: AdsConsentManager2.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
    @DebugMetadata(f = "AdsConsentManager2.kt", l = {70}, nl = {71}, i = {}, s = {}, n = {}, m = "loadAndShowConsentForm", c = "com.ads.control.admob.AdsConsentManager2", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.admob.AdsConsentManager2$loadAndShowConsentForm$1, reason: invalid class name */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/AdsConsentManager2$loadAndShowConsentForm$1.class */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AdsConsentManager2.this.loadAndShowConsentForm((Continuation) this);
        }
    }

    /* compiled from: AdsConsentManager2.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
    @DebugMetadata(f = "AdsConsentManager2.kt", l = {76, 79}, nl = {77, 80}, i = {1, 1, 1, 1}, s = {"L$0", "L$1", "I$0", "I$1"}, n = {"$this$flatMap$iv", "it", "$i$f$flatMap", "$i$a$-flatMap-AdsConsentManager2$privateLoadAndShowConsentForm$2"}, m = "privateLoadAndShowConsentForm", c = "com.ads.control.admob.AdsConsentManager2", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.admob.AdsConsentManager2$privateLoadAndShowConsentForm$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/AdsConsentManager2$privateLoadAndShowConsentForm$1.class */
    static final class C00051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int I$0;
        int I$1;
        /* synthetic */ Object result;
        int label;

        C00051(Continuation<? super C00051> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AdsConsentManager2.this.privateLoadAndShowConsentForm((Continuation) this);
        }
    }

    /* compiled from: AdsConsentManager2.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
    @DebugMetadata(f = "AdsConsentManager2.kt", l = {57, 62}, nl = {58, 63}, i = {Admob.SPLASH_ADS, Admob.SPLASH_ADS, Admob.SPLASH_ADS, Admob.SPLASH_ADS, Admob.SPLASH_ADS, Admob.SPLASH_ADS, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "Z$1", "I$0", "I$1", "I$2"}, n = {"testDevice", "builder", "params", "enableDebug", "resetData", "notRequireUmp", "testDevice", "builder", "params", "$this$flatMap$iv", "it", "enableDebug", "resetData", "notRequireUmp", "$i$f$flatMap", "$i$a$-flatMap-AdsConsentManager2$requestUMP$2"}, m = "requestUMP", c = "com.ads.control.admob.AdsConsentManager2", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.admob.AdsConsentManager2$requestUMP$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/AdsConsentManager2$requestUMP$1.class */
    static final class C00061 extends ContinuationImpl {
        boolean Z$0;
        boolean Z$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int I$0;
        int I$1;
        int I$2;
        /* synthetic */ Object result;
        int label;

        C00061(Continuation<? super C00061> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AdsConsentManager2.this.requestUMP(false, null, false, (Continuation) this);
        }
    }

    /* compiled from: AdsConsentManager2.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
    @DebugMetadata(f = "AdsConsentManager2.kt", l = {88}, nl = {89}, i = {}, s = {}, n = {}, m = "showPrivacyOption", c = "com.ads.control.admob.AdsConsentManager2", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.admob.AdsConsentManager2$showPrivacyOption$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/AdsConsentManager2$showPrivacyOption$1.class */
    static final class C00071 extends ContinuationImpl {
        Object L$0;
        /* synthetic */ Object result;
        int label;

        C00071(Continuation<? super C00071> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return AdsConsentManager2.this.showPrivacyOption((Continuation) this);
        }
    }

    /* compiled from: AdsConsentManager2.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n��¨\u0006\u0006"}, d2 = {"Lcom/ads/control/admob/AdsConsentManager2$Companion;", "", "<init>", "()V", "TAG", "", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/admob/AdsConsentManager2$Companion.class */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        private Companion() {
        }
    }

    public AdsConsentManager2(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.consentInformation$delegate = LazyKt.lazy(() -> {
            return consentInformation_delegate$lambda$0(r1);
        });
    }

    private final ConsentInformation getConsentInformation() {
        return (ConsentInformation) this.consentInformation$delegate.getValue();
    }

    private static final ConsentInformation consentInformation_delegate$lambda$0(AdsConsentManager2 this$0) {
        return UserMessagingPlatform.getConsentInformation(this$0.activity.getApplicationContext());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object requestUMP(boolean r8, @org.jetbrains.annotations.NotNull java.lang.String r9, boolean r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super arrow.core.Either<? extends com.ads.control.admob.UmpError, kotlin.Unit>> r11) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instructions count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ads.control.admob.AdsConsentManager2.requestUMP(boolean, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object requestUMP$default(AdsConsentManager2 adsConsentManager2, boolean z, String str, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        return adsConsentManager2.requestUMP(z, str, z2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object loadAndShowConsentForm(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super arrow.core.Either<? extends com.ads.control.admob.UmpError, kotlin.Unit>> r6) throws kotlin.NoWhenBranchMatchedException {
        /*
            r5 = this;
            r0 = r6
            boolean r0 = r0 instanceof com.ads.control.admob.AdsConsentManager2.AnonymousClass1
            if (r0 == 0) goto L27
            r0 = r6
            com.ads.control.admob.AdsConsentManager2$loadAndShowConsentForm$1 r0 = (com.ads.control.admob.AdsConsentManager2.AnonymousClass1) r0
            r9 = r0
            r0 = r9
            int r0 = r0.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L27
            r0 = r9
            r1 = r0
            int r1 = r1.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            int r1 = r1 - r2
            r0.label = r1
            goto L32
        L27:
            com.ads.control.admob.AdsConsentManager2$loadAndShowConsentForm$1 r0 = new com.ads.control.admob.AdsConsentManager2$loadAndShowConsentForm$1
            r1 = r0
            r2 = r5
            r3 = r6
            r1.<init>(r3)
            r9 = r0
        L32:
            r0 = r9
            java.lang.Object r0 = r0.result
            r8 = r0
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r10 = r0
            r0 = r9
            int r0 = r0.label
            switch(r0) {
                case 0: goto L58;
                case 1: goto L79;
                default: goto L95;
            }
        L58:
            r0 = r8
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = r5
            r7 = r0
            r0 = r5
            r1 = r9
            r2 = r9
            r3 = r7
            r2.L$0 = r3
            r2 = r9
            r3 = 1
            r2.label = r3
            java.lang.Object r0 = r0.privateLoadAndShowConsentForm(r1)
            r1 = r0
            r2 = r10
            if (r1 != r2) goto L87
            r1 = r10
            return r1
        L79:
            r0 = r9
            java.lang.Object r0 = r0.L$0
            com.ads.control.admob.AdsConsentManager2 r0 = (com.ads.control.admob.AdsConsentManager2) r0
            r7 = r0
            r0 = r8
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = r8
        L87:
            r1 = r7
            r2 = r0; r0 = r1; r1 = r2; 
            arrow.core.Either r1 = (arrow.core.Either) r1
            java.lang.String r2 = "ump_request_failed"
            arrow.core.Either r0 = r0.logConsentGatheringFailed(r1, r2)
            arrow.core.Either r0 = com.ads.control.admob.AdsConsentManager2Kt.access$mapLeftUmpError(r0)
            return r0
        L95:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = r0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ads.control.admob.AdsConsentManager2.loadAndShowConsentForm(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object privateLoadAndShowConsentForm(kotlin.coroutines.Continuation<? super arrow.core.Either<? extends com.google.android.ump.FormError, kotlin.Unit>> r7) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ads.control.admob.AdsConsentManager2.privateLoadAndShowConsentForm(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object showPrivacyOption(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super arrow.core.Either<? extends com.ads.control.admob.UmpError, kotlin.Unit>> r6) {
        /*
            r5 = this;
            r0 = r6
            boolean r0 = r0 instanceof com.ads.control.admob.AdsConsentManager2.C00071
            if (r0 == 0) goto L27
            r0 = r6
            com.ads.control.admob.AdsConsentManager2$showPrivacyOption$1 r0 = (com.ads.control.admob.AdsConsentManager2.C00071) r0
            r12 = r0
            r0 = r12
            int r0 = r0.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L27
            r0 = r12
            r1 = r0
            int r1 = r1.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            int r1 = r1 - r2
            r0.label = r1
            goto L32
        L27:
            com.ads.control.admob.AdsConsentManager2$showPrivacyOption$1 r0 = new com.ads.control.admob.AdsConsentManager2$showPrivacyOption$1
            r1 = r0
            r2 = r5
            r3 = r6
            r1.<init>(r3)
            r12 = r0
        L32:
            r0 = r12
            java.lang.Object r0 = r0.result
            r11 = r0
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r13 = r0
            r0 = r12
            int r0 = r0.label
            switch(r0) {
                case 0: goto L58;
                case 1: goto L7c;
                default: goto Lb9;
            }
        L58:
            r0 = r11
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = r5
            r10 = r0
            r0 = r5
            r1 = r12
            r2 = r12
            r3 = r10
            r2.L$0 = r3
            r2 = r12
            r3 = 1
            r2.label = r3
            java.lang.Object r0 = r0.coShowPrivacyOptionsForm(r1)
            r1 = r0
            r2 = r13
            if (r1 != r2) goto L8d
            r1 = r13
            return r1
        L7c:
            r0 = r12
            java.lang.Object r0 = r0.L$0
            com.ads.control.admob.AdsConsentManager2 r0 = (com.ads.control.admob.AdsConsentManager2) r0
            r10 = r0
            r0 = r11
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = r11
        L8d:
            r1 = r10
            r2 = r0; r0 = r1; r1 = r2; 
            r7 = r1
            r1 = r7
            arrow.core.Either r1 = (arrow.core.Either) r1
            r8 = r1
            r10 = r0
            r0 = 0
            r9 = r0
            r0 = r5
            android.app.Activity r0 = r0.activity
            boolean r0 = com.ads.control.admob.AdsConsentManager.isCMPConsent(r0)
            if (r0 == 0) goto Lab
            com.ads.control.ads.AzAds r0 = com.ads.control.ads.AzAds.getInstance()
            r0.initAdsNetwork()
        Lab:
            r0 = r10
            r1 = r7
            arrow.core.Either r1 = (arrow.core.Either) r1
            arrow.core.Either r0 = r0.logConsentResult(r1)
            arrow.core.Either r0 = com.ads.control.admob.AdsConsentManager2Kt.access$mapLeftUmpError(r0)
            return r0
        Lb9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = r0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ads.control.admob.AdsConsentManager2.showPrivacyOption(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object coShowPrivacyOptionsForm(Continuation<? super Either<? extends FormError, Unit>> continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuation continuation2 = cancellableContinuationImpl;
        UserMessagingPlatform.showPrivacyOptionsForm(this.activity, new ConsentForm.OnConsentFormDismissedListener() { // from class: com.ads.control.admob.AdsConsentManager2$coShowPrivacyOptionsForm$2$1
            /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onConsentFormDismissed(com.google.android.ump.FormError r4) {
                /*
                    r3 = this;
                    r0 = r3
                    kotlinx.coroutines.CancellableContinuation<arrow.core.Either<? extends com.google.android.ump.FormError, kotlin.Unit>> r0 = r4
                    boolean r0 = r0.isActive()
                    if (r0 == 0) goto L36
                    r0 = r3
                    kotlinx.coroutines.CancellableContinuation<arrow.core.Either<? extends com.google.android.ump.FormError, kotlin.Unit>> r0 = r4
                    kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                    r5 = r0
                    r0 = r4
                    r1 = r0
                    if (r1 == 0) goto L20
                    arrow.core.Either r0 = arrow.core.EitherKt.left(r0)
                    r1 = r0
                    if (r1 != 0) goto L27
                L20:
                L21:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    arrow.core.Either r0 = arrow.core.EitherKt.right(r0)
                L27:
                    r6 = r0
                    r0 = r5
                    kotlin.Result$Companion r1 = kotlin.Result.Companion
                    r1 = r6
                    java.lang.Object r1 = kotlin.Result.constructor-impl(r1)
                    r0.resumeWith(r1)
                L36:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ads.control.admob.AdsConsentManager2$coShowPrivacyOptionsForm$2$1.onConsentFormDismissed(com.google.android.ump.FormError):void");
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object coLoadConsentForm(Continuation<? super Either<? extends FormError, ? extends ConsentForm>> continuation) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuation continuation2 = cancellableContinuationImpl;
        UserMessagingPlatform.loadConsentForm(this.activity, new UserMessagingPlatform.OnConsentFormLoadSuccessListener() { // from class: com.ads.control.admob.AdsConsentManager2$coLoadConsentForm$2$1
            public final void onConsentFormLoadSuccess(ConsentForm form) {
                if (continuation2.isActive()) {
                    Continuation continuation3 = continuation2;
                    Result.Companion companion = Result.Companion;
                    continuation3.resumeWith(Result.constructor-impl(EitherKt.right(form)));
                }
            }
        }, new UserMessagingPlatform.OnConsentFormLoadFailureListener() { // from class: com.ads.control.admob.AdsConsentManager2$coLoadConsentForm$2$2
            public final void onConsentFormLoadFailure(FormError error) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final Object coShow(ConsentForm $this$coShow, Continuation<? super Either<? extends FormError, Unit>> continuation) {
        if (this.activity.isFinishing() || this.activity.isDestroyed()) {
            return EitherKt.left(new FormError(0, "Activity is finishing or destroyed"));
        }
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuation continuation2 = cancellableContinuationImpl;
        $this$coShow.show(this.activity, new ConsentForm.OnConsentFormDismissedListener() { // from class: com.ads.control.admob.AdsConsentManager2$coShow$2$1
            /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onConsentFormDismissed(com.google.android.ump.FormError r4) {
                /*
                    r3 = this;
                    r0 = r3
                    kotlinx.coroutines.CancellableContinuation<arrow.core.Either<? extends com.google.android.ump.FormError, kotlin.Unit>> r0 = r4
                    boolean r0 = r0.isActive()
                    if (r0 == 0) goto L36
                    r0 = r3
                    kotlinx.coroutines.CancellableContinuation<arrow.core.Either<? extends com.google.android.ump.FormError, kotlin.Unit>> r0 = r4
                    kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
                    r5 = r0
                    r0 = r4
                    r1 = r0
                    if (r1 == 0) goto L20
                    arrow.core.Either r0 = arrow.core.EitherKt.left(r0)
                    r1 = r0
                    if (r1 != 0) goto L27
                L20:
                L21:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    arrow.core.Either r0 = arrow.core.EitherKt.right(r0)
                L27:
                    r6 = r0
                    r0 = r5
                    kotlin.Result$Companion r1 = kotlin.Result.Companion
                    r1 = r6
                    java.lang.Object r1 = kotlin.Result.constructor-impl(r1)
                    r0.resumeWith(r1)
                L36:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ads.control.admob.AdsConsentManager2$coShow$2$1.onConsentFormDismissed(com.google.android.ump.FormError):void");
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    private final <R> Either<FormError, R> logConsentGatheringFailed(Either<? extends FormError, ? extends R> either, String eventName) {
        if (either.isLeft()) {
            FormError it = (FormError) ((Either.Left) either).getValue();
            AppLogger appLogger = AppLogger.INSTANCE;
            Object[] objArr = {Integer.valueOf(it.getErrorCode()), it.getMessage()};
            String str = String.format("%s: %s", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            appLogger.w(TAG, str);
            Bundle bundle = BundleKt.bundleOf(new Pair[]{TuplesKt.to("error_code", Integer.valueOf(it.getErrorCode())), TuplesKt.to("error_msg", it.getMessage())});
            FirebaseAnalyticsUtil.logEventTracking(this.activity, eventName, bundle);
        }
        return either;
    }

    private final <R> Either<FormError, R> logConsentResult(Either<? extends FormError, ? extends R> either) {
        Either<FormError, R> eitherLogConsentGatheringFailed = logConsentGatheringFailed(either, "ump_consent_failed");
        Bundle bundle = BundleKt.bundleOf(new Pair[]{TuplesKt.to("consent", Boolean.valueOf(AdsConsentManager.isCMPConsent(this.activity)))});
        FirebaseAnalyticsUtil.logEventTracking(this.activity, "ump_consent_result", bundle);
        return eitherLogConsentGatheringFailed;
    }

    public final boolean getCanRequestAd() {
        boolean canRequestAd = AdsConsentManager.getConsentResult(this.activity);
        AzAds.getInstance().initAdsNetwork();
        return canRequestAd;
    }
}
