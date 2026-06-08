package com.ads.control.helper;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ads.control.admob.Admob;
import com.ads.control.admob.AdsConsentManager;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.IAdsConfig;
import com.ads.control.helper.params.IAdsParam;
import com.ads.control.util.AppLogger;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdsHelper.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��N\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000e\b&\u0018��*\b\b��\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00028��¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010 \u001a\u00020\u001aH\u0016J\b\u0010!\u001a\u00020\u001aH\u0016J\u0015\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00028\u0001H&¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020#H&J\u000e\u0010'\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010(\u001a\u00020\u001aJ\u0006\u0010)\u001a\u00020\u001aJ\u0015\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020\u000fH��¢\u0006\u0002\b,J\u0015\u0010-\u001a\u00020#2\u0006\u0010+\u001a\u00020\u000fH��¢\u0006\u0002\b.J\r\u0010/\u001a\u00020\u001aH��¢\u0006\u0002\b0R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n��R\u0010\u0010\n\u001a\u00028��X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n��R\u0014\u0010\u0010\u001a\u00020\u0011X\u0080\u0004¢\u0006\b\n��\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0080\u0004¢\u0006\b\n��\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a@FX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u00061"}, d2 = {"Lcom/ads/control/helper/AdsHelper;", "C", "Lcom/ads/control/helper/IAdsConfig;", "P", "Lcom/ads/control/helper/params/IAdsParam;", "", "context", "Landroid/content/Context;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "config", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/LifecycleOwner;Lcom/ads/control/helper/IAdsConfig;)V", "Lcom/ads/control/helper/IAdsConfig;", "tag", "", "flagActive", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getFlagActive$ads_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "lifecycleEventState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/lifecycle/Lifecycle$Event;", "getLifecycleEventState$ads_release", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "value", "", "flagUserEnableReload", "getFlagUserEnableReload", "()Z", "setFlagUserEnableReload", "(Z)V", "canShowAds", "canRequestAds", "requestAds", "", "param", "(Lcom/ads/control/helper/params/IAdsParam;)V", "cancel", "setTagForDebug", "isActiveState", "canReloadAd", "logZ", "message", "logZ$ads_release", "logInterruptExecute", "logInterruptExecute$ads_release", "isOnline", "isOnline$ads_release", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/AdsHelper.class */
public abstract class AdsHelper<C extends IAdsConfig, P extends IAdsParam> {

    @NotNull
    private final Context context;

    @NotNull
    private final LifecycleOwner lifecycleOwner;

    @NotNull
    private final C config;

    @NotNull
    private String tag;

    @NotNull
    private final AtomicBoolean flagActive;

    @NotNull
    private final MutableStateFlow<Lifecycle.Event> lifecycleEventState;
    private boolean flagUserEnableReload;

    public abstract void requestAds(@NotNull P p);

    public abstract void cancel();

    public AdsHelper(@NotNull Context context, @NotNull LifecycleOwner lifecycleOwner, @NotNull C c) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(c, "config");
        this.context = context;
        this.lifecycleOwner = lifecycleOwner;
        this.config = c;
        String simpleName = this.context.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.tag = simpleName;
        this.flagActive = new AtomicBoolean(false);
        this.lifecycleEventState = StateFlowKt.MutableStateFlow(Lifecycle.Event.ON_ANY);
        this.flagUserEnableReload = true;
        this.lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver(this) { // from class: com.ads.control.helper.AdsHelper.1
            final /* synthetic */ AdsHelper<C, P> this$0;

            /* compiled from: AdsHelper.kt */
            @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
            /* renamed from: com.ads.control.helper.AdsHelper$1$WhenMappings */
            /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/AdsHelper$1$WhenMappings.class */
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Lifecycle.Event.values().length];
                    try {
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 1;
                    } catch (NoSuchFieldError e) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                this.this$0 = this;
            }

            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Object prevValue$iv;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                MutableStateFlow $this$update$iv = this.this$0.getLifecycleEventState$ads_release();
                do {
                    prevValue$iv = $this$update$iv.getValue();
                } while (!$this$update$iv.compareAndSet(prevValue$iv, event));
                if (WhenMappings.$EnumSwitchMapping$0[event.ordinal()] == 1) {
                    ((AdsHelper) this.this$0).lifecycleOwner.getLifecycle().removeObserver((LifecycleObserver) this);
                }
            }
        });
    }

    @NotNull
    public final AtomicBoolean getFlagActive$ads_release() {
        return this.flagActive;
    }

    @NotNull
    public final MutableStateFlow<Lifecycle.Event> getLifecycleEventState$ads_release() {
        return this.lifecycleEventState;
    }

    public final boolean getFlagUserEnableReload() {
        return this.flagUserEnableReload;
    }

    public final void setFlagUserEnableReload(boolean value) {
        this.flagUserEnableReload = value;
        logZ$ads_release("setFlagUserEnableReload(" + this.flagUserEnableReload + ")");
    }

    public boolean canShowAds() {
        return !AppPurchase.getInstance().isPurchased() && this.config.getCanShowAds() && AdsConsentManager.getConsentResult(this.context);
    }

    public boolean canRequestAds() {
        return canShowAds() && isOnline$ads_release();
    }

    public final void setTagForDebug(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
    }

    public final boolean isActiveState() {
        return this.flagActive.get();
    }

    public final boolean canReloadAd() {
        return this.config.getCanReloadAds() && this.flagUserEnableReload;
    }

    public final void logZ$ads_release(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        AppLogger.INSTANCE.d(getClass().getSimpleName(), this.tag + ": " + message);
    }

    public final void logInterruptExecute$ads_release(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        logZ$ads_release(message + " not execute because has called cancel()");
    }

    public final boolean isOnline$ads_release() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Object systemService = this.context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            obj = Result.constructor-impl(((ConnectivityManager) systemService).getActiveNetworkInfo());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        NetworkInfo netInfo = (NetworkInfo) (Result.isFailure-impl(obj2) ? null : obj2);
        return netInfo != null && netInfo.isConnected();
    }
}
