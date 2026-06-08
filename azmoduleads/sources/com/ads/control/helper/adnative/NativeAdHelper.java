package com.ads.control.helper.adnative;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ads.control.admob.Admob;
import com.ads.control.ads.AzAdCallback;
import com.ads.control.ads.AzAds;
import com.ads.control.ads.wrapper.ApAdError;
import com.ads.control.ads.wrapper.ApNativeAd;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.AdOptionVisibility;
import com.ads.control.helper.AdsHelper;
import com.ads.control.helper.adnative.callback.NativeAdCallback;
import com.ads.control.helper.adnative.params.AdNativeState;
import com.ads.control.helper.adnative.params.NativeAdParam;
import com.ads.control.helper.adnative.preload.NativeAdPreload;
import com.ads.control.helper.adnative.preload.NativeAdPreloadClientOption;
import com.ads.control.util.AppLogger;
import com.facebook.shimmer.ShimmerFrameLayout;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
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

/* compiled from: NativeAdHelper.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018�� Q2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001QB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u00100\u001a\u00020��2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u00101\u001a\u00020��2\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u00102\u001a\u00020��2\u0006\u00103\u001a\u00020(J\u000e\u00104\u001a\u00020��2\u0006\u00103\u001a\u00020(J\u000e\u00105\u001a\u00020��2\u0006\u00106\u001a\u00020+J\u001a\u00107\u001a\u00020\u001d2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bJ\u0010\u00109\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\u0011H\u0002J+\u0010;\u001a\u00020\u001d2!\u0010<\u001a\u001d\u0012\u0013\u0012\u00110+¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u001d0\u001bH\u0002J\b\u0010?\u001a\u00020\u001dH\u0007J\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00110AJ\u0006\u0010B\u001a\u00020\u0002J\u0010\u0010C\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010D\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010E\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001cH\u0002J\b\u0010F\u001a\u00020\u0019H\u0002J\u0010\u0010G\u001a\u00020\u001d2\u0006\u0010H\u001a\u00020\u0003H\u0016J\b\u0010I\u001a\u00020\u001dH\u0016J\u000e\u0010J\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020\u0019J\u000e\u0010L\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020\u0019J\u0006\u0010M\u001a\u00020\u001dJ\u0014\u0010N\u001a\u00020\u001d*\u00020O2\u0006\u0010P\u001a\u00020(H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n��R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n��R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n��R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n��R\u001c\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n��R\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u0004\u0018\u00010\u001c2\b\u0010$\u001a\u0004\u0018\u00010\u001c@BX\u0086\u000e¢\u0006\b\n��\u001a\u0004\b&\u0010'R\u001e\u0010)\u001a\u00020(2\u0006\u0010$\u001a\u00020(@BX\u0086\u000e¢\u0006\b\n��\u001a\u0004\b)\u0010*R\u001e\u0010,\u001a\u00020+2\u0006\u0010$\u001a\u00020+@BX\u0086\u000e¢\u0006\b\n��\u001a\u0004\b-\u0010.R\u001e\u0010/\u001a\u00020(2\u0006\u0010$\u001a\u00020(@BX\u0086\u000e¢\u0006\b\n��\u001a\u0004\b/\u0010*¨\u0006R"}, d2 = {"Lcom/ads/control/helper/adnative/NativeAdHelper;", "Lcom/ads/control/helper/AdsHelper;", "Lcom/ads/control/helper/adnative/NativeAdConfig;", "Lcom/ads/control/helper/adnative/params/NativeAdParam;", "activity", "Landroid/app/Activity;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "config", "<init>", "(Landroid/app/Activity;Landroidx/lifecycle/LifecycleOwner;Lcom/ads/control/helper/adnative/NativeAdConfig;)V", "nativeAdCallback", "Lcom/ads/control/helper/adnative/callback/NativeAdCallback;", "preload", "Lcom/ads/control/helper/adnative/preload/NativeAdPreload;", "adNativeState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/ads/control/helper/adnative/params/AdNativeState;", "resumeCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "shimmerLayoutView", "Lcom/facebook/shimmer/ShimmerFrameLayout;", "nativeContentView", "Landroid/widget/FrameLayout;", "lifecycleNativeCallback", "Lcom/ads/control/ads/AzAdCallback;", "onCustomShowView", "Lkotlin/Function1;", "Lcom/ads/control/ads/wrapper/ApNativeAd;", "", "adVisibility", "Lcom/ads/control/helper/AdOptionVisibility;", "getAdVisibility", "()Lcom/ads/control/helper/AdOptionVisibility;", "setAdVisibility", "(Lcom/ads/control/helper/AdOptionVisibility;)V", "value", "nativeAd", "getNativeAd", "()Lcom/ads/control/ads/wrapper/ApNativeAd;", "", "isEnablePreload", "()Z", "Lcom/ads/control/helper/adnative/preload/NativeAdPreloadClientOption;", "preloadClientOption", "getPreloadClientOption", "()Lcom/ads/control/helper/adnative/preload/NativeAdPreloadClientOption;", "isEnableListNative", "setShimmerLayoutView", "setNativeContentView", "setEnablePreload", "isEnable", "setEnableListNative", "setPreloadAdOption", "option", "setCustomContentView", "onCustom", "handleShowAds", "adsParam", "ensureEnablePreload", "block", "Lkotlin/ParameterName;", "name", "resetState", "getAdNativeState", "Lkotlinx/coroutines/flow/StateFlow;", "getNativeAdConfig", "createNativeAds", "createOrGetAdPreload", "setAndUpdateNativeLoaded", "getDefaultCallback", "requestAds", "param", "cancel", "registerAdListener", "adCallback", "unregisterAdListener", "unregisterAllAdListener", "checkAdVisibility", "Landroid/view/View;", "isVisible", "Companion", "ads_release"})
@SourceDebugExtension({"SMAP\nNativeAdHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeAdHelper.kt\ncom/ads/control/helper/adnative/NativeAdHelper\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,518:1\n230#2,5:519\n*S KotlinDebug\n*F\n+ 1 NativeAdHelper.kt\ncom/ads/control/helper/adnative/NativeAdHelper\n*L\n293#1:519,5\n*E\n"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper.class */
public final class NativeAdHelper extends AdsHelper<NativeAdConfig, NativeAdParam> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final Activity activity;

    @NotNull
    private final LifecycleOwner lifecycleOwner;

    @NotNull
    private final NativeAdConfig config;

    @NotNull
    private final NativeAdCallback nativeAdCallback;

    @NotNull
    private final NativeAdPreload preload;

    @NotNull
    private final MutableStateFlow<AdNativeState> adNativeState;

    @NotNull
    private final AtomicInteger resumeCount;

    @Nullable
    private ShimmerFrameLayout shimmerLayoutView;

    @Nullable
    private FrameLayout nativeContentView;

    @NotNull
    private final AzAdCallback lifecycleNativeCallback;

    @Nullable
    private Function1<? super ApNativeAd, Unit> onCustomShowView;

    @NotNull
    private AdOptionVisibility adVisibility;

    @Nullable
    private ApNativeAd nativeAd;
    private boolean isEnablePreload;

    @NotNull
    private NativeAdPreloadClientOption preloadClientOption;
    private boolean isEnableListNative;

    @NotNull
    public static final String TAG = "NativeAdHelper";

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$WhenMappings.class */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdOptionVisibility.values().length];
            try {
                iArr[AdOptionVisibility.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AdOptionVisibility.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAdHelper(@NotNull Activity activity, @NotNull LifecycleOwner lifecycleOwner, @NotNull NativeAdConfig config) {
        super(activity, lifecycleOwner, config);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(config, "config");
        this.activity = activity;
        this.lifecycleOwner = lifecycleOwner;
        this.config = config;
        this.nativeAdCallback = new NativeAdCallback();
        this.preload = NativeAdPreload.Companion.getInstance();
        this.adNativeState = StateFlowKt.MutableStateFlow(canRequestAds() ? AdNativeState.None.INSTANCE : AdNativeState.Fail.INSTANCE);
        this.resumeCount = new AtomicInteger(0);
        this.lifecycleNativeCallback = NativeAdCallback.invokeListenerAdCallback$default(this.nativeAdCallback, null, 1, null);
        this.adVisibility = AdOptionVisibility.GONE;
        this.preloadClientOption = new NativeAdPreloadClientOption(false, 0, false, 7, null);
        FlowKt.launchIn(FlowKt.onEach(getLifecycleEventState$ads_release(), new AnonymousClass1(null)), LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner));
        FlowKt.launchIn(FlowKt.onEach(FlowKt.debounce(getLifecycleEventState$ads_release(), 300L), new AnonymousClass2(null)), LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner));
        FlowKt.launchIn(FlowKt.onEach(this.adNativeState, new AnonymousClass3(null)), LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner));
        FlowKt.launchIn(FlowKt.onEach(this.adNativeState, new AnonymousClass4(null)), LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner));
    }

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\u0003\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n��¨\u0006\u0006"}, d2 = {"Lcom/ads/control/helper/adnative/NativeAdHelper$Companion;", "", "<init>", "()V", "TAG", "", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$Companion.class */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        private Companion() {
        }
    }

    @NotNull
    public final AdOptionVisibility getAdVisibility() {
        return this.adVisibility;
    }

    public final void setAdVisibility(@NotNull AdOptionVisibility adOptionVisibility) {
        Intrinsics.checkNotNullParameter(adOptionVisibility, "<set-?>");
        this.adVisibility = adOptionVisibility;
    }

    @Nullable
    public final ApNativeAd getNativeAd() {
        return this.nativeAd;
    }

    public final boolean isEnablePreload() {
        return this.isEnablePreload;
    }

    @NotNull
    public final NativeAdPreloadClientOption getPreloadClientOption() {
        return this.preloadClientOption;
    }

    public final boolean isEnableListNative() {
        return this.isEnableListNative;
    }

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\f\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/lifecycle/Lifecycle$Event;"})
    @DebugMetadata(f = "NativeAdHelper.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.NativeAdHelper$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.adnative.NativeAdHelper$1, reason: invalid class name */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$1.class */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Lifecycle.Event, Continuation<? super Unit>, Object> {
        int label;
        /* synthetic */ Object L$0;

        /* compiled from: NativeAdHelper.kt */
        @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
        /* renamed from: com.ads.control.helper.adnative.NativeAdHelper$1$WhenMappings */
        /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$1$WhenMappings.class */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Lifecycle.Event.values().length];
                try {
                    iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[Lifecycle.Event.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = NativeAdHelper.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = value;
            return anonymousClass1;
        }

        public final Object invoke(Lifecycle.Event p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
            Lifecycle.Event it = (Lifecycle.Event) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    switch (WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
                        case 1:
                            if (NativeAdHelper.this.isEnableListNative()) {
                                NativeAdCallback nativeAdCallback$ads_release = NativeAdHelper.this.preload.getNativeAdCallback$ads_release(NativeAdHelper.this.config.getListId(), NativeAdHelper.this.config.getLayoutId());
                                if (nativeAdCallback$ads_release != null) {
                                    nativeAdCallback$ads_release.registerAdListener(NativeAdHelper.this.lifecycleNativeCallback);
                                    break;
                                }
                            } else {
                                NativeAdCallback nativeAdCallback$ads_release2 = NativeAdHelper.this.preload.getNativeAdCallback$ads_release(NativeAdHelper.this.config.getIdAds(), NativeAdHelper.this.config.getLayoutId());
                                if (nativeAdCallback$ads_release2 != null) {
                                    nativeAdCallback$ads_release2.registerAdListener(NativeAdHelper.this.lifecycleNativeCallback);
                                    break;
                                }
                            }
                            break;
                        case AppPurchase.TYPE_IAP.SUBSCRIPTION /* 2 */:
                            if (NativeAdHelper.this.isEnableListNative()) {
                                NativeAdCallback nativeAdCallback$ads_release3 = NativeAdHelper.this.preload.getNativeAdCallback$ads_release(NativeAdHelper.this.config.getListId(), NativeAdHelper.this.config.getLayoutId());
                                if (nativeAdCallback$ads_release3 != null) {
                                    nativeAdCallback$ads_release3.unregisterAdListener(NativeAdHelper.this.lifecycleNativeCallback);
                                    break;
                                }
                            } else {
                                NativeAdCallback nativeAdCallback$ads_release4 = NativeAdHelper.this.preload.getNativeAdCallback$ads_release(NativeAdHelper.this.config.getIdAds(), NativeAdHelper.this.config.getLayoutId());
                                if (nativeAdCallback$ads_release4 != null) {
                                    nativeAdCallback$ads_release4.unregisterAdListener(NativeAdHelper.this.lifecycleNativeCallback);
                                    break;
                                }
                            }
                            break;
                    }
                    if (it == Lifecycle.Event.ON_CREATE && !NativeAdHelper.this.canRequestAds()) {
                        FrameLayout frameLayout = NativeAdHelper.this.nativeContentView;
                        if (frameLayout != null) {
                            NativeAdHelper.this.checkAdVisibility(frameLayout, false);
                        }
                        View view = NativeAdHelper.this.shimmerLayoutView;
                        if (view != null) {
                            NativeAdHelper.this.checkAdVisibility(view, false);
                        }
                    }
                    if (it == Lifecycle.Event.ON_RESUME && !NativeAdHelper.this.canShowAds() && NativeAdHelper.this.isActiveState()) {
                        NativeAdHelper.this.cancel();
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\f\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Landroidx/lifecycle/Lifecycle$Event;"})
    @DebugMetadata(f = "NativeAdHelper.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.NativeAdHelper$2", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.adnative.NativeAdHelper$2, reason: invalid class name */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$2.class */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Lifecycle.Event, Continuation<? super Unit>, Object> {
        int label;
        /* synthetic */ Object L$0;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = NativeAdHelper.this.new AnonymousClass2(continuation);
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
                        NativeAdHelper.this.resumeCount.incrementAndGet();
                        NativeAdHelper.this.logZ$ads_release("Resume repeat " + NativeAdHelper.this.resumeCount.get() + " times");
                    }
                    if (event == Lifecycle.Event.ON_RESUME && NativeAdHelper.this.resumeCount.get() > 1 && NativeAdHelper.this.getNativeAd() != null && NativeAdHelper.this.canRequestAds() && NativeAdHelper.this.canReloadAd() && NativeAdHelper.this.isActiveState()) {
                        NativeAdHelper.this.requestAds((NativeAdParam) NativeAdParam.Request.ResumeRequest.INSTANCE);
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\f\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/ads/control/helper/adnative/params/AdNativeState;"})
    @DebugMetadata(f = "NativeAdHelper.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.NativeAdHelper$3", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.adnative.NativeAdHelper$3, reason: invalid class name */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$3.class */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<AdNativeState, Continuation<? super Unit>, Object> {
        int label;
        /* synthetic */ Object L$0;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = NativeAdHelper.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = value;
            return anonymousClass3;
        }

        public final Object invoke(AdNativeState p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            AdNativeState it = (AdNativeState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    NativeAdHelper.this.logZ$ads_release("adNativeState(" + it.getClass().getSimpleName() + ")");
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\f\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\u0010��\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "adsParam", "Lcom/ads/control/helper/adnative/params/AdNativeState;"})
    @DebugMetadata(f = "NativeAdHelper.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.NativeAdHelper$4", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.adnative.NativeAdHelper$4, reason: invalid class name */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$4.class */
    static final class AnonymousClass4 extends SuspendLambda implements Function2<AdNativeState, Continuation<? super Unit>, Object> {
        int label;
        /* synthetic */ Object L$0;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass4 = NativeAdHelper.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = value;
            return anonymousClass4;
        }

        public final Object invoke(AdNativeState p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
            AdNativeState adsParam = (AdNativeState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    NativeAdHelper.this.handleShowAds(adsParam);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @NotNull
    public final NativeAdHelper setShimmerLayoutView(@NotNull ShimmerFrameLayout shimmerLayoutView) {
        Intrinsics.checkNotNullParameter(shimmerLayoutView, "shimmerLayoutView");
        NativeAdHelper $this$setShimmerLayoutView_u24lambda_u240 = this;
        try {
            Result.Companion companion = Result.Companion;
            $this$setShimmerLayoutView_u24lambda_u240.shimmerLayoutView = shimmerLayoutView;
            Lifecycle.State state = Lifecycle.State.CREATED;
            Lifecycle.State state2 = Lifecycle.State.RESUMED;
            Comparable currentState = $this$setShimmerLayoutView_u24lambda_u240.lifecycleOwner.getLifecycle().getCurrentState();
            boolean z = 0 <= currentState.compareTo(state) && currentState.compareTo(state2) <= 0;
            if (z && !$this$setShimmerLayoutView_u24lambda_u240.canRequestAds()) {
                $this$setShimmerLayoutView_u24lambda_u240.checkAdVisibility((View) shimmerLayoutView, false);
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return this;
    }

    @NotNull
    public final NativeAdHelper setNativeContentView(@NotNull FrameLayout nativeContentView) {
        Intrinsics.checkNotNullParameter(nativeContentView, "nativeContentView");
        NativeAdHelper $this$setNativeContentView_u24lambda_u240 = this;
        try {
            Result.Companion companion = Result.Companion;
            $this$setNativeContentView_u24lambda_u240.nativeContentView = nativeContentView;
            Lifecycle.State state = Lifecycle.State.CREATED;
            Lifecycle.State state2 = Lifecycle.State.RESUMED;
            Comparable currentState = $this$setNativeContentView_u24lambda_u240.lifecycleOwner.getLifecycle().getCurrentState();
            boolean z = 0 <= currentState.compareTo(state) && currentState.compareTo(state2) <= 0;
            if (z && !$this$setNativeContentView_u24lambda_u240.canRequestAds()) {
                $this$setNativeContentView_u24lambda_u240.checkAdVisibility(nativeContentView, false);
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return this;
    }

    @NotNull
    public final NativeAdHelper setEnablePreload(boolean isEnable) {
        NativeAdHelper $this$setEnablePreload_u24lambda_u240 = this;
        $this$setEnablePreload_u24lambda_u240.isEnablePreload = isEnable;
        return this;
    }

    @NotNull
    public final NativeAdHelper setEnableListNative(boolean isEnable) {
        NativeAdHelper $this$setEnableListNative_u24lambda_u240 = this;
        $this$setEnableListNative_u24lambda_u240.isEnableListNative = isEnable;
        return this;
    }

    @NotNull
    public final NativeAdHelper setPreloadAdOption(@NotNull NativeAdPreloadClientOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        NativeAdHelper $this$setPreloadAdOption_u24lambda_u240 = this;
        $this$setPreloadAdOption_u24lambda_u240.preloadClientOption = option;
        return this;
    }

    public final void setCustomContentView(@NotNull Function1<? super ApNativeAd, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onCustom");
        this.onCustomShowView = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleShowAds(AdNativeState adsParam) throws NoWhenBranchMatchedException {
        FrameLayout frameLayout = this.nativeContentView;
        if (frameLayout != null) {
            checkAdVisibility(frameLayout, !(adsParam instanceof AdNativeState.Cancel) && canShowAds());
        }
        ShimmerFrameLayout shimmerFrameLayout = this.shimmerLayoutView;
        if (shimmerFrameLayout != null) {
            checkAdVisibility((View) shimmerFrameLayout, (adsParam instanceof AdNativeState.Loading) && this.nativeAd == null);
        }
        if (adsParam instanceof AdNativeState.Loaded) {
            if (this.nativeContentView != null && this.shimmerLayoutView != null) {
                if (this.onCustomShowView != null) {
                    Function1<? super ApNativeAd, Unit> function1 = this.onCustomShowView;
                    if (function1 != null) {
                        function1.invoke(((AdNativeState.Loaded) adsParam).getAdNative());
                    }
                } else {
                    AzAds.getInstance().populateNativeAdView(this.activity, ((AdNativeState.Loaded) adsParam).getAdNative(), this.nativeContentView, this.shimmerLayoutView);
                }
                if (AzAds.getInstance().isShowMessageTester().booleanValue()) {
                    this.activity.runOnUiThread(() -> {
                        handleShowAds$lambda$0(r1);
                    });
                }
            }
            ensureEnablePreload((v1) -> {
                return handleShowAds$lambda$1(r1, v1);
            });
        }
    }

    private static final void handleShowAds$lambda$0(NativeAdHelper this$0) {
        Toast.makeText(this$0.activity, "Show native : " + this$0.config.getIdAds(), 1).show();
    }

    private static final Unit handleShowAds$lambda$1(NativeAdHelper this$0, NativeAdPreloadClientOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        if (option.getPreloadAfterShow()) {
            if (this$0.isEnableListNative) {
                if (this$0.preload.getNativeAdBuffer(this$0.config.getListId(), this$0.config.getLayoutId()).isEmpty()) {
                    this$0.preload.preload(this$0.activity, this$0.config.getListId(), this$0.config.getLayoutId(), option.getPreloadBuffer());
                }
            } else if (this$0.preload.getNativeAdBuffer(this$0.config.getIdAds(), this$0.config.getLayoutId()).isEmpty()) {
                this$0.preload.preload(this$0.activity, this$0.config.getIdAds(), this$0.config.getLayoutId(), option.getPreloadBuffer());
            }
        }
        return Unit.INSTANCE;
    }

    private final void ensureEnablePreload(Function1<? super NativeAdPreloadClientOption, Unit> function1) {
        if (this.isEnablePreload) {
            function1.invoke(this.preloadClientOption);
        }
    }

    @Deprecated(message = "Using cancel()")
    public final void resetState() {
        logZ$ads_release("resetState()");
        cancel();
    }

    @NotNull
    public final StateFlow<AdNativeState> getAdNativeState() {
        return FlowKt.asStateFlow(this.adNativeState);
    }

    @NotNull
    public final NativeAdConfig getNativeAdConfig() {
        return this.config;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createNativeAds(Activity activity) {
        Object prevValue$iv;
        Object nextValue$iv;
        if (canRequestAds()) {
            MutableStateFlow $this$update$iv = this.adNativeState;
            do {
                prevValue$iv = $this$update$iv.getValue();
                nextValue$iv = (AdNativeState) AdNativeState.Loading.INSTANCE;
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new C00092(activity, null), 3, (Object) null);
        }
    }

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "NativeAdHelper.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.NativeAdHelper$createNativeAds$2", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.adnative.NativeAdHelper$createNativeAds$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$createNativeAds$2.class */
    static final class C00092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ Activity $activity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00092(Activity $activity, Continuation<? super C00092> continuation) {
            super(2, continuation);
            this.$activity = $activity;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return NativeAdHelper.this.new C00092(this.$activity, continuation);
        }

        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    if (NativeAdHelper.this.isEnableListNative()) {
                        if (!NativeAdHelper.this.config.getListTimeout().isEmpty()) {
                            AzAds.getInstance().loadNativeListTimeOut(this.$activity, NativeAdHelper.this.config.getListId(), NativeAdHelper.this.config.getListTimeout(), NativeAdHelper.this.config.getLayoutId(), NativeAdHelper.this.nativeAdCallback.invokeListenerAdCallback(NativeAdHelper.this.getDefaultCallback()));
                            NativeAdHelper.this.logZ$ads_release("createNativeAds List Timeout");
                        } else {
                            AzAds.getInstance().loadNativeList(this.$activity, NativeAdHelper.this.config.getListId(), NativeAdHelper.this.config.getLayoutId(), NativeAdHelper.this.nativeAdCallback.invokeListenerAdCallback(NativeAdHelper.this.getDefaultCallback()));
                            NativeAdHelper.this.logZ$ads_release("createNativeAds List");
                        }
                    } else {
                        AzAds.getInstance().loadNativeAdResultCallback(this.$activity, NativeAdHelper.this.config.getIdAds(), NativeAdHelper.this.config.getLayoutId(), NativeAdHelper.this.nativeAdCallback.invokeListenerAdCallback(NativeAdHelper.this.getDefaultCallback()));
                        NativeAdHelper.this.logZ$ads_release("createNativeAds");
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createOrGetAdPreload(Activity activity) {
        if (canRequestAds()) {
            if (this.isEnablePreload) {
                if (this.isEnableListNative) {
                    if (this.preload.isPreloadAvailable(this.config.getListId(), this.config.getLayoutId())) {
                        NativeAdCallback cb = this.preload.getNativeAdCallback$ads_release(this.config.getListId(), this.config.getLayoutId());
                        if (cb != null) {
                            cb.unregisterAdListener(this.lifecycleNativeCallback);
                            cb.registerAdListener(this.lifecycleNativeCallback);
                        }
                        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new C00102(activity, null), 3, (Object) null);
                        return;
                    }
                    createNativeAds(activity);
                    return;
                }
                if (this.preload.isPreloadAvailable(this.config.getIdAds(), this.config.getLayoutId())) {
                    NativeAdCallback cb2 = this.preload.getNativeAdCallback$ads_release(this.config.getIdAds(), this.config.getLayoutId());
                    if (cb2 != null) {
                        cb2.unregisterAdListener(this.lifecycleNativeCallback);
                        cb2.registerAdListener(this.lifecycleNativeCallback);
                    }
                    BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new C00114(activity, null), 3, (Object) null);
                    return;
                }
                createNativeAds(activity);
                return;
            }
            createNativeAds(activity);
        }
    }

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "NativeAdHelper.kt", l = {342}, nl = {346}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.NativeAdHelper$createOrGetAdPreload$2", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    @SourceDebugExtension({"SMAP\nNativeAdHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeAdHelper.kt\ncom/ads/control/helper/adnative/NativeAdHelper$createOrGetAdPreload$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,518:1\n230#2,5:519\n*S KotlinDebug\n*F\n+ 1 NativeAdHelper.kt\ncom/ads/control/helper/adnative/NativeAdHelper$createOrGetAdPreload$2\n*L\n349#1:519,5\n*E\n"})
    /* renamed from: com.ads.control.helper.adnative.NativeAdHelper$createOrGetAdPreload$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$createOrGetAdPreload$2.class */
    static final class C00102 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ Activity $activity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00102(Activity $activity, Continuation<? super C00102> continuation) {
            super(2, continuation);
            this.$activity = $activity;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return NativeAdHelper.this.new C00102(this.$activity, continuation);
        }

        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objPollOrAwaitAdNativeList;
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objPollOrAwaitAdNativeList = NativeAdHelper.this.preload.pollOrAwaitAdNativeList(NativeAdHelper.this.config.getListId(), NativeAdHelper.this.config.getLayoutId(), (Continuation) this);
                    if (objPollOrAwaitAdNativeList == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objPollOrAwaitAdNativeList = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ApNativeAd nativeAd = (ApNativeAd) objPollOrAwaitAdNativeList;
            if (nativeAd == null) {
                NativeAdHelper.this.createNativeAds(this.$activity);
            } else {
                NativeAdHelper.this.logZ$ads_release("pollOrAwaitAdNativeList");
                if (NativeAdHelper.this.preload.getNativeAdBuffer(NativeAdHelper.this.config.getListId(), NativeAdHelper.this.config.getLayoutId()).isEmpty()) {
                    MutableStateFlow $this$update$iv = NativeAdHelper.this.adNativeState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = (AdNativeState) AdNativeState.Loading.INSTANCE;
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                }
                NativeAdHelper.this.setAndUpdateNativeLoaded(nativeAd);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "NativeAdHelper.kt", l = {366}, nl = {367}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.NativeAdHelper$createOrGetAdPreload$4", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    @SourceDebugExtension({"SMAP\nNativeAdHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeAdHelper.kt\ncom/ads/control/helper/adnative/NativeAdHelper$createOrGetAdPreload$4\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,518:1\n230#2,5:519\n*S KotlinDebug\n*F\n+ 1 NativeAdHelper.kt\ncom/ads/control/helper/adnative/NativeAdHelper$createOrGetAdPreload$4\n*L\n370#1:519,5\n*E\n"})
    /* renamed from: com.ads.control.helper.adnative.NativeAdHelper$createOrGetAdPreload$4, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$createOrGetAdPreload$4.class */
    static final class C00114 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ Activity $activity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00114(Activity $activity, Continuation<? super C00114> continuation) {
            super(2, continuation);
            this.$activity = $activity;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return NativeAdHelper.this.new C00114(this.$activity, continuation);
        }

        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objPollOrAwaitAdNative;
            Object prevValue$iv;
            Object nextValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objPollOrAwaitAdNative = NativeAdHelper.this.preload.pollOrAwaitAdNative(NativeAdHelper.this.config.getIdAds(), NativeAdHelper.this.config.getLayoutId(), (Continuation) this);
                    if (objPollOrAwaitAdNative == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objPollOrAwaitAdNative = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ApNativeAd nativeAd = (ApNativeAd) objPollOrAwaitAdNative;
            if (nativeAd == null) {
                NativeAdHelper.this.createNativeAds(this.$activity);
            } else {
                NativeAdHelper.this.logZ$ads_release("pollOrAwaitAdNative");
                if (NativeAdHelper.this.preload.getNativeAdBuffer(NativeAdHelper.this.config.getIdAds(), NativeAdHelper.this.config.getLayoutId()).isEmpty()) {
                    MutableStateFlow $this$update$iv = NativeAdHelper.this.adNativeState;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                        nextValue$iv = (AdNativeState) AdNativeState.Loading.INSTANCE;
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                }
                NativeAdHelper.this.setAndUpdateNativeLoaded(nativeAd);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAndUpdateNativeLoaded(ApNativeAd nativeAd) {
        nativeAd.setLayoutCustomNative(this.config.getLayoutIdByMediationNativeAd(nativeAd.getAdmobNativeAd()));
        this.nativeAd = nativeAd;
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new C00141(nativeAd, null), 3, (Object) null);
    }

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "NativeAdHelper.kt", l = {396}, nl = {397}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.NativeAdHelper$setAndUpdateNativeLoaded$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.adnative.NativeAdHelper$setAndUpdateNativeLoaded$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$setAndUpdateNativeLoaded$1.class */
    static final class C00141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ApNativeAd $nativeAd;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00141(ApNativeAd $nativeAd, Continuation<? super C00141> continuation) {
            super(2, continuation);
            this.$nativeAd = $nativeAd;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return NativeAdHelper.this.new C00141(this.$nativeAd, continuation);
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
                    if (NativeAdHelper.this.adNativeState.emit(new AdNativeState.Loaded(this.$nativeAd), (Continuation) this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final AzAdCallback getDefaultCallback() {
        return new AzAdCallback() { // from class: com.ads.control.helper.adnative.NativeAdHelper.getDefaultCallback.1
            @Override // com.ads.control.ads.AzAdCallback
            public void onNativeAdLoaded(ApNativeAd nativeAd) {
                Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
                super.onNativeAdLoaded(nativeAd);
                if (NativeAdHelper.this.isActiveState()) {
                    NativeAdHelper.this.setAndUpdateNativeLoaded(nativeAd);
                    NativeAdHelper.this.logZ$ads_release("onNativeAdLoaded");
                } else {
                    NativeAdHelper.this.logInterruptExecute$ads_release("onNativeAdLoaded");
                }
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdFailedToLoad(ApAdError adError) {
                super.onAdFailedToLoad(adError);
                if (AzAds.getInstance().isShowMessageTester().booleanValue()) {
                    Activity activity = NativeAdHelper.this.activity;
                    NativeAdHelper nativeAdHelper = NativeAdHelper.this;
                    activity.runOnUiThread(() -> {
                        onAdFailedToLoad$lambda$0(r1);
                    });
                }
                AppLogger.INSTANCE.v(NativeAdHelper.TAG, "onAdFailedToLoad : " + NativeAdHelper.this.config.getIdAds());
                if (NativeAdHelper.this.isActiveState()) {
                    if (NativeAdHelper.this.getNativeAd() == null) {
                        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(NativeAdHelper.this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new NativeAdHelper$getDefaultCallback$1$onAdFailedToLoad$2(NativeAdHelper.this, null), 3, (Object) null);
                    }
                    NativeAdHelper.this.logZ$ads_release("onAdFailedToLoad");
                    return;
                }
                NativeAdHelper.this.logInterruptExecute$ads_release("onAdFailedToLoad");
            }

            private static final void onAdFailedToLoad$lambda$0(NativeAdHelper this$0) {
                Toast.makeText(this$0.activity, "Load native fail : " + this$0.config.getIdAds(), 1).show();
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdImpression() {
                super.onAdImpression();
                AppLogger.INSTANCE.v(NativeAdHelper.TAG, "onAdImpression : " + NativeAdHelper.this.config.getIdAds());
            }
        };
    }

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "NativeAdHelper.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.NativeAdHelper$requestAds$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    @SourceDebugExtension({"SMAP\nNativeAdHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeAdHelper.kt\ncom/ads/control/helper/adnative/NativeAdHelper$requestAds$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,518:1\n230#2,5:519\n*S KotlinDebug\n*F\n+ 1 NativeAdHelper.kt\ncom/ads/control/helper/adnative/NativeAdHelper$requestAds$1\n*L\n468#1:519,5\n*E\n"})
    /* renamed from: com.ads.control.helper.adnative.NativeAdHelper$requestAds$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$requestAds$1.class */
    static final class C00131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ NativeAdParam $param;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00131(NativeAdParam $param, Continuation<? super C00131> continuation) {
            super(2, continuation);
            this.$param = $param;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return NativeAdHelper.this.new C00131(this.$param, continuation);
        }

        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object $result) throws NoWhenBranchMatchedException {
            Object prevValue$iv;
            Object nextValue$iv;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    if (NativeAdHelper.this.canRequestAds()) {
                        NativeAdHelper.this.logZ$ads_release("requestAds(" + this.$param + ")");
                        NativeAdParam nativeAdParam = this.$param;
                        if (nativeAdParam instanceof NativeAdParam.Request) {
                            NativeAdHelper.this.getFlagActive$ads_release().compareAndSet(false, true);
                            NativeAdParam.Request request = (NativeAdParam.Request) this.$param;
                            if (request instanceof NativeAdParam.Request.CreateRequest) {
                                NativeAdHelper.this.createOrGetAdPreload(NativeAdHelper.this.activity);
                            } else {
                                if (!(request instanceof NativeAdParam.Request.ResumeRequest)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (!NativeAdHelper.this.isEnablePreload() || !NativeAdHelper.this.getPreloadClientOption().getPreloadOnResume()) {
                                    NativeAdHelper.this.createNativeAds(NativeAdHelper.this.activity);
                                } else {
                                    NativeAdHelper.this.createOrGetAdPreload(NativeAdHelper.this.activity);
                                }
                            }
                        } else {
                            if (!(nativeAdParam instanceof NativeAdParam.Ready)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            NativeAdHelper.this.getFlagActive$ads_release().compareAndSet(false, true);
                            MutableStateFlow $this$update$iv = NativeAdHelper.this.adNativeState;
                            do {
                                prevValue$iv = $this$update$iv.getValue();
                                nextValue$iv = (AdNativeState) AdNativeState.Loading.INSTANCE;
                            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
                            NativeAdHelper.this.setAndUpdateNativeLoaded(((NativeAdParam.Ready) this.$param).getNativeAd());
                        }
                    } else if (!NativeAdHelper.this.isOnline$ads_release() && NativeAdHelper.this.getNativeAd() == null) {
                        NativeAdHelper.this.cancel();
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.ads.control.helper.AdsHelper
    public void requestAds(@NotNull NativeAdParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new C00131(param, null), 3, (Object) null);
    }

    @Override // com.ads.control.helper.AdsHelper
    public void cancel() {
        logZ$ads_release("cancel() called");
        getFlagActive$ads_release().compareAndSet(true, false);
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new C00081(null), 3, (Object) null);
    }

    /* compiled from: NativeAdHelper.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "NativeAdHelper.kt", l = {487}, nl = {488}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.adnative.NativeAdHelper$cancel$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.adnative.NativeAdHelper$cancel$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/NativeAdHelper$cancel$1.class */
    static final class C00081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00081(Continuation<? super C00081> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return NativeAdHelper.this.new C00081(continuation);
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
                    if (NativeAdHelper.this.adNativeState.emit(AdNativeState.Cancel.INSTANCE, (Continuation) this) == coroutine_suspended) {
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

    public final void registerAdListener(@NotNull AzAdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        this.nativeAdCallback.registerAdListener(adCallback);
    }

    public final void unregisterAdListener(@NotNull AzAdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        this.nativeAdCallback.unregisterAdListener(adCallback);
    }

    public final void unregisterAllAdListener() {
        this.nativeAdCallback.unregisterAllAdListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void checkAdVisibility(View $this$checkAdVisibility, boolean isVisible) throws NoWhenBranchMatchedException {
        int i;
        if (isVisible) {
            i = 0;
        } else {
            switch (WhenMappings.$EnumSwitchMapping$0[this.adVisibility.ordinal()]) {
                case 1:
                    i = 8;
                    break;
                case AppPurchase.TYPE_IAP.SUBSCRIPTION /* 2 */:
                    i = 4;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        $this$checkAdVisibility.setVisibility(i);
    }
}
