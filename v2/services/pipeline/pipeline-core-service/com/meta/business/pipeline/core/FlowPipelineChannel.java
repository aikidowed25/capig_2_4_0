/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.coordinator.pipeline.PipelineImplTopic
 *  com.facebook.business.cloudbridge.commons.coroutine.LoggingCoroutineExceptionHandler
 *  com.facebook.business.pipeline.api.PipelineEmitter
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CompletableJob
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.CoroutineStart
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.SupervisorKt
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.MutableSharedFlow
 *  kotlinx.coroutines.flow.SharedFlowKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.pipeline.core;

import com.facebook.business.capig.coordinator.pipeline.PipelineImplTopic;
import com.facebook.business.cloudbridge.commons.coroutine.LoggingCoroutineExceptionHandler;
import com.facebook.business.pipeline.api.PipelineEmitter;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\rJ1\u0010\u000e\u001a\u00020\u000f2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011H\u0016\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/meta/business/pipeline/core/FlowPipelineChannel;", "Lcom/facebook/business/pipeline/api/PipelineEmitter;", "Lcom/facebook/business/capig/coordinator/pipeline/PipelineImplTopic;", "dispatcher", "Lkotlin/coroutines/CoroutineContext;", "exceptionHandler", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)V", "flow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "emit", "", "event", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribe", "Ljava/lang/AutoCloseable;", "consumer", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/AutoCloseable;", "signals.cloudbridge.v2.services.pipeline.pipeline-core-service.jar-java17"})
public final class FlowPipelineChannel
implements PipelineEmitter,
PipelineImplTopic {
    @NotNull
    private final CoroutineContext dispatcher;
    @NotNull
    private final CoroutineContext exceptionHandler;
    @NotNull
    private final MutableSharedFlow<PipelineDataRequestVO> flow;

    public FlowPipelineChannel(@NotNull CoroutineContext dispatcher, @NotNull CoroutineContext exceptionHandler) {
        Intrinsics.checkNotNullParameter((Object)dispatcher, (String)"dispatcher");
        Intrinsics.checkNotNullParameter((Object)exceptionHandler, (String)"exceptionHandler");
        this.dispatcher = dispatcher;
        this.exceptionHandler = exceptionHandler;
        this.flow = SharedFlowKt.MutableSharedFlow$default((int)0, (int)0, null, (int)7, null);
    }

    public /* synthetic */ FlowPipelineChannel(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            coroutineContext = (CoroutineContext)Dispatchers.getDefault();
        }
        if ((n & 2) != 0) {
            coroutineContext2 = (CoroutineContext)LoggingCoroutineExceptionHandler.INSTANCE;
        }
        this(coroutineContext, coroutineContext2);
    }

    @Nullable
    public Object emit(@NotNull PipelineDataRequestVO event, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.flow.emit((Object)event, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public AutoCloseable subscribe(@NotNull Function2<? super PipelineDataRequestVO, ? super Continuation<? super Unit>, ? extends Object> consumer) {
        Intrinsics.checkNotNullParameter(consumer, (String)"consumer");
        CompletableJob supervisorJob = SupervisorKt.SupervisorJob$default(null, (int)1, null);
        CoroutineScope scope = CoroutineScopeKt.CoroutineScope((CoroutineContext)this.dispatcher.plus((CoroutineContext)supervisorJob));
        BuildersKt.launch((CoroutineScope)scope, (CoroutineContext)this.exceptionHandler, (CoroutineStart)CoroutineStart.UNDISPATCHED, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, scope, consumer, null){
            int label;
            final /* synthetic */ FlowPipelineChannel this$0;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ Function2<PipelineDataRequestVO, Continuation<? super Unit>, Object> $consumer;
            {
                this.this$0 = $receiver;
                this.$scope = $scope;
                this.$consumer = $consumer;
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
                        this.label = 1;
                        Object object3 = FlowPipelineChannel.access$getFlow$p(this.this$0).collect(new FlowCollector(this.$scope, this.this$0, this.$consumer){
                            final /* synthetic */ CoroutineScope $scope;
                            final /* synthetic */ FlowPipelineChannel this$0;
                            final /* synthetic */ Function2<PipelineDataRequestVO, Continuation<? super Unit>, Object> $consumer;
                            {
                                this.$scope = $scope;
                                this.this$0 = $receiver;
                                this.$consumer = $consumer;
                            }

                            public final Object emit(PipelineDataRequestVO event, Continuation<? super Unit> $completion) {
                                BuildersKt.launch$default((CoroutineScope)this.$scope, (CoroutineContext)FlowPipelineChannel.access$getExceptionHandler$p(this.this$0), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$consumer, event, null){
                                    int label;
                                    final /* synthetic */ Function2<PipelineDataRequestVO, Continuation<? super Unit>, Object> $consumer;
                                    final /* synthetic */ PipelineDataRequestVO $event;
                                    {
                                        this.$consumer = $consumer;
                                        this.$event = $event;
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
                                                this.label = 1;
                                                Object object3 = this.$consumer.invoke((Object)this.$event, (Object)((Object)this));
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
                                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                    }

                                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                }), (int)2, null);
                                return Unit.INSTANCE;
                            }
                        }, (Continuation)this);
                        if (object3 != object2) throw new KotlinNothingValueException();
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        throw new KotlinNothingValueException();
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
        }));
        return () -> FlowPipelineChannel.subscribe$lambda$0(supervisorJob);
    }

    private static final void subscribe$lambda$0(CompletableJob $supervisorJob) {
        $supervisorJob.cancel();
    }

    public FlowPipelineChannel() {
        this(null, null, 3, null);
    }

    public static final /* synthetic */ MutableSharedFlow access$getFlow$p(FlowPipelineChannel $this) {
        return $this.flow;
    }

    public static final /* synthetic */ CoroutineContext access$getExceptionHandler$p(FlowPipelineChannel $this) {
        return $this.exceptionHandler;
    }
}

