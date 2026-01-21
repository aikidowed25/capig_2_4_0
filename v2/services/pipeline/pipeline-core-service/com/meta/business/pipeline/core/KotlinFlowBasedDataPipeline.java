/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineSink
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.pipeline.core;

import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.PipelineSink;
import com.facebook.business.pipeline.api.PreProcessingPipelineObserver;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.meta.business.pipeline.core.FlowPipelineChannel;
import com.meta.business.pipeline.core.KotlinFlowBasedDataPipeline;
import com.meta.business.pipeline.core.ShutdownManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u00a2\u0006\u0002\u0010\tJ\b\u0010\u000e\u001a\u00020\u000bH\u0002J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0016\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0017R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/meta/business/pipeline/core/KotlinFlowBasedDataPipeline;", "", "observers", "", "Lcom/facebook/business/pipeline/api/PreProcessingPipelineObserver;", "processors", "Lcom/facebook/business/pipeline/api/PipelineProcessor;", "sinks", "Lcom/facebook/business/pipeline/api/PipelineSink;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "pipeline", "Lcom/meta/business/pipeline/core/FlowPipelineChannel;", "shutdownManager", "Lcom/meta/business/pipeline/core/ShutdownManager;", "buildPipeline", "emit", "", "event", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processData", "data", "stop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
@SourceDebugExtension(value={"SMAP\nKotlinFlowBasedDataPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KotlinFlowBasedDataPipeline.kt\ncom/meta/business/pipeline/core/KotlinFlowBasedDataPipeline\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,105:1\n1863#2,2:106\n1863#2,2:108\n1797#2,3:110\n*S KotlinDebug\n*F\n+ 1 KotlinFlowBasedDataPipeline.kt\ncom/meta/business/pipeline/core/KotlinFlowBasedDataPipeline\n*L\n60#1:106,2\n81#1:108,2\n92#1:110,3\n*E\n"})
public final class KotlinFlowBasedDataPipeline {
    @NotNull
    private final List<PreProcessingPipelineObserver> observers;
    @NotNull
    private final List<PipelineProcessor> processors;
    @NotNull
    private final List<PipelineSink> sinks;
    @NotNull
    private final ShutdownManager shutdownManager;
    @NotNull
    private final FlowPipelineChannel pipeline;

    public KotlinFlowBasedDataPipeline(@NotNull List<? extends PreProcessingPipelineObserver> observers, @NotNull List<? extends PipelineProcessor> processors, @NotNull List<? extends PipelineSink> sinks) {
        Intrinsics.checkNotNullParameter(observers, (String)"observers");
        Intrinsics.checkNotNullParameter(processors, (String)"processors");
        Intrinsics.checkNotNullParameter(sinks, (String)"sinks");
        this.observers = observers;
        this.processors = processors;
        this.sinks = sinks;
        this.shutdownManager = new ShutdownManager();
        this.pipeline = this.buildPipeline();
    }

