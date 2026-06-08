package com.ads.control.helper.extension;

import com.ads.control.admob.Admob;
import com.ads.control.billing.AppPurchase;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutinesExtension.kt */
@Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = AppPurchase.TYPE_IAP.SUBSCRIPTION, xi = 48, d1 = {"��\u0018\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n��\u001a$\u0010��\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b��\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004\u001a$\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b��\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"throttle", "Lkotlinx/coroutines/flow/Flow;", "T", "waitMillis", "", "throttleFirst", "windowDuration", "", "ads_release"})
/* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/extension/CoroutinesExtensionKt.class */
public final class CoroutinesExtensionKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: CoroutinesExtension.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\f\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001\"\u0004\b��\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"})
    @DebugMetadata(f = "CoroutinesExtension.kt", l = {14}, nl = {39}, i = {Admob.SPLASH_ADS}, s = {"L$0"}, n = {"$this$flow"}, m = "invokeSuspend", c = "com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1, reason: invalid class name */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/extension/CoroutinesExtensionKt$throttle$1.class */
    static final class AnonymousClass1<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        int label;
        private /* synthetic */ Object L$0;
        final /* synthetic */ Flow<T> $this_throttle;
        final /* synthetic */ int $waitMillis;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Flow<? extends T> flow, int $waitMillis, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_throttle = flow;
            this.$waitMillis = $waitMillis;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = new AnonymousClass1<>(this.$this_throttle, this.$waitMillis, continuation);
            anonymousClass1.L$0 = value;
            return anonymousClass1;
        }

        public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* compiled from: CoroutinesExtension.kt */
        @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
        @DebugMetadata(f = "CoroutinesExtension.kt", l = {18}, nl = {38}, i = {Admob.SPLASH_ADS, Admob.SPLASH_ADS, Admob.SPLASH_ADS, Admob.SPLASH_ADS}, s = {"L$0", "L$1", "L$2", "L$3"}, n = {"$this$coroutineScope", "context", "nextMillis", "delayPost"}, m = "invokeSuspend", c = "com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
        /* renamed from: com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/extension/CoroutinesExtensionKt$throttle$1$1.class */
        static final class C00001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ Flow<T> $this_throttle;
            final /* synthetic */ int $waitMillis;
            final /* synthetic */ FlowCollector<T> $$this$flow;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C00001(Flow<? extends T> flow, int $waitMillis, FlowCollector<? super T> flowCollector, Continuation<? super C00001> continuation) {
                super(2, continuation);
                this.$this_throttle = flow;
                this.$waitMillis = $waitMillis;
                this.$$this$flow = flowCollector;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                Continuation<Unit> c00001 = new C00001(this.$this_throttle, this.$waitMillis, this.$$this$flow, continuation);
                c00001.L$0 = value;
                return c00001;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case Admob.SPLASH_ADS /* 0 */:
                        ResultKt.throwOnFailure($result);
                        CoroutineContext context = $this$coroutineScope.getCoroutineContext();
                        Ref.LongRef nextMillis = new Ref.LongRef();
                        Ref.ObjectRef delayPost = new Ref.ObjectRef();
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(context);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(nextMillis);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(delayPost);
                        this.label = 1;
                        if (this.$this_throttle.collect(new C00011(nextMillis, this.$waitMillis, this.$$this$flow, delayPost, $this$coroutineScope, context), (Continuation) this) == coroutine_suspended) {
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

            /* compiled from: CoroutinesExtension.kt */
            @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48)
            /* renamed from: com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/extension/CoroutinesExtensionKt$throttle$1$1$1.class */
            static final class C00011<T> implements FlowCollector {
                final /* synthetic */ Ref.LongRef $nextMillis;
                final /* synthetic */ int $waitMillis;
                final /* synthetic */ FlowCollector<T> $$this$flow;
                final /* synthetic */ Ref.ObjectRef<Deferred<Unit>> $delayPost;
                final /* synthetic */ CoroutineScope $$this$coroutineScope;
                final /* synthetic */ CoroutineContext $context;

                /* JADX WARN: Multi-variable type inference failed */
                C00011(Ref.LongRef $nextMillis, int $waitMillis, FlowCollector<? super T> flowCollector, Ref.ObjectRef<Deferred<Unit>> objectRef, CoroutineScope $$this$coroutineScope, CoroutineContext $context) {
                    this.$nextMillis = $nextMillis;
                    this.$waitMillis = $waitMillis;
                    this.$$this$flow = flowCollector;
                    this.$delayPost = objectRef;
                    this.$$this$coroutineScope = $$this$coroutineScope;
                    this.$context = $context;
                }

                /* JADX WARN: Removed duplicated region for block: B:19:0x00c7  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(T r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
                    /*
                        Method dump skipped, instructions count: 319
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ads.control.helper.extension.CoroutinesExtensionKt.AnonymousClass1.C00001.C00011.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }

                /* compiled from: CoroutinesExtension.kt */
                @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                @DebugMetadata(f = "CoroutinesExtension.kt", l = {28, 31}, nl = {29, 35}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1$1$1$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
                /* renamed from: com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/extension/CoroutinesExtensionKt$throttle$1$1$1$1.class */
                static final class C00021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int label;
                    final /* synthetic */ Ref.LongRef $nextMillis;
                    final /* synthetic */ long $current;
                    final /* synthetic */ long $delayNext;
                    final /* synthetic */ int $waitMillis;
                    final /* synthetic */ CoroutineContext $context;
                    final /* synthetic */ FlowCollector<T> $$this$flow;
                    final /* synthetic */ T $it;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C00021(Ref.LongRef $nextMillis, long $current, long $delayNext, int $waitMillis, CoroutineContext $context, FlowCollector<? super T> flowCollector, T t, Continuation<? super C00021> continuation) {
                        super(2, continuation);
                        this.$nextMillis = $nextMillis;
                        this.$current = $current;
                        this.$delayNext = $delayNext;
                        this.$waitMillis = $waitMillis;
                        this.$context = $context;
                        this.$$this$flow = flowCollector;
                        this.$it = t;
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                        return new C00021(this.$nextMillis, this.$current, this.$delayNext, this.$waitMillis, this.$context, this.$$this$flow, this.$it, continuation);
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
                        return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:11:0x005c  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                        /*
                            r7 = this;
                            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            r9 = r0
                            r0 = r7
                            int r0 = r0.label
                            switch(r0) {
                                case 0: goto L24;
                                case 1: goto L47;
                                case 2: goto L96;
                                default: goto La0;
                            }
                        L24:
                            r0 = r8
                            kotlin.ResultKt.throwOnFailure(r0)
                            r0 = r7
                            kotlin.jvm.internal.Ref$LongRef r0 = r0.$nextMillis
                            long r0 = r0.element
                            r1 = r7
                            long r1 = r1.$current
                            long r0 = r0 - r1
                            r1 = r7
                            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                            r2 = r7
                            r3 = 1
                            r2.label = r3
                            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r1)
                            r1 = r0
                            r2 = r9
                            if (r1 != r2) goto L4c
                            r1 = r9
                            return r1
                        L47:
                            r0 = r8
                            kotlin.ResultKt.throwOnFailure(r0)
                            r0 = r8
                        L4c:
                            r0 = r7
                            long r0 = r0.$delayNext
                            r1 = r7
                            kotlin.jvm.internal.Ref$LongRef r1 = r1.$nextMillis
                            long r1 = r1.element
                            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                            if (r0 != 0) goto L9c
                            r0 = r7
                            kotlin.jvm.internal.Ref$LongRef r0 = r0.$nextMillis
                            long r1 = android.os.SystemClock.uptimeMillis()
                            r2 = r7
                            int r2 = r2.$waitMillis
                            long r2 = (long) r2
                            long r1 = r1 + r2
                            r0.element = r1
                            r0 = r7
                            kotlin.coroutines.CoroutineContext r0 = r0.$context
                            com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1$1$1$1$1 r1 = new com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1$1$1$1$1
                            r2 = r1
                            r3 = r7
                            kotlinx.coroutines.flow.FlowCollector<T> r3 = r3.$$this$flow
                            r4 = r7
                            T r4 = r4.$it
                            r5 = 0
                            r2.<init>(r3, r4, r5)
                            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                            r2 = r7
                            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                            r3 = r7
                            r4 = 2
                            r3.label = r4
                            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r1, r2)
                            r1 = r0
                            r2 = r9
                            if (r1 != r2) goto L9b
                            r1 = r9
                            return r1
                        L96:
                            r0 = r8
                            kotlin.ResultKt.throwOnFailure(r0)
                            r0 = r8
                        L9b:
                        L9c:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        La0:
                            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                            r1 = r0
                            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                            r1.<init>(r2)
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ads.control.helper.extension.CoroutinesExtensionKt.AnonymousClass1.C00001.C00011.C00021.invokeSuspend(java.lang.Object):java.lang.Object");
                    }

                    /* compiled from: CoroutinesExtension.kt */
                    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\n\n��\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
                    @DebugMetadata(f = "CoroutinesExtension.kt", l = {32}, nl = {33}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1$1$1$1$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
                    /* renamed from: com.ads.control.helper.extension.CoroutinesExtensionKt$throttle$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/extension/CoroutinesExtensionKt$throttle$1$1$1$1$1.class */
                    static final class C00031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        int label;
                        final /* synthetic */ FlowCollector<T> $$this$flow;
                        final /* synthetic */ T $it;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        C00031(FlowCollector<? super T> flowCollector, T t, Continuation<? super C00031> continuation) {
                            super(2, continuation);
                            this.$$this$flow = flowCollector;
                            this.$it = t;
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
                            return new C00031(this.$$this$flow, this.$it, continuation);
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
                                    if (this.$$this$flow.emit(this.$it, (Continuation) this) == coroutine_suspended) {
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
                }
            }
        }

        public final Object invokeSuspend(Object $result) {
            FlowCollector $this$flow = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(new C00001(this.$this_throttle, this.$waitMillis, $this$flow, null), (Continuation) this) == coroutine_suspended) {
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

    @NotNull
    public static final <T> Flow<T> throttle(@NotNull Flow<? extends T> flow, int waitMillis) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        return FlowKt.flow(new AnonymousClass1(flow, waitMillis, null));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: CoroutinesExtension.kt */
    @Metadata(mv = {AppPurchase.TYPE_IAP.SUBSCRIPTION, 3, Admob.SPLASH_ADS}, k = 3, xi = 48, d1 = {"��\f\n��\n\u0002\u0010\u0002\n��\n\u0002\u0018\u0002\u0010��\u001a\u00020\u0001\"\u0004\b��\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"})
    @DebugMetadata(f = "CoroutinesExtension.kt", l = {43}, nl = {52}, i = {Admob.SPLASH_ADS, Admob.SPLASH_ADS}, s = {"L$0", "L$1"}, n = {"$this$flow", "lastEmissionTime"}, m = "invokeSuspend", c = "com.ads.control.helper.extension.CoroutinesExtensionKt$throttleFirst$1", v = AppPurchase.TYPE_IAP.SUBSCRIPTION)
    /* renamed from: com.ads.control.helper.extension.CoroutinesExtensionKt$throttleFirst$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: azmoduleads-1.2.6.aar:classes.jar:com/ads/control/helper/extension/CoroutinesExtensionKt$throttleFirst$1.class */
    static final class C00201<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        Object L$1;
        int label;
        private /* synthetic */ Object L$0;
        final /* synthetic */ Flow<T> $this_throttleFirst;
        final /* synthetic */ long $windowDuration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C00201(Flow<? extends T> flow, long $windowDuration, Continuation<? super C00201> continuation) {
            super(2, continuation);
            this.$this_throttleFirst = flow;
            this.$windowDuration = $windowDuration;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c00201 = new C00201<>(this.$this_throttleFirst, this.$windowDuration, continuation);
            c00201.L$0 = value;
            return c00201;
        }

        public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            final FlowCollector $this$flow = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case Admob.SPLASH_ADS /* 0 */:
                    ResultKt.throwOnFailure($result);
                    final Ref.LongRef lastEmissionTime = new Ref.LongRef();
                    Flow<T> flow = this.$this_throttleFirst;
                    final long j = this.$windowDuration;
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$flow);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(lastEmissionTime);
                    this.label = 1;
                    if (flow.collect(new FlowCollector() { // from class: com.ads.control.helper.extension.CoroutinesExtensionKt.throttleFirst.1.1
                        public final Object emit(T t, Continuation<? super Unit> continuation) {
                            long currentTime = System.currentTimeMillis();
                            boolean mayEmit = currentTime - lastEmissionTime.element > j;
                            if (!mayEmit) {
                                return Unit.INSTANCE;
                            }
                            lastEmissionTime.element = currentTime;
                            Object objEmit = $this$flow.emit(t, continuation);
                            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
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

    @NotNull
    public static final <T> Flow<T> throttleFirst(@NotNull Flow<? extends T> flow, long windowDuration) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        return FlowKt.flow(new C00201(flow, windowDuration, null));
    }
}
