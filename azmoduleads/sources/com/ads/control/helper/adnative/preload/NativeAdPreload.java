package com.ads.control.helper.adnative.preload;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.LayoutRes;
import com.ads.control.admob.Admob;
import com.ads.control.admob.AdsConsentManager;
import com.ads.control.ads.AzAdCallback;
import com.ads.control.ads.wrapper.ApNativeAd;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.adnative.callback.NativeAdCallback;
import com.ads.control.helper.adnative.preload.NativePreloadState;
import com.ads.control.util.AppLogger;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NativeAdPreload.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��t\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n��\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018�� 72\u00020\u0001:\u00044567B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J<\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J(\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010J$\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0010J\u001a\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010J \u0010 \u001a\u0004\u0018\u00010!2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0010J\"\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010#J(\u0010$\u001a\u0004\u0018\u00010!2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010%J\u001a\u0010&\u001a\u0004\u0018\u00010!2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010J \u0010&\u001a\u0004\u0018\u00010!2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0010J\"\u0010'\u001a\u0004\u0018\u00010!2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010#J(\u0010'\u001a\u0004\u0018\u00010!2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010%J\u0018\u0010(\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010J\u001e\u0010(\u001a\u00020\u001a2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0010J\u0018\u0010)\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010J\u001e\u0010)\u001a\u00020\u001a2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0010J\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00020!0\u00132\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010J$\u0010*\u001a\b\u0012\u0004\u0012\u00020!0\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0010J \u0010+\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-J&\u0010.\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-J \u0010/\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-J&\u0010/\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-J!\u00100\u001a\u0004\u0018\u0001012\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0010H��¢\u0006\u0002\b2J'\u00100\u001a\u0004\u0018\u0001012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0010H��¢\u0006\u0002\b2J\u0010\u00103\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n��¨\u00068"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreload;", "", "<init>", "()V", "executors", "Ljava/util/HashMap;", "Lcom/ads/control/helper/adnative/preload/NativeAdPreload$IKeyPreload;", "Lcom/ads/control/helper/adnative/preload/NativeAdPreloadTemplate;", "Lkotlin/collections/HashMap;", "preload", "", "activity", "Landroid/app/Activity;", "adId", "", "layoutId", "", "buffer", "listId", "", "listTimeout", "", "executePreload", "keyPreload", "executor", "canRequestLoad", "", "context", "Landroid/content/Context;", "getAdPreloadState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/ads/control/helper/adnative/preload/NativePreloadState;", "pollAdNative", "Lcom/ads/control/ads/wrapper/ApNativeAd;", "pollOrAwaitAdNative", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pollOrAwaitAdNativeList", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAdNative", "getOrAwaitAdNative", "isPreloadAvailable", "isPreloadInProcess", "getNativeAdBuffer", "registerAdCallback", "adCallback", "Lcom/ads/control/ads/AzAdCallback;", "registerAdCallBack", "unRegisterAdCallback", "getNativeAdCallback", "Lcom/ads/control/helper/adnative/callback/NativeAdCallback;", "getNativeAdCallback$ads_release", "isOnline", "KeyPreload", "KeyPreloadList", "IKeyPreload", "Companion", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreload.class */
public final class NativeAdPreload {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final HashMap<IKeyPreload, NativeAdPreloadTemplate> executors;

    @Nullable
    private static volatile NativeAdPreload _instance;

    /* compiled from: NativeAdPreload.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018��2\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreload$IKeyPreload;", "", "layoutId", "", "getLayoutId", "()I", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreload$IKeyPreload.class */
    public interface IKeyPreload {
        int getLayoutId();
    }

    public /* synthetic */ NativeAdPreload(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    private NativeAdPreload() {
        this.executors = new HashMap<>();
    }

    /* compiled from: NativeAdPreload.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n��\n\u0002\u0010��\n\u0002\b\u0003\b\u0086\b\u0018��2\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n��\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreload$KeyPreload;", "Lcom/ads/control/helper/adnative/preload/NativeAdPreload$IKeyPreload;", "adId", "", "layoutId", "", "<init>", "(Ljava/lang/String;I)V", "getAdId", "()Ljava/lang/String;", "getLayoutId", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreload$KeyPreload.class */
    public static final class KeyPreload implements IKeyPreload {

        @NotNull
        private final String adId;
        private final int layoutId;

        @NotNull
        public final String component1() {
            return this.adId;
        }

        public final int component2() {
            return this.layoutId;
        }

        @NotNull
        public final KeyPreload copy(@NotNull String adId, int layoutId) {
            Intrinsics.checkNotNullParameter(adId, "adId");
            return new KeyPreload(adId, layoutId);
        }

        public static /* synthetic */ KeyPreload copy$default(KeyPreload keyPreload, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = keyPreload.adId;
            }
            if ((i2 & 2) != 0) {
                i = keyPreload.layoutId;
            }
            return keyPreload.copy(str, i);
        }

        @NotNull
        public String toString() {
            return "KeyPreload(adId=" + this.adId + ", layoutId=" + this.layoutId + ")";
        }

        public int hashCode() {
            int result = this.adId.hashCode();
            return (result * 31) + Integer.hashCode(this.layoutId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KeyPreload)) {
                return false;
            }
            KeyPreload keyPreload = (KeyPreload) other;
            return Intrinsics.areEqual(this.adId, keyPreload.adId) && this.layoutId == keyPreload.layoutId;
        }

        public KeyPreload(@NotNull String adId, int layoutId) {
            Intrinsics.checkNotNullParameter(adId, "adId");
            this.adId = adId;
            this.layoutId = layoutId;
        }

        @NotNull
        public final String getAdId() {
            return this.adId;
        }

        @Override // com.ads.control.helper.adnative.preload.NativeAdPreload.IKeyPreload
        public int getLayoutId() {
            return this.layoutId;
        }
    }

    /* compiled from: NativeAdPreload.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010 \n\u0002\u0010\u000e\n��\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n��\n\u0002\u0010��\n\u0002\b\u0003\b\u0086\b\u0018��2\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020��2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n��\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n��\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreload$KeyPreloadList;", "Lcom/ads/control/helper/adnative/preload/NativeAdPreload$IKeyPreload;", "listId", "", "", "layoutId", "", "<init>", "(Ljava/util/List;I)V", "getListId", "()Ljava/util/List;", "getLayoutId", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "ads_release"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreload$KeyPreloadList.class */
    public static final class KeyPreloadList implements IKeyPreload {

        @NotNull
        private final List<String> listId;
        private final int layoutId;

        @NotNull
        public final List<String> component1() {
            return this.listId;
        }

        public final int component2() {
            return this.layoutId;
        }

        @NotNull
        public final KeyPreloadList copy(@NotNull List<String> list, int layoutId) {
            Intrinsics.checkNotNullParameter(list, "listId");
            return new KeyPreloadList(list, layoutId);
        }

        public static /* synthetic */ KeyPreloadList copy$default(KeyPreloadList keyPreloadList, List list, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = keyPreloadList.listId;
            }
            if ((i2 & 2) != 0) {
                i = keyPreloadList.layoutId;
            }
            return keyPreloadList.copy(list, i);
        }

        @NotNull
        public String toString() {
            return "KeyPreloadList(listId=" + this.listId + ", layoutId=" + this.layoutId + ")";
        }

        public int hashCode() {
            int result = this.listId.hashCode();
            return (result * 31) + Integer.hashCode(this.layoutId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KeyPreloadList)) {
                return false;
            }
            KeyPreloadList keyPreloadList = (KeyPreloadList) other;
            return Intrinsics.areEqual(this.listId, keyPreloadList.listId) && this.layoutId == keyPreloadList.layoutId;
        }

        public KeyPreloadList(@NotNull List<String> list, int layoutId) {
            Intrinsics.checkNotNullParameter(list, "listId");
            this.listId = list;
            this.layoutId = layoutId;
        }

        @NotNull
        public final List<String> getListId() {
            return this.listId;
        }

        @Override // com.ads.control.helper.adnative.preload.NativeAdPreload.IKeyPreload
        public int getLayoutId() {
            return this.layoutId;
        }
    }

    public final void preload(@NotNull Activity activity, @NotNull String adId, @LayoutRes int layoutId, int buffer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adId, "adId");
        if (!canRequestLoad(activity)) {
            AppLogger.INSTANCE.d("NativeAdPreload", "Do not preload because canRequestLoad = false");
            return;
        }
        KeyPreload keyPreload = new KeyPreload(adId, layoutId);
        NativeAdPreloadExecutor nativeAdPreloadExecutor = this.executors.get(keyPreload);
        if (nativeAdPreloadExecutor == null) {
            nativeAdPreloadExecutor = new NativeAdPreloadExecutor(new SingleNativeAdPreloadParam(adId, layoutId));
        }
        NativeAdPreloadTemplate executor = nativeAdPreloadExecutor;
        executePreload(keyPreload, executor, activity, buffer);
    }

    public final void preload(@NotNull Activity activity, @NotNull List<String> list, @LayoutRes int layoutId, int buffer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "listId");
        if (!canRequestLoad(activity)) {
            AppLogger.INSTANCE.d("NativeAdPreload", "Do not preload because canRequestLoad = false");
            return;
        }
        KeyPreloadList keyPreloadList = new KeyPreloadList(list, layoutId);
        NativeAdPreloadListExecutor nativeAdPreloadListExecutor = this.executors.get(keyPreloadList);
        if (nativeAdPreloadListExecutor == null) {
            nativeAdPreloadListExecutor = new NativeAdPreloadListExecutor(new NativeAdPreloadParamList(list, layoutId));
        }
        NativeAdPreloadTemplate executor = nativeAdPreloadListExecutor;
        executePreload(keyPreloadList, executor, activity, buffer);
    }

    public final void preload(@NotNull Activity activity, @NotNull List<String> list, @NotNull List<Long> list2, @LayoutRes int layoutId, int buffer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "listId");
        Intrinsics.checkNotNullParameter(list2, "listTimeout");
        if (!canRequestLoad(activity)) {
            AppLogger.INSTANCE.d("NativeAdPreload", "Do not preload because canRequestLoad = false");
            return;
        }
        KeyPreloadList keyPreloadList = new KeyPreloadList(list, layoutId);
        NativeAdPreloadListTimeOutExecutor nativeAdPreloadListTimeOutExecutor = this.executors.get(keyPreloadList);
        if (nativeAdPreloadListTimeOutExecutor == null) {
            nativeAdPreloadListTimeOutExecutor = new NativeAdPreloadListTimeOutExecutor(new NativeAdPreloadParamListTimeOut(list, list2, layoutId));
        }
        NativeAdPreloadTemplate executor = nativeAdPreloadListTimeOutExecutor;
        executePreload(keyPreloadList, executor, activity, buffer);
    }

    private final void executePreload(IKeyPreload keyPreload, NativeAdPreloadTemplate executor, Activity activity, int buffer) {
        this.executors.put(keyPreload, executor);
        executor.execute(activity, buffer);
    }

    public final boolean canRequestLoad(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return !AppPurchase.getInstance().isPurchased() && AdsConsentManager.getConsentResult(context) && isOnline(context);
    }

    public final void preload(@NotNull Activity activity, @NotNull String adId, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adId, "adId");
        preload(activity, adId, layoutId, 1);
    }

    public final void preload(@NotNull Activity activity, @NotNull List<String> list, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "listId");
        preload(activity, list, layoutId, 1);
    }

    @NotNull
    public final StateFlow<NativePreloadState> getAdPreloadState(@NotNull String adId, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreload(adId, layoutId));
        if (nativeAdPreloadTemplate != null) {
            StateFlow<NativePreloadState> adPreloadState = nativeAdPreloadTemplate.getAdPreloadState();
            if (adPreloadState != null) {
                return adPreloadState;
            }
        }
        return StateFlowKt.MutableStateFlow(NativePreloadState.None.INSTANCE);
    }

    @NotNull
    public final StateFlow<NativePreloadState> getAdPreloadState(@NotNull List<String> list, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(list, "listId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreloadList(list, layoutId));
        if (nativeAdPreloadTemplate != null) {
            StateFlow<NativePreloadState> adPreloadState = nativeAdPreloadTemplate.getAdPreloadState();
            if (adPreloadState != null) {
                return adPreloadState;
            }
        }
        return StateFlowKt.MutableStateFlow(NativePreloadState.None.INSTANCE);
    }

    @Nullable
    public final ApNativeAd pollAdNative(@NotNull String adId, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreload(adId, layoutId));
        if (nativeAdPreloadTemplate != null) {
            return nativeAdPreloadTemplate.pollAdNative();
        }
        return null;
    }

    @Nullable
    public final ApNativeAd pollAdNative(@NotNull List<String> list, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(list, "listId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreloadList(list, layoutId));
        if (nativeAdPreloadTemplate != null) {
            return nativeAdPreloadTemplate.pollAdNative();
        }
        return null;
    }

    @Nullable
    public final Object pollOrAwaitAdNative(@NotNull String adId, @LayoutRes int layoutId, @NotNull Continuation<? super ApNativeAd> continuation) {
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreload(adId, layoutId));
        if (nativeAdPreloadTemplate != null) {
            return nativeAdPreloadTemplate.pollOrAwaitAdNative(continuation);
        }
        return null;
    }

    @Nullable
    public final Object pollOrAwaitAdNativeList(@NotNull List<String> list, @LayoutRes int layoutId, @NotNull Continuation<? super ApNativeAd> continuation) {
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreloadList(list, layoutId));
        if (nativeAdPreloadTemplate != null) {
            return nativeAdPreloadTemplate.pollOrAwaitAdNative(continuation);
        }
        return null;
    }

    @Nullable
    public final ApNativeAd getAdNative(@NotNull String adId, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreload(adId, layoutId));
        if (nativeAdPreloadTemplate != null) {
            return nativeAdPreloadTemplate.getAdNative();
        }
        return null;
    }

    @Nullable
    public final ApNativeAd getAdNative(@NotNull List<String> list, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(list, "listId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreloadList(list, layoutId));
        if (nativeAdPreloadTemplate != null) {
            return nativeAdPreloadTemplate.getAdNative();
        }
        return null;
    }

    @Nullable
    public final Object getOrAwaitAdNative(@NotNull String adId, @LayoutRes int layoutId, @NotNull Continuation<? super ApNativeAd> continuation) {
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreload(adId, layoutId));
        if (nativeAdPreloadTemplate != null) {
            return nativeAdPreloadTemplate.getOrAwaitAdNative(continuation);
        }
        return null;
    }

    @Nullable
    public final Object getOrAwaitAdNative(@NotNull List<String> list, @LayoutRes int layoutId, @NotNull Continuation<? super ApNativeAd> continuation) {
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreloadList(list, layoutId));
        if (nativeAdPreloadTemplate != null) {
            return nativeAdPreloadTemplate.getOrAwaitAdNative(continuation);
        }
        return null;
    }

    public final boolean isPreloadAvailable(@NotNull String adId, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreload(adId, layoutId));
        return nativeAdPreloadTemplate != null && nativeAdPreloadTemplate.isPreloadAvailable();
    }

    public final boolean isPreloadAvailable(@NotNull List<String> list, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(list, "listId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreloadList(list, layoutId));
        return nativeAdPreloadTemplate != null && nativeAdPreloadTemplate.isPreloadAvailable();
    }

    public final boolean isPreloadInProcess(@NotNull String adId, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreload(adId, layoutId));
        return nativeAdPreloadTemplate != null && nativeAdPreloadTemplate.isInProgress();
    }

    public final boolean isPreloadInProcess(@NotNull List<String> list, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(list, "listId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreloadList(list, layoutId));
        return nativeAdPreloadTemplate != null && nativeAdPreloadTemplate.isInProgress();
    }

    @NotNull
    public final List<ApNativeAd> getNativeAdBuffer(@NotNull String adId, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreload(adId, layoutId));
        if (nativeAdPreloadTemplate != null) {
            List<ApNativeAd> nativeAdBuffer = nativeAdPreloadTemplate.getNativeAdBuffer();
            if (nativeAdBuffer != null) {
                return nativeAdBuffer;
            }
        }
        return CollectionsKt.emptyList();
    }

    @NotNull
    public final List<ApNativeAd> getNativeAdBuffer(@NotNull List<String> list, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(list, "listId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreloadList(list, layoutId));
        if (nativeAdPreloadTemplate != null) {
            List<ApNativeAd> nativeAdBuffer = nativeAdPreloadTemplate.getNativeAdBuffer();
            if (nativeAdBuffer != null) {
                return nativeAdBuffer;
            }
        }
        return CollectionsKt.emptyList();
    }

    public final void registerAdCallback(@NotNull String adId, @LayoutRes int layoutId, @NotNull AzAdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreload(adId, layoutId));
        if (nativeAdPreloadTemplate != null) {
            nativeAdPreloadTemplate.registerAdCallback(adCallback);
        }
    }

    public final void registerAdCallBack(@NotNull List<String> list, @LayoutRes int layoutId, @NotNull AzAdCallback adCallback) {
        Intrinsics.checkNotNullParameter(list, "listId");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreloadList(list, layoutId));
        if (nativeAdPreloadTemplate != null) {
            nativeAdPreloadTemplate.registerAdCallback(adCallback);
        }
    }

    public final void unRegisterAdCallback(@NotNull String adId, @LayoutRes int layoutId, @NotNull AzAdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreload(adId, layoutId));
        if (nativeAdPreloadTemplate != null) {
            nativeAdPreloadTemplate.unregisterAdCallback(adCallback);
        }
    }

    public final void unRegisterAdCallback(@NotNull List<String> list, @LayoutRes int layoutId, @NotNull AzAdCallback adCallback) {
        Intrinsics.checkNotNullParameter(list, "listId");
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreloadList(list, layoutId));
        if (nativeAdPreloadTemplate != null) {
            nativeAdPreloadTemplate.unregisterAdCallback(adCallback);
        }
    }

    @Nullable
    public final NativeAdCallback getNativeAdCallback$ads_release(@NotNull String adId, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreload(adId, layoutId));
        if (nativeAdPreloadTemplate != null) {
            return nativeAdPreloadTemplate.getNativeAdCallback();
        }
        return null;
    }

    @Nullable
    public final NativeAdCallback getNativeAdCallback$ads_release(@NotNull List<String> list, @LayoutRes int layoutId) {
        Intrinsics.checkNotNullParameter(list, "listId");
        NativeAdPreloadTemplate nativeAdPreloadTemplate = this.executors.get(new KeyPreloadList(list, layoutId));
        if (nativeAdPreloadTemplate != null) {
            return nativeAdPreloadTemplate.getNativeAdCallback();
        }
        return null;
    }

    private final boolean isOnline(Context context) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Object systemService = context.getSystemService("connectivity");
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

    /* compiled from: NativeAdPreload.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n��¨\u0006\u0007"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreload$Companion;", "", "<init>", "()V", "_instance", "Lcom/ads/control/helper/adnative/preload/NativeAdPreload;", "getInstance", "ads_release"})
    @SourceDebugExtension({"SMAP\nNativeAdPreload.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeAdPreload.kt\ncom/ads/control/helper/adnative/preload/NativeAdPreload$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n1#2:322\n*E\n"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreload$Companion.class */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final synchronized NativeAdPreload getInstance() {
            NativeAdPreload nativeAdPreload;
            nativeAdPreload = NativeAdPreload._instance;
            if (nativeAdPreload == null) {
                NativeAdPreload it = new NativeAdPreload(null);
                Companion companion = NativeAdPreload.Companion;
                NativeAdPreload._instance = it;
                nativeAdPreload = it;
            }
            return nativeAdPreload;
        }
    }

    @JvmStatic
    @NotNull
    public static final synchronized NativeAdPreload getInstance() {
        return Companion.getInstance();
    }
}
