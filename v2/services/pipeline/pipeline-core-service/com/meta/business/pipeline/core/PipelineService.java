/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.coordinator.pipeline.PipelineImplTopic
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventChannel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventChannelConfig
 *  com.facebook.business.pipeline.api.PipelineEmitter
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.facebook.business.pltv.daos.interfaces.PltvService
 *  dagger.Lazy
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jdk7.AutoCloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 *  mu.KLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.pipeline.core;

import com.facebook.business.capig.coordinator.pipeline.PipelineImplTopic;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventChannel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventChannelConfig;
import com.facebook.business.pipeline.api.PipelineEmitter;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.facebook.business.pltv.daos.interfaces.PltvService;
import com.meta.business.pipeline.core.KotlinFlowBasedDataPipeline;
import com.meta.business.pipeline.core.PipelineService;
import com.meta.business.pipeline.core.PipelineService$watchConfigAndSwitchSourcesForCapig$1$invokeSuspend$;
import com.meta.business.pipeline.core.ShutdownManager;
import com.meta.business.pipeline.core.SourcePluginProcessorService;
import dagger.Lazy;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import mu.KLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010\u0018J*\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\nJ\u000e\u0010\u001d\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lcom/meta/business/pipeline/core/PipelineService;", "", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "cloudbridgeFlags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "pltvService", "Lcom/facebook/business/pltv/daos/interfaces/PltvService;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/pltv/daos/interfaces/PltvService;)V", "kinesisRemoteConsumer", "Ldagger/Lazy;", "Lcom/facebook/business/pipeline/api/PipelineEmitter;", "kinesisRemoteProducer", "Lcom/facebook/business/capig/coordinator/pipeline/PipelineImplTopic;", "pipeline", "Lcom/meta/business/pipeline/core/KotlinFlowBasedDataPipeline;", "processorService", "Lcom/meta/business/pipeline/core/SourcePluginProcessorService;", "shutdownManager", "Lcom/meta/business/pipeline/core/ShutdownManager;", "emit", "", "event", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "dataPipeline", "kinesisConsumer", "kinesisProducer", "stop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "switchCapigToDirectEmit", "Ljava/lang/AutoCloseable;", "switchCapigToKinesisSource", "watchConfigAndSwitchSourcesForCapig", "Companion", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
public final class PipelineService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final CloudbridgeFlags cloudbridgeFlags;
    private KotlinFlowBasedDataPipeline pipeline;
    private Lazy<PipelineEmitter> kinesisRemoteConsumer;
    private Lazy<PipelineImplTopic> kinesisRemoteProducer;
    @NotNull
    private final SourcePluginProcessorService processorService;
    @NotNull
    private final ShutdownManager shutdownManager;

    public PipelineService(@NotNull ConfigAccessor configAccessor, @NotNull CloudbridgeFlags cloudbridgeFlags, @NotNull PltvService pltvService) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)cloudbridgeFlags, (String)"cloudbridgeFlags");
        Intrinsics.checkNotNullParameter((Object)pltvService, (String)"pltvService");
        this.configAccessor = configAccessor;
        this.cloudbridgeFlags = cloudbridgeFlags;
        this.processorService = new SourcePluginProcessorService(pltvService);
        this.shutdownManager = new ShutdownManager();
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object emit(@NotNull PipelineDataRequestVO var1_1, @NotNull Continuation<? super Unit> $completion) {
        block17: {
            if (!($completion instanceof emit.1)) ** GOTO lbl-1000
            var7_3 = $completion;
            if ((var7_3.label & -2147483648) != 0) {
                var7_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    /* synthetic */ Object result;
                    final /* synthetic */ PipelineService this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.emit(null, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.L$1 = event;
                    $continuation.label = 1;
                    v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(EventChannelConfig.class), (Continuation)$continuation);
                    if (v0 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl24
                }
                case 1: {
                    event = (PipelineDataRequestVO)$continuation.L$1;
                    this = (PipelineService)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    if (WhenMappings.$EnumSwitchMapping$0[(var4_7 = (config = (EventChannelConfig)v0).getChannel()).ordinal()] != 1) break;
                    v1 = this.kinesisRemoteConsumer;
                    if (v1 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException((String)"kinesisRemoteConsumer");
                        v1 = null;
                    }
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.label = 2;
                    v2 = ((PipelineEmitter)v1.get()).emit(event, (Continuation)$continuation);
                    if (v2 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl39
                }
                case 2: {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl39:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
            v3 = this.pipeline;
            if (v3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"pipeline");
                v3 = null;
            }
            var5_8 = v3;
            $continuation.L$0 = this;
            $continuation.L$1 = event;
            $continuation.L$2 = var5_8;
            $continuation.label = 3;
            v4 = this.cloudbridgeFlags.get("PIPELINE_NUX", (Continuation)$continuation);
            if (v4 == var8_5) {
                return var8_5;
            }
            ** GOTO lbl59
            {
                case 3: {
                    var5_8 = (KotlinFlowBasedDataPipeline)$continuation.L$2;
                    event = (PipelineDataRequestVO)$continuation.L$1;
                    this = (PipelineService)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl59:
                    // 2 sources

                    v5 = var5_8;
                    if (!Intrinsics.areEqual((Object)((CloudbridgeFlagSet)v4).getBool("enabled"), (Object)Boxing.boxBoolean((boolean)true))) break;
                    var5_8 = v5;
                    $continuation.L$0 = var5_8;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.label = 4;
                    v6 = this.processorService.executeWithProcessors(event, (Continuation<? super PipelineDataRequestVO>)$continuation);
                    if (v6 == var8_5) {
                        return var8_5;
                    }
                    ** GOTO lbl74
                }
                case 4: {
                    var5_8 = (KotlinFlowBasedDataPipeline)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v6 = $result;
lbl74:
                    // 2 sources

                    v5 = var5_8;
                    v7 = (PipelineDataRequestVO)v6;
                    break block17;
                }
            }
            v7 = var1_1;
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.label = 5;
        v8 = v5.emit(v7, (Continuation<? super Unit>)$continuation);
        if (v8 == var8_5) {
            return var8_5;
        }
        ** GOTO lbl90
        {
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl90:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final void start(@NotNull KotlinFlowBasedDataPipeline dataPipeline, @NotNull Lazy<PipelineEmitter> kinesisConsumer, @NotNull Lazy<PipelineImplTopic> kinesisProducer) {
        Intrinsics.checkNotNullParameter((Object)dataPipeline, (String)"dataPipeline");
        Intrinsics.checkNotNullParameter(kinesisConsumer, (String)"kinesisConsumer");
        Intrinsics.checkNotNullParameter(kinesisProducer, (String)"kinesisProducer");
        this.pipeline = dataPipeline;
        this.kinesisRemoteConsumer = kinesisConsumer;
        this.kinesisRemoteProducer = kinesisProducer;
        this.watchConfigAndSwitchSourcesForCapig();
    }

    private final void watchConfigAndSwitchSourcesForCapig() {
        CoroutineScope scope = CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault()));
        BuildersKt.launch$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            int label;
            final /* synthetic */ PipelineService this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = PipelineService.access$getConfigAccessor$p(this.this$0).watchConfigState(Reflection.getOrCreateKotlinClass(EventChannelConfig.class), (Continuation)this);
                        if (v0 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        $this$map$iv = (Flow)v0;
                        $i$f$map = false;
                        $this$unsafeTransform$iv$iv = $this$map$iv;
                        $i$f$unsafeTransform = false;
                        $i$f$unsafeFlow = false;
                        this.label = 2;
                        v1 = FlowKt.collectLatest((Flow)FlowKt.distinctUntilChanged((Flow)((Flow)new Flow<EventChannel>($this$unsafeTransform$iv$iv){
                            final /* synthetic */ Flow $this_unsafeTransform$inlined;
                            {
                                this.$this_unsafeTransform$inlined = flow;
                            }

                            @Nullable
                            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                                Continuation continuation = $completion;
                                FlowCollector $this$unsafeTransform_u24lambda_u240 = collector;
                                boolean bl = false;
                                Object object = this.$this_unsafeTransform$inlined.collect(new FlowCollector($this$unsafeTransform_u24lambda_u240){
                                    final /* synthetic */ FlowCollector $this_unsafeFlow;
                                    {
                                        this.$this_unsafeFlow = $receiver;
                                    }

                                    /*
                                     * Unable to fully structure code
                                     */
                                    @Nullable
                                    public final Object emit(Object var1_1, @NotNull Continuation $completion) {
                                        if (!($completion instanceof watchConfigAndSwitchSourcesForCapig$1$invokeSuspend$$inlined$map$1$2$1)) ** GOTO lbl-1000
                                        var3_3 = $completion;
                                        if ((var3_3.label & -2147483648) != 0) {
                                            var3_3.label -= -2147483648;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            $continuation = new ContinuationImpl(this, $completion){
                                                /* synthetic */ Object result;
                                                int label;
                                                Object L$0;
                                                final /* synthetic */ watchConfigAndSwitchSourcesForCapig$1$invokeSuspend$$inlined$map$1$2 this$0;
                                                {
                                                    this.this$0 = this$0;
                                                    super($completion);
                                                }

                                                @Nullable
                                                public final Object invokeSuspend(@NotNull Object $result) {
                                                    this.result = $result;
                                                    this.label |= Integer.MIN_VALUE;
                                                    return this.this$0.emit(null, (Continuation)this);
                                                }
                                            };
                                        }
                                        $result = $continuation.result;
                                        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch ($continuation.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                var6_6 = value;
                                                $this$map_u24lambda_u245 = this.$this_unsafeFlow;
                                                $i$a$-unsafeTransform-FlowKt__TransformKt$map$1 = false;
                                                var9_10 = $this$map_u24lambda_u245;
                                                (Continuation)$continuation;
                                                it = (EventChannelConfig)value;
                                                $i$a$-map-PipelineService$watchConfigAndSwitchSourcesForCapig$1$1 = false;
                                                $continuation.label = 1;
                                                v0 = var9_10.emit((Object)it.getChannel(), (Continuation)$continuation);
                                                if (v0 == var5_5) {
                                                    return var5_5;
                                                }
                                                ** GOTO lbl29
                                            }
                                            case 1: {
                                                $i$a$-unsafeTransform-FlowKt__TransformKt$map$1 = false;
                                                ResultKt.throwOnFailure((Object)$result);
                                                v0 = $result;
lbl29:
                                                // 2 sources

                                                return Unit.INSTANCE;
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                }, $completion);
                                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return object;
                                }
                                return Unit.INSTANCE;
                            }
                        })), (Function2)((Function2)new Function2<EventChannel, Continuation<? super Unit>, Object>(this.this$0, null){
                            int label;
                            /* synthetic */ Object L$0;
                            final /* synthetic */ PipelineService this$0;
                            {
                                this.this$0 = $receiver;
                                super(2, $completion);
                            }

                            /*
                             * WARNING - Removed try catching itself - possible behaviour change.
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object object) {
                                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        AutoCloseable subscription2;
                                        EventChannel it;
                                        ResultKt.throwOnFailure((Object)object);
                                        EventChannel eventChannel = it = (EventChannel)this.L$0;
                                        AutoCloseable autoCloseable = subscription2 = watchConfigAndSwitchSourcesForCapig.WhenMappings.$EnumSwitchMapping$0[eventChannel.ordinal()] == 1 ? PipelineService.access$switchCapigToKinesisSource(this.this$0) : PipelineService.access$switchCapigToDirectEmit(this.this$0);
                                        Throwable throwable = null;
                                        boolean bl = false;
                                        this.L$0 = autoCloseable;
                                        this.label = 1;
                                        Object object3 = DelayKt.awaitCancellation((Continuation)this);
                                        if (object3 != object2) throw new KotlinNothingValueException();
                                        return object2;
                                    }
                                    case 1: {
                                        Object object3;
                                        boolean bl = false;
                                        Throwable throwable = null;
                                        AutoCloseable autoCloseable = (AutoCloseable)this.L$0;
                                        try {
                                            try {
                                                void $result;
                                                ResultKt.throwOnFailure((Object)$result);
                                                object3 = $result;
                                                throw new KotlinNothingValueException();
                                            }
                                            catch (Throwable throwable2) {
                                                throwable = throwable2;
                                                throw throwable2;
                                            }
                                        }
                                        catch (Throwable throwable3) {
                                            void var4_7;
                                            AutoCloseableKt.closeFinally((AutoCloseable)var4_7, (Throwable)throwable);
                                            throw throwable3;
                                        }
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                                var3_3.L$0 = value;
                                return (Continuation)var3_3;
                            }

                            public final Object invoke(EventChannel p1, Continuation<? super Unit> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this));
                        if (v1 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl28
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl28:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        this.shutdownManager.registerClosable((Function1<? super Continuation<? super Unit>, ? extends Object>)((Function1)new Function1<Continuation<? super Unit>, Object>(scope, null){
            int label;
            final /* synthetic */ CoroutineScope $scope;
            {
                this.$scope = $scope;
                super(1, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        CoroutineScopeKt.cancel$default((CoroutineScope)this.$scope, null, (int)1, null);
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super Unit> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final AutoCloseable switchCapigToKinesisSource() {
        Companion.getLogger().info((Function0)switchCapigToKinesisSource.1.INSTANCE);
        Lazy<PipelineImplTopic> lazy = this.kinesisRemoteProducer;
        if (lazy == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"kinesisRemoteProducer");
            lazy = null;
        }
        AutoCloseable subscription2 = ((PipelineImplTopic)lazy.get()).subscribe((Function2)new Function2<PipelineDataRequestVO, Continuation<? super Unit>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PipelineService this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        PipelineDataRequestVO event = (PipelineDataRequestVO)this.L$0;
                        KotlinFlowBasedDataPipeline kotlinFlowBasedDataPipeline = PipelineService.access$getPipeline$p(this.this$0);
                        if (kotlinFlowBasedDataPipeline == null) {
                            Intrinsics.throwUninitializedPropertyAccessException((String)"pipeline");
                            kotlinFlowBasedDataPipeline = null;
                        }
                        this.label = 1;
                        Object object3 = kotlinFlowBasedDataPipeline.emit(event, (Continuation<? super Unit>)((Continuation)this));
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(PipelineDataRequestVO p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        });
        return () -> PipelineService.switchCapigToKinesisSource$lambda$0(subscription2);
    }

    private final AutoCloseable switchCapigToDirectEmit() {
        Companion.getLogger().info((Function0)switchCapigToDirectEmit.1.INSTANCE);
        return PipelineService::switchCapigToDirectEmit$lambda$1;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object stop(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof stop.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.stop((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.shutdownManager.shutdownAll((Continuation<? super Unit>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (PipelineService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((v1 = this.pipeline) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException((String)"pipeline");
                    v1 = null;
                }
                $continuation.L$0 = null;
                $continuation.label = 2;
                v2 = v1.stop((Continuation<? super Unit>)$continuation);
                if (v2 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl34
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl34:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final void switchCapigToKinesisSource$lambda$0(AutoCloseable $subscription) {
        $subscription.close();
        Companion.getLogger().info((Function0)switchCapigToKinesisSource.2.1.INSTANCE);
    }

    private static final void switchCapigToDirectEmit$lambda$1() {
        Companion.getLogger().info((Function0)switchCapigToDirectEmit.2.1.INSTANCE);
    }

    public static final /* synthetic */ ConfigAccessor access$getConfigAccessor$p(PipelineService $this) {
        return $this.configAccessor;
    }

    public static final /* synthetic */ AutoCloseable access$switchCapigToKinesisSource(PipelineService $this) {
        return $this.switchCapigToKinesisSource();
    }

    public static final /* synthetic */ AutoCloseable access$switchCapigToDirectEmit(PipelineService $this) {
        return $this.switchCapigToDirectEmit();
    }

    public static final /* synthetic */ KotlinFlowBasedDataPipeline access$getPipeline$p(PipelineService $this) {
        return $this.pipeline;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/meta/business/pipeline/core/PipelineService$Companion;", "Lmu/KLogging;", "()V", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
    public static final class Companion
    extends KLogging {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[EventChannel.values().length];
            try {
                nArray[EventChannel.KINESIS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