    @Nullable
    public final Object emit(@NotNull PipelineDataRequestVO event, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.pipeline.emit(event, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final FlowPipelineChannel buildPipeline() {
        FlowPipelineChannel mainChannel = new FlowPipelineChannel(null, null, 3, null);
        FlowPipelineChannel processorChannel = new FlowPipelineChannel(null, null, 3, null);
        Iterable $this$forEach$iv = this.sinks;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            PipelineSink sink = (PipelineSink)element$iv;
            boolean bl = false;
            AutoCloseable subscription2 = processorChannel.subscribe((Function2<? super PipelineDataRequestVO, ? super Continuation<? super Unit>, ? extends Object>)((Function2)new Function2<PipelineDataRequestVO, Continuation<? super Unit>, Object>(sink, null){
                int label;
                /* synthetic */ Object L$0;
                final /* synthetic */ PipelineSink $sink;
                {
                    this.$sink = $sink;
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
                            PipelineDataRequestVO it = (PipelineDataRequestVO)this.L$0;
                            this.label = 1;
                            Object object3 = this.$sink.consume(it, (Continuation)this);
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
            }));
            this.shutdownManager.registerClosable((Function1<? super Continuation<? super Unit>, ? extends Object>)((Function1)new Function1<Continuation<? super Unit>, Object>(subscription2, sink, null){
                int label;
                final /* synthetic */ AutoCloseable $subscription;
                final /* synthetic */ PipelineSink $sink;
                {
                    this.$subscription = $subscription;
                    this.$sink = $sink;
                    super(1, $completion);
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
                            this.$subscription.close();
                            this.label = 1;
                            Object object3 = this.$sink.stop((Continuation)this);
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

                public final Continuation<Unit> create(Continuation<?> $completion) {
                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                }

                public final Object invoke(Continuation<? super Unit> p1) {
                    return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                }
            }));
        }
        AutoCloseable pipelineSubscription2 = mainChannel.subscribe((Function2<? super PipelineDataRequestVO, ? super Continuation<? super Unit>, ? extends Object>)((Function2)new Function2<PipelineDataRequestVO, Continuation<? super Unit>, Object>(this, processorChannel, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ KotlinFlowBasedDataPipeline this$0;
            final /* synthetic */ FlowPipelineChannel $processorChannel;
            {
                this.this$0 = $receiver;
                this.$processorChannel = $processorChannel;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        data = (PipelineDataRequestVO)this.L$0;
                        this.label = 1;
                        v0 = KotlinFlowBasedDataPipeline.access$processData(this.this$0, data, (Continuation)this);
                        if (v0 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl14
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl14:
                        // 2 sources

                        if (((Collection)(processedData = (PipelineDataRequestVO)v0).getEventList()).isEmpty() == false) {
                            this.label = 2;
                            v1 = this.$processorChannel.emit(processedData, (Continuation<? super Unit>)((Continuation)this));
                            if (v1 == var4_2) {
                                return var4_2;
                            }
                        }
                        ** GOTO lbl23
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl23:
                        // 2 sources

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
        }));
        this.shutdownManager.registerClosable((Function1<? super Continuation<? super Unit>, ? extends Object>)((Function1)new Function1<Continuation<? super Unit>, Object>(pipelineSubscription2, this, null){
            Object L$0;
            int label;
            final /* synthetic */ AutoCloseable $pipelineSubscription;
            final /* synthetic */ KotlinFlowBasedDataPipeline this$0;
            {
                this.$pipelineSubscription = $pipelineSubscription;
                this.this$0 = $receiver;
                super(1, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.$pipelineSubscription.close();
                        $this$forEach$iv = KotlinFlowBasedDataPipeline.access$getProcessors$p(this.this$0);
                        $i$f$forEach = false;
                        var4_5 = $this$forEach$iv.iterator();
lbl9:
                        // 3 sources

                        while (var4_5.hasNext()) {
                            element$iv = var4_5.next();
                            it = (PipelineProcessor)element$iv;
                            $i$a$-forEach-KotlinFlowBasedDataPipeline$buildPipeline$2$1 = false;
                            this.L$0 = var4_5;
                            this.label = 1;
                            v0 = it.stop((Continuation)this);
                            if (v0 != var8_2) continue;
                            return var8_2;
                        }
                        break;
                    }
                    case 1: {
                        $i$f$forEach = false;
                        $i$a$-forEach-KotlinFlowBasedDataPipeline$buildPipeline$2$1 = false;
                        var4_5 = (Iterator<T>)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
                        ** GOTO lbl9
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super Unit> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        }));
        Iterable $this$forEach$iv2 = this.observers;
        boolean $i$f$forEach2 = false;
        for (Object element$iv : $this$forEach$iv2) {
            PreProcessingPipelineObserver observer = (PreProcessingPipelineObserver)element$iv;
            boolean bl = false;
            AutoCloseable subscription3 = mainChannel.subscribe((Function2<? super PipelineDataRequestVO, ? super Continuation<? super Unit>, ? extends Object>)((Function2)new Function2<PipelineDataRequestVO, Continuation<? super Unit>, Object>(observer, null){
                int label;
                /* synthetic */ Object L$0;
                final /* synthetic */ PreProcessingPipelineObserver $observer;
                {
                    this.$observer = $observer;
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
                            PipelineDataRequestVO it = (PipelineDataRequestVO)this.L$0;
                            this.label = 1;
                            Object object3 = this.$observer.observe(it, (Continuation)this);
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
            }));
            this.shutdownManager.registerClosable((Function1<? super Continuation<? super Unit>, ? extends Object>)((Function1)new Function1<Continuation<? super Unit>, Object>(subscription3, observer, null){
                int label;
                final /* synthetic */ AutoCloseable $subscription;
                final /* synthetic */ PreProcessingPipelineObserver $observer;
                {
                    this.$subscription = $subscription;
                    this.$observer = $observer;
                    super(1, $completion);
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
                            this.$subscription.close();
                            this.label = 1;
                            Object object3 = this.$observer.stop((Continuation)this);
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

                public final Continuation<Unit> create(Continuation<?> $completion) {
                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                }

                public final Object invoke(Continuation<? super Unit> p1) {
                    return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                }
            }));
        }
        return mainChannel;
    }

    /*
     * Unable to fully structure code
     */
    private final Object processData(PipelineDataRequestVO var1_1, Continuation<? super PipelineDataRequestVO> $completion) {
        if (!($completion instanceof processData.1)) ** GOTO lbl-1000
        var12_3 = $completion;
        if ((var12_3.label & -2147483648) != 0) {
            var12_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ KotlinFlowBasedDataPipeline this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return KotlinFlowBasedDataPipeline.access$processData(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$fold$iv = this.processors;
                $i$f$fold = false;
                accumulator$iv = data;
                var6_9 = $this$fold$iv.iterator();
lbl16:
                // 2 sources

                while (var6_9.hasNext()) {
                    element$iv = var6_9.next();
                    var8_11 = (PipelineProcessor)element$iv;
                    d = accumulator$iv;
                    $i$a$-fold-KotlinFlowBasedDataPipeline$processData$2 = false;
                    if (d.getEventList().isEmpty()) {
                        return d;
                    }
                    $continuation.L$0 = var6_9;
                    $continuation.label = 1;
                    v0 = p.process(d, (Continuation)$continuation);
                    if (v0 == var13_5) {
                        return var13_5;
                    }
                    ** GOTO lbl36
                }
                break;
            }
            case 1: {
                $i$f$fold = false;
                $i$a$-fold-KotlinFlowBasedDataPipeline$processData$2 = false;
                var6_9 = (Iterator<T>)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl36:
                // 2 sources

                accumulator$iv = (PipelineDataRequestVO)v0;
                ** GOTO lbl16
            }
        }
        return accumulator$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object stop(@NotNull Continuation<? super Unit> $completion) {
        Object object = this.shutdownManager.shutdownAll($completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object access$processData(KotlinFlowBasedDataPipeline $this, PipelineDataRequestVO data, Continuation $completion) {
        return $this.processData(data, (Continuation<? super PipelineDataRequestVO>)$completion);
    }

    public static final /* synthetic */ List access$getProcessors$p(KotlinFlowBasedDataPipeline $this) {
        return $this.processors;
    }
}

