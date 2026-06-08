package com.ads.control.helper.adnative.preload;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ads.control.admob.Admob;
import com.ads.control.ads.AzAdCallback;
import com.ads.control.ads.wrapper.ApAdError;
import com.ads.control.ads.wrapper.ApNativeAd;
import com.ads.control.billing.AppPurchase;
import com.ads.control.helper.adnative.callback.NativeAdCallback;
import com.ads.control.helper.adnative.preload.NativePreloadState;
import com.ads.control.util.AppLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NativeAdPreloadStrategy.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 1, xi = 48, d1 = {"��\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018��2\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010,\u001a\u00020\u001e2\b\b\u0002\u0010-\u001a\u00020\u0005H\u0005J\u0012\u0010.\u001a\u00020\u001e2\b\b\u0002\u0010-\u001a\u00020\u0005H\u0005J\b\u0010/\u001a\u0004\u0018\u00010\u0011J\b\u00100\u001a\u0004\u0018\u00010\u0011J\u0010\u00101\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u00102J\u0010\u00103\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u00102J\u0006\u00104\u001a\u000205J\u0006\u00106\u001a\u000205J\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00110'J\u0018\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H$J\u000e\u0010=\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020?J\u000e\u0010@\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020?J\u0006\u0010A\u001a\u00020\tJ\b\u0010B\u001a\u00020?H\u0004J\u0016\u0010C\u001a\u00020\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050'H\u0002J\u0016\u0010D\u001a\u00020\u001e2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<J\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\f0FJ\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\f0HJ\u0006\u0010I\u001a\u00020\u001eJ\u0010\u0010J\u001a\u00020\u001e2\u0006\u0010K\u001a\u00020\u0005H\u0004J\b\u0010L\u001a\u00020\u001eH\u0002J\u0010\u0010M\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u0005H\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n��\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n��R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n��R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000eX\u0082\u0004¢\u0006\u0002\n��R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n��R\u0014\u0010\u0012\u001a\u00020\u0013X\u0084\u0004¢\u0006\b\n��\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u0017X\u0084\u0004¢\u0006\b\n��\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n��R&\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001e0\u001dX\u0084\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u001bX\u0084\u0004¢\u0006\b\n��\u001a\u0004\b$\u0010%R\"\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010'X\u0094\u000e¢\u0006\u000e\n��\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006N"}, d2 = {"Lcom/ads/control/helper/adnative/preload/NativeAdPreloadTemplate;", "", "<init>", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "nativeAdCallback", "Lcom/ads/control/helper/adnative/callback/NativeAdCallback;", "adPreloadState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/ads/control/helper/adnative/preload/NativePreloadState;", "adPreloadLiveData", "Landroidx/lifecycle/MutableLiveData;", "queueNativeAd", "Lkotlin/collections/ArrayDeque;", "Lcom/ads/control/ads/wrapper/ApNativeAd;", "inProgress", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInProgress", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "counter", "Ljava/util/concurrent/atomic/AtomicInteger;", "action", "Lkotlin/Function1;", "", "getAction", "()Lkotlin/jvm/functions/Function1;", "setAction", "(Lkotlin/jvm/functions/Function1;)V", "totalBuffer", "getTotalBuffer", "()Ljava/util/concurrent/atomic/AtomicInteger;", "priorityOrder", "", "getPriorityOrder", "()Ljava/util/List;", "setPriorityOrder", "(Ljava/util/List;)V", "debugPrintQueue", "label", "debugPrintQueueCounts", "pollAdNative", "getAdNative", "pollOrAwaitAdNative", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrAwaitAdNative", "isInProgress", "", "isPreloadAvailable", "getNativeAdBuffer", "requestAd", "activity", "Landroid/app/Activity;", "buffer", "", "registerAdCallback", "adCallback", "Lcom/ads/control/ads/AzAdCallback;", "unregisterAdCallback", "getNativeAdCallback", "getDefaultNativeCallback", "resortQueueByPriority", "execute", "getAdPreloadState", "Lkotlinx/coroutines/flow/StateFlow;", "getAdPreloadLiveData", "Landroidx/lifecycle/LiveData;", "release", "logD", "message", "logSizeQueue", "messageLog", "ads_release"})
@SourceDebugExtension({"SMAP\nNativeAdPreloadStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeAdPreloadStrategy.kt\ncom/ads/control/helper/adnative/preload/NativeAdPreloadTemplate\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 6 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,368:1\n1596#2:369\n1629#2,4:370\n1586#2:374\n1661#2,3:375\n1573#2:378\n1205#2,2:384\n1282#2,4:386\n1205#2,2:390\n1282#2,4:392\n49#3:379\n51#3:383\n46#4:380\n51#4:382\n105#5:381\n230#6,5:396\n230#6,5:401\n*S KotlinDebug\n*F\n+ 1 NativeAdPreloadStrategy.kt\ncom/ads/control/helper/adnative/preload/NativeAdPreloadTemplate\n*L\n50#1:369\n50#1:370,4\n62#1:374\n62#1:375,3\n63#1:378\n220#1:384,2\n220#1:386,4\n221#1:390,2\n221#1:392,4\n129#1:379\n129#1:383\n129#1:380\n129#1:382\n129#1:381\n257#1:396,5\n242#1:401,5\n*E\n"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadTemplate.class */
public abstract class NativeAdPreloadTemplate {

    @NotNull
    private final String TAG = "NativeAdPreload";

    @NotNull
    private final NativeAdCallback nativeAdCallback = new NativeAdCallback();

    @NotNull
    private final MutableStateFlow<NativePreloadState> adPreloadState = StateFlowKt.MutableStateFlow(NativePreloadState.None.INSTANCE);

    @NotNull
    private final MutableLiveData<NativePreloadState> adPreloadLiveData = new MutableLiveData<>(NativePreloadState.None.INSTANCE);

    @NotNull
    private final ArrayDeque<ApNativeAd> queueNativeAd = new ArrayDeque<>();

    @NotNull
    private final AtomicBoolean inProgress = new AtomicBoolean(false);

    @NotNull
    private final CoroutineScope coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());

    @NotNull
    private final AtomicInteger counter = new AtomicInteger(0);

    @NotNull
    private Function1<? super NativePreloadState, Unit> action = NativeAdPreloadTemplate::action$lambda$0;

    @NotNull
    private final AtomicInteger totalBuffer = new AtomicInteger(0);

    @Nullable
    private List<String> priorityOrder;

    /* compiled from: NativeAdPreloadStrategy.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
    @DebugMetadata(f = "NativeAdPreloadStrategy.kt", l = {111}, nl = {112}, i = {}, s = {}, n = {}, m = "pollOrAwaitAdNative", c = "com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$pollOrAwaitAdNative$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadTemplate$pollOrAwaitAdNative$1.class */
    static final class C00151 extends ContinuationImpl {
        /* synthetic */ Object result;
        int label;

        C00151(Continuation<? super C00151> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return NativeAdPreloadTemplate.this.pollOrAwaitAdNative((Continuation) this);
        }
    }

    protected abstract void requestAd(@NotNull Activity activity, int i);

    @NotNull
    protected String getTAG() {
        return this.TAG;
    }

    @NotNull
    protected final AtomicBoolean getInProgress() {
        return this.inProgress;
    }

    @NotNull
    protected final CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    @NotNull
    protected final Function1<NativePreloadState, Unit> getAction() {
        return this.action;
    }

    protected final void setAction(@NotNull Function1<? super NativePreloadState, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.action = function1;
    }

    private static final Unit action$lambda$0(NativePreloadState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    protected final AtomicInteger getTotalBuffer() {
        return this.totalBuffer;
    }

    @Nullable
    protected List<String> getPriorityOrder() {
        return this.priorityOrder;
    }

    protected void setPriorityOrder(@Nullable List<String> list) {
        this.priorityOrder = list;
    }

    public static /* synthetic */ void debugPrintQueue$default(NativeAdPreloadTemplate nativeAdPreloadTemplate, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: debugPrintQueue");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        nativeAdPreloadTemplate.debugPrintQueue(str);
    }

    @MainThread
    protected final void debugPrintQueue(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (this.queueNativeAd.isEmpty()) {
            AppLogger.INSTANCE.d(getTAG(), messageLog("[" + label + "] Queue: (empty)"));
            return;
        }
        Iterable $this$mapIndexed$iv = this.queueNativeAd;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int idx = index$iv$iv;
            index$iv$iv++;
            if (idx < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ApNativeAd ad = (ApNativeAd) item$iv$iv;
            String strIdOf = AdUnitTagger.INSTANCE.idOf(ad);
            if (strIdOf == null) {
                strIdOf = "?";
            }
            String id = strIdOf;
            String hex = Integer.toString(System.identityHashCode(ad), CharsKt.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(hex, "toString(...)");
            destination$iv$iv.add(idx + ":" + id + "#" + hex);
        }
        String items = CollectionsKt.joinToString$default((List) destination$iv$iv, " → ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        AppLogger.INSTANCE.d(getTAG(), messageLog("[" + label + "] Queue(size=" + this.queueNativeAd.size() + "): " + items));
    }

    public static /* synthetic */ void debugPrintQueueCounts$default(NativeAdPreloadTemplate nativeAdPreloadTemplate, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: debugPrintQueueCounts");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        nativeAdPreloadTemplate.debugPrintQueueCounts(str);
    }

    @MainThread
    protected final void debugPrintQueueCounts(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        Iterable $this$map$iv = this.queueNativeAd;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ApNativeAd it = (ApNativeAd) item$iv$iv;
            String strIdOf = AdUnitTagger.INSTANCE.idOf(it);
            if (strIdOf == null) {
                strIdOf = "?";
            }
            destination$iv$iv.add(strIdOf);
        }
        final Iterable $this$groupingBy$iv = (List) destination$iv$iv;
        String counts = CollectionsKt.joinToString$default(CollectionsKt.sortedWith(MapsKt.toList(GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$debugPrintQueueCounts$$inlined$groupingBy$1
            public Iterator<String> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            public String keyOf(String str) {
                String it2 = str;
                return it2;
            }
        })), new Comparator() { // from class: com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$debugPrintQueueCounts$$inlined$compareBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair idCount = (Pair) t;
                List priorityOrder = this.this$0.getPriorityOrder();
                if (priorityOrder == null) {
                    priorityOrder = CollectionsKt.emptyList();
                }
                List order = priorityOrder;
                int idx = order.indexOf(idCount.getFirst());
                Pair idCount2 = (Pair) t2;
                Integer numValueOf = idx >= 0 ? Integer.valueOf(idx) : (Comparable) Integer.MAX_VALUE;
                List priorityOrder2 = this.this$0.getPriorityOrder();
                if (priorityOrder2 == null) {
                    priorityOrder2 = CollectionsKt.emptyList();
                }
                List order2 = priorityOrder2;
                int idx2 = order2.indexOf(idCount2.getFirst());
                return ComparisonsKt.compareValues(numValueOf, idx2 >= 0 ? Integer.valueOf(idx2) : (Comparable) Integer.MAX_VALUE);
            }
        }), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, NativeAdPreloadTemplate::debugPrintQueueCounts$lambda$3, 30, (Object) null);
        AppLogger.INSTANCE.d(getTAG(), messageLog("[" + label + "] QueueCounts: {" + counts + "} (total=" + this.queueNativeAd.size() + ")"));
    }

    private static final CharSequence debugPrintQueueCounts$lambda$3(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String id = (String) pair.component1();
        int c = ((Number) pair.component2()).intValue();
        return id + ":" + c;
    }

    @Nullable
    public final ApNativeAd pollAdNative() {
        Object objRemoveFirstOrNull = this.queueNativeAd.removeFirstOrNull();
        ApNativeAd it = (ApNativeAd) objRemoveFirstOrNull;
        logD("POLL => " + it);
        logSizeQueue();
        return (ApNativeAd) objRemoveFirstOrNull;
    }

    @Nullable
    public final ApNativeAd getAdNative() {
        Object objFirstOrNull = this.queueNativeAd.firstOrNull();
        ApNativeAd it = (ApNativeAd) objFirstOrNull;
        logD("GET => " + it);
        logSizeQueue();
        return (ApNativeAd) objFirstOrNull;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object pollOrAwaitAdNative(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.ads.control.ads.wrapper.ApNativeAd> r7) {
        /*
            r6 = this;
            r0 = r7
            boolean r0 = r0 instanceof com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate.C00151
            if (r0 == 0) goto L29
            r0 = r7
            com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$pollOrAwaitAdNative$1 r0 = (com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate.C00151) r0
            r10 = r0
            r0 = r10
            int r0 = r0.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L29
            r0 = r10
            r1 = r0
            int r1 = r1.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            int r1 = r1 - r2
            r0.label = r1
            goto L34
        L29:
            com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$pollOrAwaitAdNative$1 r0 = new com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$pollOrAwaitAdNative$1
            r1 = r0
            r2 = r6
            r3 = r7
            r1.<init>(r3)
            r10 = r0
        L34:
            r0 = r10
            java.lang.Object r0 = r0.result
            r9 = r0
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r11 = r0
            r0 = r10
            int r0 = r0.label
            switch(r0) {
                case 0: goto L5c;
                case 1: goto L97;
                default: goto Lc0;
            }
        L5c:
            r0 = r9
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = r6
            kotlin.collections.ArrayDeque<com.ads.control.ads.wrapper.ApNativeAd> r0 = r0.queueNativeAd
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lbb
            r0 = r6
            boolean r0 = r0.isInProgress()
            if (r0 == 0) goto Lb7
            r0 = r6
            kotlinx.coroutines.flow.MutableStateFlow<com.ads.control.helper.adnative.preload.NativePreloadState> r0 = r0.adPreloadState
            kotlinx.coroutines.flow.Flow r0 = (kotlinx.coroutines.flow.Flow) r0
            com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$pollOrAwaitAdNative$state$1 r1 = new com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$pollOrAwaitAdNative$state$1
            r2 = r1
            r3 = 0
            r2.<init>(r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2 = r10
            r3 = r10
            r4 = 1
            r3.label = r4
            java.lang.Object r0 = kotlinx.coroutines.flow.FlowKt.firstOrNull(r0, r1, r2)
            r1 = r0
            r2 = r11
            if (r1 != r2) goto L9c
            r1 = r11
            return r1
        L97:
            r0 = r9
            kotlin.ResultKt.throwOnFailure(r0)
            r0 = r9
        L9c:
            com.ads.control.helper.adnative.preload.NativePreloadState r0 = (com.ads.control.helper.adnative.preload.NativePreloadState) r0
            r8 = r0
            com.ads.control.util.AppLogger r0 = com.ads.control.util.AppLogger.INSTANCE
            r1 = r6
            java.lang.String r1 = r1.getTAG()
            r2 = r8
            java.lang.String r2 = "isInProgress pollOrAwaitAdNative: " + r2
            r0.i(r1, r2)
            r0 = r6
            com.ads.control.ads.wrapper.ApNativeAd r0 = r0.pollAdNative()
            goto Lbf
        Lb7:
            r0 = 0
            goto Lbf
        Lbb:
            r0 = r6
            com.ads.control.ads.wrapper.ApNativeAd r0 = r0.pollAdNative()
        Lbf:
            return r0
        Lc0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r1 = r0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate.pollOrAwaitAdNative(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final Object getOrAwaitAdNative(@NotNull Continuation<? super ApNativeAd> continuation) {
        if (this.queueNativeAd.isEmpty()) {
            if (isInProgress()) {
                final Flow $this$map$iv = this.adPreloadState;
                return FlowKt.firstOrNull(new Flow<ApNativeAd>() { // from class: com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$getOrAwaitAdNative$$inlined$map$1
                    public Object collect(FlowCollector collector, Continuation $completion) {
                        Object objCollect = $this$map$iv.collect(new AnonymousClass2(collector, this), $completion);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }

                    /* compiled from: Emitters.kt */
                    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 NativeAdPreloadStrategy.kt\ncom/ads/control/helper/adnative/preload/NativeAdPreloadTemplate\n*L\n1#1,49:1\n50#2:50\n130#3,4:51\n*E\n"})
                    /* renamed from: com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$getOrAwaitAdNative$$inlined$map$1$2, reason: invalid class name */
                    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadTemplate$getOrAwaitAdNative$$inlined$map$1$2.class */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;
                        final /* synthetic */ NativeAdPreloadTemplate this$0;

                        @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
                        @DebugMetadata(f = "NativeAdPreloadStrategy.kt", l = {50}, nl = {49}, i = {Admob.SPLASH_ADS, Admob.SPLASH_ADS, Admob.SPLASH_ADS, Admob.SPLASH_ADS, Admob.SPLASH_ADS}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, m = "emit", c = "com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$getOrAwaitAdNative$$inlined$map$1$2", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
                        /* renamed from: com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$getOrAwaitAdNative$$inlined$map$1$2$1, reason: invalid class name */
                        /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/adnative/preload/NativeAdPreloadTemplate$getOrAwaitAdNative$$inlined$map$1$2$1.class */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            /* synthetic */ Object result;
                            int label;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int I$0;

                            public AnonymousClass1(Continuation $completion) {
                                super($completion);
                            }

                            public final Object invokeSuspend(Object $result) {
                                this.result = $result;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, (Continuation) this);
                            }
                        }

                        public AnonymousClass2(FlowCollector $receiver, NativeAdPreloadTemplate nativeAdPreloadTemplate) {
                            this.$this_unsafeFlow = $receiver;
                            this.this$0 = nativeAdPreloadTemplate;
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) throws kotlin.NoWhenBranchMatchedException {
                            /*
                                Method dump skipped, instructions count: 312
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$getOrAwaitAdNative$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                }, continuation);
            }
            return null;
        }
        return pollAdNative();
    }

    public final boolean isInProgress() {
        return this.inProgress.get();
    }

    public final boolean isPreloadAvailable() {
        if (!isInProgress()) {
            if (!(!this.queueNativeAd.isEmpty())) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final List<ApNativeAd> getNativeAdBuffer() {
        return CollectionsKt.toList(this.queueNativeAd);
    }

    public final void registerAdCallback(@NotNull AzAdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        this.nativeAdCallback.registerAdListener(adCallback);
    }

    public final void unregisterAdCallback(@NotNull AzAdCallback adCallback) {
        Intrinsics.checkNotNullParameter(adCallback, "adCallback");
        this.nativeAdCallback.unregisterAdListener(adCallback);
    }

    @NotNull
    public final NativeAdCallback getNativeAdCallback() {
        return this.nativeAdCallback;
    }

    @NotNull
    protected final AzAdCallback getDefaultNativeCallback() {
        return new AzAdCallback() { // from class: com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate.getDefaultNativeCallback.1
            @Override // com.ads.control.ads.AzAdCallback
            public void onNativeAdLoaded(ApNativeAd nativeAd) {
                Intrinsics.checkNotNullParameter(nativeAd, "nativeAd");
                super.onNativeAdLoaded(nativeAd);
                if (NativeAdPreloadTemplate.this.counter.get() <= NativeAdPreloadTemplate.this.getTotalBuffer().get()) {
                    NativeAdPreloadTemplate.this.queueNativeAd.addLast(nativeAd);
                    List it = NativeAdPreloadTemplate.this.getPriorityOrder();
                    if (it != null) {
                        NativeAdPreloadTemplate.this.resortQueueByPriority(it);
                    }
                    NativeAdPreloadTemplate.this.logSizeQueue();
                    NativeAdPreloadTemplate.this.getAction().invoke(new NativePreloadState.Consume(nativeAd));
                    if (NativeAdPreloadTemplate.this.counter.incrementAndGet() == NativeAdPreloadTemplate.this.getTotalBuffer().get()) {
                        NativeAdPreloadTemplate.this.getAction().invoke(NativePreloadState.Complete.INSTANCE);
                        NativeAdPreloadTemplate.this.getInProgress().set(false);
                    }
                }
            }

            @Override // com.ads.control.ads.AzAdCallback
            public void onAdFailedToLoad(ApAdError adError) {
                super.onAdFailedToLoad(adError);
                if (NativeAdPreloadTemplate.this.counter.get() <= NativeAdPreloadTemplate.this.getTotalBuffer().get() && NativeAdPreloadTemplate.this.counter.incrementAndGet() == NativeAdPreloadTemplate.this.getTotalBuffer().get()) {
                    NativeAdPreloadTemplate.this.getAction().invoke(NativePreloadState.Complete.INSTANCE);
                    NativeAdPreloadTemplate.this.getInProgress().set(false);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resortQueueByPriority(List<String> list) {
        if (this.queueNativeAd.isEmpty()) {
            return;
        }
        List snapshot = CollectionsKt.toList(this.queueNativeAd);
        Iterable $this$associate$iv = CollectionsKt.withIndex(snapshot);
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        final Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            IndexedValue it = (IndexedValue) element$iv$iv;
            Pair pair = TuplesKt.to(it.getValue(), Integer.valueOf(it.getIndex()));
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        Iterable $this$associate$iv2 = CollectionsKt.withIndex(list);
        int capacity$iv2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv2, 10)), 16);
        final Map destination$iv$iv2 = new LinkedHashMap(capacity$iv2);
        for (Object element$iv$iv2 : $this$associate$iv2) {
            IndexedValue it2 = (IndexedValue) element$iv$iv2;
            Pair pair2 = TuplesKt.to(it2.getValue(), Integer.valueOf(it2.getIndex()));
            destination$iv$iv2.put(pair2.getFirst(), pair2.getSecond());
        }
        final Comparator comparator = new Comparator() { // from class: com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$resortQueueByPriority$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                ApNativeAd it3 = (ApNativeAd) t;
                ApNativeAd it4 = (ApNativeAd) t2;
                return ComparisonsKt.compareValues(Integer.valueOf(NativeAdPreloadTemplate.resortQueueByPriority$rank(destination$iv$iv2, it3)), Integer.valueOf(NativeAdPreloadTemplate.resortQueueByPriority$rank(destination$iv$iv2, it4)));
            }
        };
        List sorted = CollectionsKt.sortedWith(snapshot, new Comparator() { // from class: com.ads.control.helper.adnative.preload.NativeAdPreloadTemplate$resortQueueByPriority$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                ApNativeAd it3 = (ApNativeAd) t;
                Integer num = (Integer) destination$iv$iv.get(it3);
                ApNativeAd it4 = (ApNativeAd) t2;
                Integer num2 = num != null ? num : (Comparable) Integer.MAX_VALUE;
                Integer num3 = (Integer) destination$iv$iv.get(it4);
                return ComparisonsKt.compareValues(num2, num3 != null ? num3 : (Comparable) Integer.MAX_VALUE);
            }
        });
        this.queueNativeAd.clear();
        this.queueNativeAd.addAll(sorted);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int resortQueueByPriority$rank(Map<String, Integer> map, ApNativeAd ad) {
        String id = AdUnitTagger.INSTANCE.idOf(ad);
        if (id == null) {
            return Integer.MAX_VALUE;
        }
        Integer num = map.get(id);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }

    public final void execute(@NotNull Activity activity, int buffer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.action = (v1) -> {
            return execute$lambda$0(r1, v1);
        };
        requestAd(activity, buffer);
    }

    private static final Unit execute$lambda$0(NativeAdPreloadTemplate this$0, NativePreloadState state) {
        Object prevValue$iv;
        Intrinsics.checkNotNullParameter(state, "state");
        AppLogger.INSTANCE.d(this$0.getTAG() + "_STATE", "state execute =>> " + state);
        this$0.adPreloadLiveData.postValue(state);
        MutableStateFlow $this$update$iv = this$0.adPreloadState;
        do {
            prevValue$iv = $this$update$iv.getValue();
        } while (!$this$update$iv.compareAndSet(prevValue$iv, state));
        return Unit.INSTANCE;
    }

    @NotNull
    public final StateFlow<NativePreloadState> getAdPreloadState() {
        return FlowKt.asStateFlow(this.adPreloadState);
    }

    @NotNull
    public final LiveData<NativePreloadState> getAdPreloadLiveData() {
        return this.adPreloadLiveData;
    }

    public final void release() {
        Object prevValue$iv;
        Object nextValue$iv;
        this.queueNativeAd.clear();
        MutableStateFlow $this$update$iv = this.adPreloadState;
        do {
            prevValue$iv = $this$update$iv.getValue();
            nextValue$iv = (NativePreloadState) NativePreloadState.None.INSTANCE;
        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
        this.adPreloadLiveData.postValue(NativePreloadState.None.INSTANCE);
    }

    protected final void logD(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        AppLogger.INSTANCE.d(getTAG() + "_INFO", messageLog(message));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logSizeQueue() {
        logD("size of queue: " + this.queueNativeAd.size());
        debugPrintQueue("after-resort");
        debugPrintQueueCounts("after-resort");
    }

    @NotNull
    protected String messageLog(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return "[INFO] " + message;
    }
}
