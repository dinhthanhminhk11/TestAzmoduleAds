package com.ads.control.helper.adnative.params;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AdNativeMediation.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n��\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018�� \u000e2\b\u0012\u0004\u0012\u00020��0\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/ads/control/helper/adnative/params/AdNativeMediation;", "", "clazz", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getClazz", "()Ljava/lang/String;", "ADMOB", "FACEBOOK", "APPLOVIN", "MINTEGRAL", "PANGLE", "VUNGLE", "Companion", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/AdNativeMediation.class */
public enum AdNativeMediation {
    ADMOB("AdMobAdapter"),
    FACEBOOK("FacebookMediationAdapter"),
    APPLOVIN("AppLovinMediationAdapter"),
    MINTEGRAL("MintegralMediationAdapter"),
    PANGLE("PangleMediationAdapter"),
    VUNGLE("VungleMediationAdapter");


    @NotNull
    private final String clazz;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static EnumEntries<AdNativeMediation> getEntries() {
        return $ENTRIES;
    }

    AdNativeMediation(String clazz) {
        this.clazz = clazz;
    }

    @NotNull
    public final String getClazz() {
        return this.clazz;
    }

    /* compiled from: AdNativeMediation.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/ads/control/helper/adnative/params/AdNativeMediation$Companion;", "", "<init>", "()V", "get", "Lcom/ads/control/helper/adnative/params/AdNativeMediation;", "nativeAd", "Lcom/google/android/gms/ads/nativead/NativeAd;", "ads_release"})
    @SourceDebugExtension({"SMAP\nAdNativeMediation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdNativeMediation.kt\ncom/ads/control/helper/adnative/params/AdNativeMediation$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,31:1\n1#2:32\n*E\n"})
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/params/AdNativeMediation$Companion.class */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        private Companion() {
        }

        @Nullable
        public final AdNativeMediation get(@NotNull NativeAd nativeAd) {
            String adapterClassName;
            Object obj;
            Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
            ResponseInfo responseInfo = nativeAd.getResponseInfo();
            if (responseInfo == null || (adapterClassName = responseInfo.getMediationAdapterClassName()) == null) {
                return null;
            }
            Iterator it = AdNativeMediation.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                Object next = it.next();
                AdNativeMediation it2 = (AdNativeMediation) next;
                if (StringsKt.contains$default(adapterClassName, it2.getClazz(), false, 2, (Object) null)) {
                    obj = next;
                    break;
                }
            }
            return (AdNativeMediation) obj;
        }
    }
}
