package com.ads.control.helper.banner;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ads.control.R;
import com.ads.control.admob.Admob;
import com.ads.control.ads.AzAds;
import com.ads.control.billing.AppPurchase;
import com.ads.control.funtion.AdCallback;
import com.ads.control.helper.AdsHelper;
import com.ads.control.helper.banner.params.AdBannerState;
import com.ads.control.helper.banner.params.BannerAdParam;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BannerAdHelper.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\b\u0016\u0018��2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0*J\u0006\u0010+\u001a\u00020\u0002J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\rH\u0002J\u0018\u0010/\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u00100\u001a\u00020 H\u0002J\u0010\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020\u0003H\u0016J\b\u00103\u001a\u00020-H\u0016J\b\u00104\u001a\u00020-H\u0014J\u000e\u00105\u001a\u00020��2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u00106\u001a\u00020��2\u0006\u00107\u001a\u00020&J\u000e\u00108\u001a\u00020��2\u0006\u00109\u001a\u00020\u001eJ\b\u0010:\u001a\u00020\u0018H\u0014J\u000e\u0010;\u001a\u00020-2\u0006\u0010<\u001a\u00020\u0018J\u000e\u0010=\u001a\u00020-2\u0006\u0010<\u001a\u00020\u0018J\u0006\u0010>\u001a\u00020-J\b\u0010?\u001a\u00020\u0018H\u0004J+\u0010@\u001a\u00020-2!\u0010A\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020-0BH\u0002J\u0010\u0010E\u001a\u00020-2\u0006\u0010F\u001a\u00020GH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n��R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0084\u0004¢\u0006\b\n��\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0084\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n��R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n��R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020&@BX\u0086\u000e¢\u0006\b\n��\u001a\u0004\b'\u0010(¨\u0006H"}, d2 = {"Lcom/ads/control/helper/banner/BannerAdHelper;", "Lcom/ads/control/helper/AdsHelper;", "Lcom/ads/control/helper/banner/BannerAdConfig;", "Lcom/ads/control/helper/banner/params/BannerAdParam;", "activity", "Landroid/app/Activity;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "config", "<init>", "(Landroid/app/Activity;Landroidx/lifecycle/LifecycleOwner;Lcom/ads/control/helper/banner/BannerAdConfig;)V", "adBannerState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/ads/control/helper/banner/params/AdBannerState;", "getAdBannerState", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "timeShowAdImpression", "", "getTimeShowAdImpression", "()J", "setTimeShowAdImpression", "(J)V", "listAdCallback", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/ads/control/funtion/AdCallback;", "resumeCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "shimmerLayoutView", "Lcom/facebook/shimmer/ShimmerFrameLayout;", "bannerContentView", "Landroid/widget/FrameLayout;", "bannerAdView", "Lcom/google/android/gms/ads/AdView;", "getBannerAdView", "()Lcom/google/android/gms/ads/AdView;", "setBannerAdView", "(Lcom/google/android/gms/ads/AdView;)V", "value", "", "isEnableListBanner", "()Z", "getBannerState", "Lkotlinx/coroutines/flow/StateFlow;", "getBannerAdConfig", "handleShowAds", "", "adsParam", "showAd", "adView", "requestAds", "param", "cancel", "loadBannerAd", "setShimmerLayoutView", "setEnableListBanner", "isEnable", "setBannerContentView", "nativeContentView", "getDefaultCallback", "registerAdListener", "adCallback", "unregisterAdListener", "unregisterAllAdListener", "invokeListenerAdCallback", "invokeAdListener", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "removeBannerCollapseIfNeed", "layout", "Landroid/view/ViewGroup;", "ads_release"})
@SourceDebugExtension({"SMAP\nBannerAdHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerAdHelper.kt\ncom/ads/control/helper/banner/BannerAdHelper\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,489:1\n298#2,2:490\n256#2,2:492\n326#2,4:495\n256#2,2:504\n256#2,2:506\n256#2,2:508\n34#3:494\n230#4,5:499\n1915#5,2:510\n*S KotlinDebug\n*F\n+ 1 BannerAdHelper.kt\ncom/ads/control/helper/banner/BannerAdHelper\n*L\n167#1:490,2\n168#1:492,2\n210#1:495,4\n314#1:504,2\n337#1:506,2\n338#1:508,2\n188#1:494\n276#1:499,5\n472#1:510,2\n*E\n"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/BannerAdHelper.class */
public class BannerAdHelper extends AdsHelper<BannerAdConfig, BannerAdParam> {

    @NotNull
    private final Activity activity;

    @NotNull
    private final LifecycleOwner lifecycleOwner;

    @NotNull
    private final BannerAdConfig config;

    @NotNull
    private final MutableStateFlow<AdBannerState> adBannerState;
    private long timeShowAdImpression;

    @NotNull
    private final CopyOnWriteArrayList<AdCallback> listAdCallback;

    @NotNull
    private final AtomicInteger resumeCount;

    @Nullable
    private ShimmerFrameLayout shimmerLayoutView;

    @Nullable
    private FrameLayout bannerContentView;

    @Nullable
    private AdView bannerAdView;
    private boolean isEnableListBanner;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerAdHelper(@NotNull Activity activity, @NotNull LifecycleOwner lifecycleOwner, @NotNull BannerAdConfig config) {
        super(activity, lifecycleOwner, config);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(config, "config");
        this.activity = activity;
        this.lifecycleOwner = lifecycleOwner;
        this.config = config;
        this.adBannerState = StateFlowKt.MutableStateFlow(canRequestAds() ? AdBannerState.None.INSTANCE : AdBannerState.Fail.INSTANCE);
        this.listAdCallback = new CopyOnWriteArrayList<>();
        this.resumeCount = new AtomicInteger(0);
        registerAdListener(getDefaultCallback());
        FlowKt.launchIn(FlowKt.onEach(getLifecycleEventState$ads_release(), new AnonymousClass1(null)), LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner));
        FlowKt.launchIn(FlowKt.onEach(FlowKt.debounce(getLifecycleEventState$ads_release(), 300L), new AnonymousClass2(null)), LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner));
        FlowKt.launchIn(FlowKt.onEach(this.adBannerState, new AnonymousClass3(null)), LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner));
        FlowKt.launchIn(FlowKt.onEach(this.adBannerState, new AnonymousClass4(null)), LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner));
    }

    @NotNull
    protected final MutableStateFlow<AdBannerState> getAdBannerState() {
        return this.adBannerState;
    }

    protected final long getTimeShowAdImpression() {
        return this.timeShowAdImpression;
    }

    protected final void setTimeShowAdImpression(long j) {
        this.timeShowAdImpression = j;
    }

    @Nullable
    public final AdView getBannerAdView() {
        return this.bannerAdView;
    }

    public final void setBannerAdView(@Nullable AdView adView) {
        this.bannerAdView = adView;
    }

    public final boolean isEnableListBanner() {
        return this.isEnableListBanner;
    }

    /* compiled from: BannerAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\f\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/lifecycle/Lifecycle$Event;"})
    @DebugMetadata(f = "BannerAdHelper.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.banner.BannerAdHelper$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    @SourceDebugExtension({"SMAP\nBannerAdHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerAdHelper.kt\ncom/ads/control/helper/banner/BannerAdHelper$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,489:1\n256#2,2:490\n256#2,2:492\n*S KotlinDebug\n*F\n+ 1 BannerAdHelper.kt\ncom/ads/control/helper/banner/BannerAdHelper$1\n*L\n92#1:490,2\n93#1:492,2\n*E\n"})
    /* renamed from: com.ads.control.helper.banner.BannerAdHelper$1, reason: invalid class name */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/BannerAdHelper$1.class */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Lifecycle.Event, Continuation<? super Unit>, Object> {
        int label;
        /* synthetic */ Object L$0;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = BannerAdHelper.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = value;
            return anonymousClass1;
        }

        public final Object invoke(Lifecycle.Event p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws Resources.NotFoundException {
            Lifecycle.Event it = (Lifecycle.Event) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    if (it == Lifecycle.Event.ON_CREATE && !BannerAdHelper.this.canRequestAds()) {
                        View view = BannerAdHelper.this.bannerContentView;
                        if (view != null) {
                            View $this$isVisible$iv = view;
                            $this$isVisible$iv.setVisibility(8);
                        }
                        View view2 = BannerAdHelper.this.shimmerLayoutView;
                        if (view2 != null) {
                            View $this$isVisible$iv2 = view2;
                            $this$isVisible$iv2.setVisibility(8);
                        }
                    }
                    if (it == Lifecycle.Event.ON_RESUME && !BannerAdHelper.this.canShowAds() && BannerAdHelper.this.isActiveState()) {
                        BannerAdHelper.this.cancel();
                    }
                    if (it == Lifecycle.Event.ON_STOP) {
                        BannerAdHelper bannerAdHelper = BannerAdHelper.this;
                        try {
                            Result.Companion companion = Result.Companion;
                            View bannerAdView = bannerAdHelper.getBannerAdView();
                            if (bannerAdView != null) {
                                ViewParent parent = bannerAdView.getParent();
                                ViewGroup parent2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                                if (parent2 != null) {
                                    parent2.removeView(bannerAdView);
                                }
                            }
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    }
                    if (it == Lifecycle.Event.ON_START) {
                        FrameLayout bannerContentView = BannerAdHelper.this.bannerContentView;
                        AdView bannerAdView2 = BannerAdHelper.this.getBannerAdView();
                        if (BannerAdHelper.this.canShowAds() && bannerContentView != null && bannerAdView2 != null) {
                            BannerAdHelper.this.showAd(bannerContentView, bannerAdView2);
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: BannerAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\f\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Landroidx/lifecycle/Lifecycle$Event;"})
    @DebugMetadata(f = "BannerAdHelper.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.banner.BannerAdHelper$2", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.banner.BannerAdHelper$2, reason: invalid class name */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/BannerAdHelper$2.class */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Lifecycle.Event, Continuation<? super Unit>, Object> {
        int label;
        /* synthetic */ Object L$0;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = BannerAdHelper.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = value;
            return anonymousClass2;
        }

        public final Object invoke(Lifecycle.Event p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Lifecycle.Event event = (Lifecycle.Event) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    if (event == Lifecycle.Event.ON_RESUME) {
                        BannerAdHelper.this.resumeCount.incrementAndGet();
                        BannerAdHelper.this.logZ$ads_release("Resume repeat " + BannerAdHelper.this.resumeCount.get() + " times");
                        if (!BannerAdHelper.this.isActiveState()) {
                            BannerAdHelper.this.logInterruptExecute$ads_release("Request when resume");
                        }
                    }
                    if (event == Lifecycle.Event.ON_RESUME && BannerAdHelper.this.resumeCount.get() > 1 && BannerAdHelper.this.getBannerAdView() != null && BannerAdHelper.this.canRequestAds() && BannerAdHelper.this.canReloadAd() && BannerAdHelper.this.isActiveState()) {
                        BannerAdHelper.this.logZ$ads_release("requestAds on resume");
                        BannerAdHelper.this.requestAds((BannerAdParam) BannerAdParam.Request.INSTANCE);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: BannerAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\f\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/ads/control/helper/banner/params/AdBannerState;"})
    @DebugMetadata(f = "BannerAdHelper.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.banner.BannerAdHelper$3", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.banner.BannerAdHelper$3, reason: invalid class name */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/BannerAdHelper$3.class */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<AdBannerState, Continuation<? super Unit>, Object> {
        int label;
        /* synthetic */ Object L$0;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = BannerAdHelper.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = value;
            return anonymousClass3;
        }

        public final Object invoke(AdBannerState p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            AdBannerState it = (AdBannerState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    BannerAdHelper.this.logZ$ads_release("adBannerState(" + it.getClass().getSimpleName() + ")");
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: BannerAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\f\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "adsParam", "Lcom/ads/control/helper/banner/params/AdBannerState;"})
    @DebugMetadata(f = "BannerAdHelper.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.banner.BannerAdHelper$4", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.banner.BannerAdHelper$4, reason: invalid class name */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/BannerAdHelper$4.class */
    static final class AnonymousClass4 extends SuspendLambda implements Function2<AdBannerState, Continuation<? super Unit>, Object> {
        int label;
        /* synthetic */ Object L$0;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass4 = BannerAdHelper.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = value;
            return anonymousClass4;
        }

        public final Object invoke(AdBannerState p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws Resources.NotFoundException {
            AdBannerState adsParam = (AdBannerState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    BannerAdHelper.this.handleShowAds(adsParam);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @NotNull
    public final StateFlow<AdBannerState> getBannerState() {
        return FlowKt.asStateFlow(this.adBannerState);
    }

    @NotNull
    public final BannerAdConfig getBannerAdConfig() {
        return this.config;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleShowAds(AdBannerState adsParam) throws Resources.NotFoundException {
        FrameLayout bannerContentView;
        View view = this.bannerContentView;
        if (view != null) {
            View $this$isGone$iv = view;
            boolean value$iv = (adsParam instanceof AdBannerState.Cancel) || !canShowAds();
            $this$isGone$iv.setVisibility(value$iv ? 8 : 0);
        }
        View view2 = this.shimmerLayoutView;
        if (view2 != null) {
            View $this$isVisible$iv = view2;
            boolean value$iv2 = (adsParam instanceof AdBannerState.Loading) && this.bannerAdView == null;
            $this$isVisible$iv.setVisibility(value$iv2 ? 0 : 8);
        }
        if ((adsParam instanceof AdBannerState.Loaded) && (bannerContentView = this.bannerContentView) != null) {
            showAd(bannerContentView, ((AdBannerState.Loaded) adsParam).getAdBanner());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showAd(FrameLayout bannerContentView, AdView adView) throws Resources.NotFoundException {
        FrameLayout $this$contains$iv = bannerContentView;
        View view$iv = (View) adView;
        if ($this$contains$iv.indexOfChild(view$iv) != -1) {
            logZ$ads_release("bannerContentView has contains adView");
            return;
        }
        bannerContentView.setBackgroundColor(-1);
        View divider = new View(bannerContentView.getContext());
        View view = new View(bannerContentView.getContext());
        divider.setBackgroundColor(-1973791);
        int oldHeight = adView.getHeight();
        removeBannerCollapseIfNeed(bannerContentView);
        int heightDivider = bannerContentView.getContext().getResources().getDimensionPixelOffset(R.dimen._1sdp);
        bannerContentView.removeAllViews();
        bannerContentView.addView(view, 0, oldHeight);
        ViewParent parent = adView.getParent();
        ViewGroup adViewParent = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (adViewParent != null) {
            adViewParent.removeView((View) adView);
        }
        bannerContentView.addView((View) adView, -1, -2);
        View $this$updateLayoutParams$iv = (View) adView;
        ViewGroup.LayoutParams layoutParams = $this$updateLayoutParams$iv.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        ViewGroup.LayoutParams params$iv = (FrameLayout.LayoutParams) layoutParams;
        FrameLayout.LayoutParams $this$showAd_u24lambda_u240_u240 = (FrameLayout.LayoutParams) params$iv;
        $this$showAd_u24lambda_u240_u240.setMargins(0, heightDivider, 0, 0);
        $this$showAd_u24lambda_u240_u240.gravity = 81;
        $this$updateLayoutParams$iv.setLayoutParams(params$iv);
        bannerContentView.addView(divider, -1, heightDivider);
    }

    @Override // com.ads.control.helper.AdsHelper
    public void requestAds(@NotNull BannerAdParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        logZ$ads_release("requestAds with param:" + param.getClass().getSimpleName());
        if (canRequestAds()) {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new C00191(param, this, null), 3, (Object) null);
        } else if (!isOnline$ads_release() && this.bannerAdView == null) {
            cancel();
        }
    }

    /* compiled from: BannerAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "BannerAdHelper.kt", l = {240}, nl = {243}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.banner.BannerAdHelper$requestAds$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.banner.BannerAdHelper$requestAds$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/BannerAdHelper$requestAds$1.class */
    static final class C00191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BannerAdParam $param;
        final /* synthetic */ BannerAdHelper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00191(BannerAdParam $param, BannerAdHelper $receiver, Continuation<? super C00191> continuation) {
            super(2, continuation);
            this.$param = $param;
            this.this$0 = $receiver;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new C00191(this.$param, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    BannerAdParam bannerAdParam = this.$param;
                    if (bannerAdParam instanceof BannerAdParam.Request) {
                        this.this$0.getFlagActive$ads_release().compareAndSet(false, true);
                        this.this$0.loadBannerAd();
                        break;
                    } else if (bannerAdParam instanceof BannerAdParam.Ready) {
                        this.this$0.getFlagActive$ads_release().compareAndSet(false, true);
                        this.this$0.setBannerAdView(((BannerAdParam.Ready) this.$param).getBannerAds());
                        this.label = 1;
                        if (this.this$0.getAdBannerState().emit(new AdBannerState.Loaded(((BannerAdParam.Ready) this.$param).getBannerAds()), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (!(bannerAdParam instanceof BannerAdParam.Clickable)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!this.this$0.isActiveState() || !this.this$0.canRequestAds() || !this.this$0.canReloadAd() || Intrinsics.areEqual(this.this$0.getAdBannerState().getValue(), AdBannerState.Loading.INSTANCE)) {
                            this.this$0.logInterruptExecute$ads_release("requestAds Clickable");
                            break;
                        } else if (this.this$0.getTimeShowAdImpression() + ((BannerAdParam.Clickable) this.$param).getMinimumTimeKeepAdsDisplay() < System.currentTimeMillis()) {
                            this.this$0.loadBannerAd();
                            break;
                        }
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ads.control.helper.AdsHelper
    public void cancel() {
        logZ$ads_release("cancel() called");
        getFlagActive$ads_release().compareAndSet(true, false);
        this.bannerAdView = null;
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new C00161(null), 3, (Object) null);
    }

    /* compiled from: BannerAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "BannerAdHelper.kt", l = {268}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.banner.BannerAdHelper$cancel$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.banner.BannerAdHelper$cancel$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/banner/BannerAdHelper$cancel$1.class */
    static final class C00161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00161(Continuation<? super C00161> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return BannerAdHelper.this.new C00161(continuation);
        }

        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BannerAdHelper.this.getAdBannerState().emit(AdBannerState.Cancel.INSTANCE, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    protected void loadBannerAd() {
        Object prevValue$iv;
        Object nextValue$iv;
        if (canRequestAds()) {
            MutableStateFlow $this$update$iv = this.adBannerState;
            do {
                prevValue$iv = $this$update$iv.getValue();
                nextValue$iv = (AdBannerState) AdBannerState.Loading.INSTANCE;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            if (this.isEnableListBanner) {
                logZ$ads_release("loadBannerAd List");
                AzAds.getInstance().loadBannerList(this.activity, this.config.getListId(), this.config.getCollapsibleGravity(), Boolean.valueOf(this.config.getUsingInlineBanner()), this.config.getMaxHeight(), Boolean.valueOf(this.config.getUsingLargeAnchoredBanner()), invokeListenerAdCallback());
            } else {
                logZ$ads_release("loadBannerAd");
                AzAds.getInstance().requestLoadBanner(this.activity, this.config.getIdAds(), getBannerAdConfig().getCollapsibleGravity(), Boolean.valueOf(this.config.getUsingInlineBanner()), this.config.getMaxHeight(), Boolean.valueOf(this.config.getUsingLargeAnchoredBanner()), invokeListenerAdCallback());
            }
        }
    }

    @NotNull
    public final BannerAdHelper setShimmerLayoutView(@NotNull ShimmerFrameLayout shimmerLayoutView) {
        Intrinsics.checkNotNullParameter(shimmerLayoutView, "shimmerLayoutView");
        BannerAdHelper $this$setShimmerLayoutView_u24lambda_u240 = this;
        try {
            Result.Companion companion = Result.Companion;
            $this$setShimmerLayoutView_u24lambda_u240.shimmerLayoutView = shimmerLayoutView;
            Lifecycle.State state = Lifecycle.State.CREATED;
            Lifecycle.State state2 = Lifecycle.State.RESUMED;
            Comparable currentState = $this$setShimmerLayoutView_u24lambda_u240.lifecycleOwner.getLifecycle().getCurrentState();
            boolean z = 0 <= currentState.compareTo(state) && currentState.compareTo(state2) <= 0;
            if (z && !$this$setShimmerLayoutView_u24lambda_u240.canRequestAds()) {
                View $this$isVisible$iv = (View) shimmerLayoutView;
                $this$isVisible$iv.setVisibility(8);
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return this;
    }

    @NotNull
    public final BannerAdHelper setEnableListBanner(boolean isEnable) {
        BannerAdHelper $this$setEnableListBanner_u24lambda_u240 = this;
        $this$setEnableListBanner_u24lambda_u240.isEnableListBanner = isEnable;
        return this;
    }

    @NotNull
    public final BannerAdHelper setBannerContentView(@NotNull FrameLayout nativeContentView) {
        Intrinsics.checkNotNullParameter(nativeContentView, "nativeContentView");
        BannerAdHelper $this$setBannerContentView_u24lambda_u240 = this;
        try {
            Result.Companion companion = Result.Companion;
            $this$setBannerContentView_u24lambda_u240.bannerContentView = nativeContentView;
            $this$setBannerContentView_u24lambda_u240.shimmerLayoutView = nativeContentView.findViewById(R.id.shimmer_container_banner);
            Lifecycle.State state = Lifecycle.State.CREATED;
            Lifecycle.State state2 = Lifecycle.State.RESUMED;
            Comparable currentState = $this$setBannerContentView_u24lambda_u240.lifecycleOwner.getLifecycle().getCurrentState();
            boolean z = 0 <= currentState.compareTo(state) && currentState.compareTo(state2) <= 0;
            if (z) {
                if (!$this$setBannerContentView_u24lambda_u240.canRequestAds()) {
                    FrameLayout $this$isVisible$iv = nativeContentView;
                    $this$isVisible$iv.setVisibility(8);
                    View view = $this$setBannerContentView_u24lambda_u240.shimmerLayoutView;
                    if (view != null) {
                        View $this$isVisible$iv2 = view;
                        $this$isVisible$iv2.setVisibility(8);
                    }
                }
                AdView bannerAd = $this$setBannerContentView_u24lambda_u240.bannerAdView;
                if ($this$setBannerContentView_u24lambda_u240.canShowAds() && bannerAd != null) {
                    $this$setBannerContentView_u24lambda_u240.showAd(nativeContentView, bannerAd);
                }
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return this;
    }

    @NotNull
    protected AdCallback getDefaultCallback() {
        return new AdCallback() { // from class: com.ads.control.helper.banner.BannerAdHelper.getDefaultCallback.1
            @Override // com.ads.control.funtion.AdCallback
            public void onAdImpression() {
                super.onAdImpression();
                BannerAdHelper.this.setTimeShowAdImpression(System.currentTimeMillis());
                BannerAdHelper.this.logZ$ads_release("timeShowAdImpression:" + BannerAdHelper.this.getTimeShowAdImpression());
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onBannerLoaded(AdView adView) {
                super.onBannerLoaded(adView);
                if (BannerAdHelper.this.isActiveState()) {
                    BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(BannerAdHelper.this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new BannerAdHelper$getDefaultCallback$1$onBannerLoaded$1(BannerAdHelper.this, adView, null), 3, (Object) null);
                    BannerAdHelper.this.logZ$ads_release("onBannerLoaded()");
                } else {
                    BannerAdHelper.this.logInterruptExecute$ads_release("onBannerLoaded");
                }
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(LoadAdError i) {
                super.onAdFailedToLoad(i);
                if (BannerAdHelper.this.isActiveState()) {
                    BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(BannerAdHelper.this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new BannerAdHelper$getDefaultCallback$1$onAdFailedToLoad$1(BannerAdHelper.this, null), 3, (Object) null);
                    BannerAdHelper.this.logZ$ads_release("onAdFailedToLoad()");
                } else {
                    BannerAdHelper.this.logInterruptExecute$ads_release("onAdFailedToLoad");
                }
            }
        };
    }

    public final void registerAdListener(@NotNull AdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        this.listAdCallback.add(adCallback);
    }

    public final void unregisterAdListener(@NotNull AdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        this.listAdCallback.remove(adCallback);
    }

    public final void unregisterAllAdListener() {
        this.listAdCallback.clear();
    }

    @NotNull
    protected final AdCallback invokeListenerAdCallback() {
        return new AdCallback() { // from class: com.ads.control.helper.banner.BannerAdHelper.invokeListenerAdCallback.1
            @Override // com.ads.control.funtion.AdCallback
            public void onNextAction() {
                super.onNextAction();
                BannerAdHelper.this.invokeAdListener(C00181::onNextAction$lambda$0);
            }

            private static final Unit onNextAction$lambda$0(AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onNextAction();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClosed() {
                super.onAdClosed();
                BannerAdHelper.this.invokeAdListener(C00181::onAdClosed$lambda$1);
            }

            private static final Unit onAdClosed$lambda$1(AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdClosed();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToLoad(LoadAdError i) {
                super.onAdFailedToLoad(i);
                BannerAdHelper.this.invokeAdListener((v1) -> {
                    return onAdFailedToLoad$lambda$2(r1, v1);
                });
            }

            private static final Unit onAdFailedToLoad$lambda$2(LoadAdError $i, AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdFailedToLoad($i);
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdFailedToShow(AdError adError) {
                super.onAdFailedToShow(adError);
                BannerAdHelper.this.invokeAdListener((v1) -> {
                    return onAdFailedToShow$lambda$3(r1, v1);
                });
            }

            private static final Unit onAdFailedToShow$lambda$3(AdError $adError, AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdFailedToShow($adError);
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdLoaded() {
                super.onAdLoaded();
                BannerAdHelper.this.invokeAdListener(C00181::onAdLoaded$lambda$4);
            }

            private static final Unit onAdLoaded$lambda$4(AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdLoaded();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdSplashReady() {
                super.onAdSplashReady();
                BannerAdHelper.this.invokeAdListener(C00181::onAdSplashReady$lambda$5);
            }

            private static final Unit onAdSplashReady$lambda$5(AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdSplashReady();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onInterstitialLoad(InterstitialAd interstitialAd) {
                super.onInterstitialLoad(interstitialAd);
                BannerAdHelper.this.invokeAdListener((v1) -> {
                    return onInterstitialLoad$lambda$6(r1, v1);
                });
            }

            private static final Unit onInterstitialLoad$lambda$6(InterstitialAd $interstitialAd, AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onInterstitialLoad($interstitialAd);
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdClicked() {
                super.onAdClicked();
                BannerAdHelper.this.invokeAdListener(C00181::onAdClicked$lambda$7);
            }

            private static final Unit onAdClicked$lambda$7(AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdClicked();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onAdImpression() {
                super.onAdImpression();
                BannerAdHelper.this.invokeAdListener(C00181::onAdImpression$lambda$8);
            }

            private static final Unit onAdImpression$lambda$8(AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onAdImpression();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onRewardAdLoaded(RewardedAd rewardedAd) {
                super.onRewardAdLoaded(rewardedAd);
                BannerAdHelper.this.invokeAdListener((v1) -> {
                    return onRewardAdLoaded$lambda$9(r1, v1);
                });
            }

            private static final Unit onRewardAdLoaded$lambda$9(RewardedAd $rewardedAd, AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onRewardAdLoaded($rewardedAd);
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onRewardAdLoaded(RewardedInterstitialAd rewardedAd) {
                super.onRewardAdLoaded(rewardedAd);
                BannerAdHelper.this.invokeAdListener((v1) -> {
                    return onRewardAdLoaded$lambda$10(r1, v1);
                });
            }

            private static final Unit onRewardAdLoaded$lambda$10(RewardedInterstitialAd $rewardedAd, AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onRewardAdLoaded($rewardedAd);
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onUnifiedNativeAdLoaded(NativeAd unifiedNativeAd) {
                Intrinsics.checkNotNullParameter(unifiedNativeAd, "unifiedNativeAd");
                super.onUnifiedNativeAdLoaded(unifiedNativeAd);
                BannerAdHelper.this.invokeAdListener((v1) -> {
                    return onUnifiedNativeAdLoaded$lambda$11(r1, v1);
                });
            }

            private static final Unit onUnifiedNativeAdLoaded$lambda$11(NativeAd $unifiedNativeAd, AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onUnifiedNativeAdLoaded($unifiedNativeAd);
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onInterstitialShow() {
                super.onInterstitialShow();
                BannerAdHelper.this.invokeAdListener(C00181::onInterstitialShow$lambda$12);
            }

            private static final Unit onInterstitialShow$lambda$12(AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onInterstitialShow();
                return Unit.INSTANCE;
            }

            @Override // com.ads.control.funtion.AdCallback
            public void onBannerLoaded(AdView adView) {
                super.onBannerLoaded(adView);
                BannerAdHelper.this.invokeAdListener((v1) -> {
                    return onBannerLoaded$lambda$13(r1, v1);
                });
            }

            private static final Unit onBannerLoaded$lambda$13(AdView $adView, AdCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onBannerLoaded($adView);
                return Unit.INSTANCE;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeAdListener(Function1<? super AdCallback, Unit> function1) {
        Iterable $this$forEach$iv = this.listAdCallback;
        for (Object element$iv : $this$forEach$iv) {
            function1.invoke(element$iv);
        }
    }

    private final void removeBannerCollapseIfNeed(ViewGroup layout) {
        String collapsibleGravity = this.config.getCollapsibleGravity();
        if (!(collapsibleGravity == null || collapsibleGravity.length() == 0)) {
            int childCount = layout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                AdView childAt = layout.getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                if (childAt instanceof AdView) {
                    childAt.destroy();
                    childAt.setVisibility(8);
                    layout.removeView(childAt);
                    return;
                }
            }
        }
    }
}
