/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.commons.coroutine.BatchKt
 *  com.facebook.business.cloudbridge.commons.coroutine.ChannelProcessorKt
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.github.benmanes.caffeine.cache.RemovalCause
 *  io.micrometer.core.instrument.Timer$Sample
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.channels.SendChannel
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.future.FutureKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.commons.coroutine.BatchKt;
import com.facebook.business.cloudbridge.commons.coroutine.ChannelProcessorKt;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.DataSinkHandler;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.RemovalCause;
import com.meta.business.cloudbridge.service.pipeline.PrivateDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServicePublisherFactory;
import io.micrometer.core.instrument.Timer;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.future.FutureKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R.\u0010\u000f\u001a\"\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u0011\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00130\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PrivateDestPublisher;", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/DataSinkHandler;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "cbMetrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "factory", "Lcom/meta/business/cloudbridge/service/pipeline/PrivatePipelineServicePublisherFactory;", "batchingEnabled", "", "batchPublishPeriod", "", "maxBatchSize", "", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/meta/business/cloudbridge/service/pipeline/PrivatePipelineServicePublisherFactory;ZJI)V", "cache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "Lcom/meta/business/cloudbridge/service/pipeline/PrivateDestPublisher$CacheKey;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/channels/SendChannel;", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "eventBatchedTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "publish", "", "events", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CacheKey", "Companion", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPrivateDestPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivateDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/PrivateDestPublisher\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,93:1\n59#2,2:94\n61#2:99\n62#2,2:123\n66#2:126\n55#3,3:96\n59#3:125\n1#4:100\n1485#5:101\n1510#5,3:102\n1513#5,3:112\n1557#5:115\n1628#5,3:116\n1557#5:119\n1628#5,3:120\n1510#5,6:127\n1557#5:133\n1628#5,3:134\n1557#5:137\n1628#5,3:138\n381#6,7:105\n*S KotlinDebug\n*F\n+ 1 PrivateDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/PrivateDestPublisher\n*L\n73#1:94,2\n73#1:99\n73#1:123,2\n73#1:126\n73#1:96,3\n73#1:125\n73#1:100\n75#1:101\n75#1:102,3\n75#1:112,3\n77#1:115\n77#1:116,3\n87#1:119\n87#1:120,3\n75#1:127,6\n77#1:133\n77#1:134,3\n87#1:137\n87#1:138,3\n75#1:105,7\n*E\n"})
public abstract class PrivateDestPublisher
implements DataSinkHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final PrivatePipelineServicePublisherFactory factory;
    private final boolean batchingEnabled;
    private final long batchPublishPeriod;
    private final int maxBatchSize;
    @NotNull
    private final CloudbridgeMetricsTracker eventBatchedTracker;
    @NotNull
    private final AsyncLoadingCache<CacheKey, SendChannel<List<ProcessableEvent>>> cache;
    @NotNull
    private static final Duration CACHE_EXPIRE_DURATION;

    public PrivateDestPublisher(@NotNull CloudBridgeScopes scopes, @NotNull CloudbridgeMetrics cbMetrics, @NotNull PrivatePipelineServicePublisherFactory factory, boolean batchingEnabled, long batchPublishPeriod, int maxBatchSize) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)cbMetrics, (String)"cbMetrics");
        Intrinsics.checkNotNullParameter((Object)factory, (String)"factory");
        this.scopes = scopes;
        this.factory = factory;
        this.batchingEnabled = batchingEnabled;
        this.batchPublishPeriod = batchPublishPeriod;
        this.maxBatchSize = maxBatchSize;
        this.eventBatchedTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)cbMetrics, (String)("pipeline_private_dest_event_batched_" + this.getClass().getSimpleName()), (boolean)false, (int)2, null);
        Caffeine caffeine = Caffeine.newBuilder().expireAfterWrite(CACHE_EXPIRE_DURATION).removalListener((arg_0, arg_1, arg_2) -> PrivateDestPublisher.cache$lambda$0(cache.1.INSTANCE, arg_0, arg_1, arg_2));
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"removalListener(...)");
        this.cache = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ PrivateDestPublisher this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(CacheKey key, Continuation<? super SendChannel<? super List<ProcessableEvent>>> $completion) {
                CloudBridgeScopes cloudBridgeScopes = PrivateDestPublisher.access$getScopes$p(this.this$0);
                String string = this.this$0.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
                return ChannelProcessorKt.channelProcessor((CoroutineScope)cloudBridgeScopes.newScope(string), (Function1)((Function1)new Function1<Flow<? extends List<? extends ProcessableEvent>>, Flow<?>>(key, this.this$0){
                    final /* synthetic */ CacheKey $key;
                    final /* synthetic */ PrivateDestPublisher this$0;
                    {
                        this.$key = $key;
                        this.this$0 = $receiver;
                        super(1);
                    }

                    public final Flow<?> invoke(Flow<? extends List<ProcessableEvent>> flow) {
                        Intrinsics.checkNotNullParameter(flow, (String)"flow");
                        Flow batched2 = this.$key.getBatchingEnabled() ? BatchKt.batch-8Mi8wO0((Flow)FlowKt.flatMapMerge$default(flow, (int)0, (Function2)((Function2)new Function2<List<? extends ProcessableEvent>, Continuation<? super Flow<? extends ProcessableEvent>>, Object>(null){
                            int label;
                            /* synthetic */ Object L$0;

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        List it = (List)this.L$0;
                                        return FlowKt.asFlow((Iterable)it);
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }

                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                                var3_3.L$0 = value;
                                return (Continuation)var3_3;
                            }

                            public final Object invoke(List<ProcessableEvent> p1, Continuation<? super Flow<ProcessableEvent>> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (int)1, null), (long)DurationKt.toDuration((long)this.$key.getBatchPublishPeriod(), (DurationUnit)DurationUnit.MILLISECONDS), (int)PrivateDestPublisher.access$getMaxBatchSize$p(this.this$0)) : flow;
                        return FlowKt.onEach(batched2, (Function2)((Function2)new Function2<List<? extends ProcessableEvent>, Continuation<? super Unit>, Object>(this.this$0, this.$key, null){
                            int label;
                            /* synthetic */ Object L$0;
                            final /* synthetic */ PrivateDestPublisher this$0;
                            final /* synthetic */ CacheKey $key;
                            {
                                this.this$0 = $receiver;
                                this.$key = $key;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        List batch = (List)this.L$0;
                                        CloudBridgeScopes cloudBridgeScopes = PrivateDestPublisher.access$getScopes$p(this.this$0);
                                        String string = this.this$0.getClass().getSimpleName();
                                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
                                        BuildersKt.launch$default((CoroutineScope)cloudBridgeScopes.newScope(string), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$key, (List<ProcessableEvent>)batch, null){
                                            int label;
                                            final /* synthetic */ PrivateDestPublisher this$0;
                                            final /* synthetic */ CacheKey $key;
                                            final /* synthetic */ List<ProcessableEvent> $batch;
                                            {
                                                this.this$0 = $receiver;
                                                this.$key = $key;
                                                this.$batch = $batch;
                                                super(2, $completion);
                                            }

                                            /*
                                             * Unable to fully structure code
                                             */
                                            public final Object invokeSuspend(Object var1_1) {
                                                var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        this.label = 1;
                                                        v0 = PrivateDestPublisher.access$getFactory$p(this.this$0).getPublisher(this.$key.getTenantID(), (Continuation<? super EventsPublisher>)((Continuation)this));
                                                        if (v0 == var2_2) {
                                                            return var2_2;
                                                        }
                                                        ** GOTO lbl13
                                                    }
                                                    case 1: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        v0 = $result;
lbl13:
                                                        // 2 sources

                                                        this.label = 2;
                                                        v1 = ((EventsPublisher)v0).publish(this.$batch, (Continuation<? super Unit>)((Continuation)this));
                                                        if (v1 == var2_2) {
                                                            return var2_2;
                                                        }
                                                        ** GOTO lbl21
                                                    }
                                                    case 2: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        v1 = $result;
lbl21:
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

                            public final Object invoke(List<ProcessableEvent> p1, Continuation<? super Unit> p2) {
                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }));
                    }
                }));
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    public /* synthetic */ PrivateDestPublisher(CloudBridgeScopes cloudBridgeScopes, CloudbridgeMetrics cloudbridgeMetrics, PrivatePipelineServicePublisherFactory privatePipelineServicePublisherFactory, boolean bl, long l, int n, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 8) != 0) {
            bl = true;
        }
        if ((n2 & 0x10) != 0) {
            l = 1000L;
        }
        if ((n2 & 0x20) != 0) {
            n = 1000;
        }
        this(cloudBridgeScopes, cloudbridgeMetrics, privatePipelineServicePublisherFactory, bl, l, n);
    }

    @Override
    @Nullable
    public Object publish(@NotNull List<ProcessableEvent> events, @NotNull Continuation<? super Unit> $completion) {
        return PrivateDestPublisher.publish$suspendImpl(this, events, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ Object publish$suspendImpl(PrivateDestPublisher var0, List<ProcessableEvent> var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof publish.1)) ** GOTO lbl-1000
        var33_3 = $completion;
        if ((var33_3.label & -2147483648) != 0) {
            var33_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(var0, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ PrivateDestPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PrivateDestPublisher.publish$suspendImpl(this.this$0, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var34_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $this.scopes;
                v1 = $this.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getSimpleName(...)");
                scope = v0.newScope(v1);
                this_$iv = $this.eventBatchedTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var10_17 /* !! */  = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv /* !! */  = var10_17 /* !! */ ;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                published = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv /* !! */ );
                $i$a$-track-PrivateDestPublisher$publish$2 = false;
                $this$groupBy$iv = events;
                $i$f$groupBy = false;
                var17_32 = $this$groupBy$iv;
                destination$iv$iv = new LinkedHashMap<K, V>();
                $i$f$groupByTo = false;
                for (T element$iv$iv : $this$groupByTo$iv$iv) {
                    it = (ProcessableEvent)element$iv$iv;
                    $i$a$-groupBy-PrivateDestPublisher$publish$2$1 = false;
                    key$iv$iv = it.getTenantId();
                    $this$getOrPut$iv$iv$iv = destination$iv$iv;
                    $i$f$getOrPut = false;
                    value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                    if (value$iv$iv$iv == null) {
                        $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv = false;
                        answer$iv$iv$iv = new ArrayList<E>();
                        $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                        v2 /* !! */  = answer$iv$iv$iv;
                    } else {
                        v2 /* !! */  = value$iv$iv$iv;
                    }
                    list$iv$iv = (List)v2 /* !! */ ;
                    list$iv$iv.add(element$iv$iv);
                }
                $this$map$iv = destination$iv$iv.entrySet();
                $i$f$map = false;
                $this$groupByTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    list$iv$iv = (Map.Entry)item$iv$iv;
                    var29_58 = destination$iv$iv;
                    $i$a$-map-PrivateDestPublisher$publish$2$2 = false;
                    groupKey = (String)list$iv$iv.getKey();
                    events = (List)list$iv$iv.getValue();
                    var29_58.add(new Pair((Object)new CacheKey(groupKey, $this.batchingEnabled, $this.batchPublishPeriod), (Object)events));
                }
                $this$map$iv = (List)destination$iv$iv;
                $i$f$map = false;
                $this$mapTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    list$iv$iv = (Pair)item$iv$iv;
                    var29_58 = destination$iv$iv;
                    $i$a$-map-PrivateDestPublisher$publish$2$3 = false;
                    key = (CacheKey)list$iv$iv.component1();
                    events = (List)list$iv$iv.component2();
                    var29_58.add(BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($this, key, (List<ProcessableEvent>)events, null){
                        int label;
                        final /* synthetic */ PrivateDestPublisher this$0;
                        final /* synthetic */ CacheKey $key;
                        final /* synthetic */ List<ProcessableEvent> $events;
                        {
                            this.this$0 = $receiver;
                            this.$key = $key;
                            this.$events = $events;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object var1_1) {
                            var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    v0 = PrivateDestPublisher.access$getCache$p(this.this$0).get((Object)this.$key);
                                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                                    this.label = 1;
                                    v1 = FutureKt.await((CompletionStage)v0, (Continuation)((Continuation)this));
                                    if (v1 == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl15
                                }
                                case 1: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v1 = $result;
lbl15:
                                    // 2 sources

                                    this.label = 2;
                                    v2 = ((SendChannel)v1).send(this.$events, (Continuation)this);
                                    if (v2 == var2_2) {
                                        return var2_2;
                                    }
                                    ** GOTO lbl23
                                }
                                case 2: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v2 = $result;
lbl23:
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
                    }), (int)3, null));
                }
                $continuation.L$0 = events;
                $continuation.L$1 = this_$iv;
                $continuation.L$2 = this_$iv$iv;
                $continuation.L$3 = sample$iv$iv;
                $continuation.L$4 = published;
                $continuation.label = 1;
                v3 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)$continuation);
                ** if (v3 != var34_5) goto lbl96
lbl95:
                // 1 sources

                return var34_5;
lbl96:
                // 1 sources

                ** GOTO lbl113
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-PrivateDestPublisher$publish$2 = false;
                published = (CloudbridgeMetricsTracker)$continuation.L$4;
                sample$iv$iv = (Timer.Sample)$continuation.L$3;
                this_$iv$iv = (MetersTimer)$continuation.L$2;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$1;
                events = (List)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl113:
                    // 2 sources

                    UsageTracker.invoke-impl((CloudbridgeMetricsTracker)published, (double)events.size());
                    var11_18 = Result.constructor-impl((Object)Unit.INSTANCE);
                    {
                        catch (Throwable var12_21) {
                            var11_18 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var12_21));
                        }
                    }
                    var10_17 /* !! */  = var11_18;
                    if (Result.exceptionOrNull-impl((Object)var10_17 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var10_17 /* !! */ );
                    var31_61 /* !! */  = var10_17 /* !! */ ;
                    ** GOTO lbl206
                }
                catch (Throwable var31_62) {
                    throw var31_62;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        published = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-PrivateDestPublisher$publish$2 = false;
        $this$groupBy$iv = events;
        $i$f$groupBy = false;
        $this$mapTo$iv$iv = $this$groupBy$iv;
        destination$iv$iv = new LinkedHashMap<K, V>();
        $i$f$groupByTo = false;
        for (T element$iv$iv : $this$groupByTo$iv$iv) {
            it = (ProcessableEvent)element$iv$iv;
            $i$a$-groupBy-PrivateDestPublisher$publish$2$1 = false;
            key$iv$iv = it.getTenantId();
            $this$getOrPut$iv$iv$iv = destination$iv$iv;
            $i$f$getOrPut = false;
            value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
            if (value$iv$iv$iv == null) {
                $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv = false;
                answer$iv$iv$iv = new ArrayList<E>();
                $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                v4 /* !! */  = answer$iv$iv$iv;
            } else {
                v4 /* !! */  = value$iv$iv$iv;
            }
            list$iv$iv = (List)v4 /* !! */ ;
            list$iv$iv.add(element$iv$iv);
        }
        $this$map$iv = destination$iv$iv.entrySet();
        $i$f$map = false;
        $this$groupByTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        for (T item$iv$iv : $this$mapTo$iv$iv) {
            var22_43 = (Map.Entry)item$iv$iv;
            var29_59 = destination$iv$iv;
            $i$a$-map-PrivateDestPublisher$publish$2$2 = false;
            groupKey = (String)var22_43.getKey();
            events = (List)var22_43.getValue();
            var29_59.add(new Pair((Object)new CacheKey(groupKey, $this.batchingEnabled, $this.batchPublishPeriod), (Object)events));
        }
        $this$map$iv = (List)destination$iv$iv;
        $i$f$map = false;
        $this$mapTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        for (T item$iv$iv : $this$mapTo$iv$iv) {
            var22_43 = (Pair)item$iv$iv;
            var29_59 = destination$iv$iv;
            $i$a$-map-PrivateDestPublisher$publish$2$3 = false;
            key = (CacheKey)var22_43.component1();
            events = (List)var22_43.component2();
            var29_59.add(BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null));
        }
        $continuation.L$0 = events;
        $continuation.L$1 = published;
        $continuation.label = 2;
        v5 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)$continuation);
        if (v5 == var34_5) {
            return var34_5;
        }
        ** GOTO lbl203
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-PrivateDestPublisher$publish$2 = false;
                published = (CloudbridgeMetricsTracker)$continuation.L$1;
                events = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl203:
                // 2 sources

                UsageTracker.invoke-impl((CloudbridgeMetricsTracker)published, (double)events.size());
lbl206:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object shouldPublish(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super Boolean> $completion) {
        return DataSinkHandler.DefaultImpls.shouldPublish(this, data, $completion);
    }

    @Override
    public void close() {
        DataSinkHandler.DefaultImpls.close(this);
    }

    @Override
    @Nullable
    public Object consume(@NotNull PipelineDataRequestVO data, @NotNull Continuation<? super Unit> $completion) {
        return DataSinkHandler.DefaultImpls.consume(this, data, $completion);
    }

    @Override
    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return DataSinkHandler.DefaultImpls.stop(this, $completion);
    }

    private static final void cache$lambda$0(Function3 $tmp0, Object p0, Object p1, RemovalCause p2) {
        $tmp0.invoke(p0, p1, (Object)p2);
    }

    public static final /* synthetic */ AsyncLoadingCache access$getCache$p(PrivateDestPublisher $this) {
        return $this.cache;
    }

    public static final /* synthetic */ CloudBridgeScopes access$getScopes$p(PrivateDestPublisher $this) {
        return $this.scopes;
    }

    public static final /* synthetic */ int access$getMaxBatchSize$p(PrivateDestPublisher $this) {
        return $this.maxBatchSize;
    }

    public static final /* synthetic */ PrivatePipelineServicePublisherFactory access$getFactory$p(PrivateDestPublisher $this) {
        return $this.factory;
    }

    static {
        Duration duration = Duration.ofHours(2L);
        Intrinsics.checkNotNullExpressionValue((Object)duration, (String)"ofHours(...)");
        CACHE_EXPIRE_DURATION = duration;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PrivateDestPublisher$CacheKey;", "", "tenantID", "", "batchingEnabled", "", "batchPublishPeriod", "", "(Ljava/lang/String;ZJ)V", "getBatchPublishPeriod", "()J", "getBatchingEnabled", "()Z", "getTenantID", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
    private static final class CacheKey {
        @NotNull
        private final String tenantID;
        private final boolean batchingEnabled;
        private final long batchPublishPeriod;

        public CacheKey(@NotNull String tenantID, boolean batchingEnabled, long batchPublishPeriod) {
            Intrinsics.checkNotNullParameter((Object)tenantID, (String)"tenantID");
            this.tenantID = tenantID;
            this.batchingEnabled = batchingEnabled;
            this.batchPublishPeriod = batchPublishPeriod;
        }

        @NotNull
        public final String getTenantID() {
            return this.tenantID;
        }

        public final boolean getBatchingEnabled() {
            return this.batchingEnabled;
        }

        public final long getBatchPublishPeriod() {
            return this.batchPublishPeriod;
        }

        @NotNull
        public final String component1() {
            return this.tenantID;
        }

        public final boolean component2() {
            return this.batchingEnabled;
        }

        public final long component3() {
            return this.batchPublishPeriod;
        }

        @NotNull
        public final CacheKey copy(@NotNull String tenantID, boolean batchingEnabled, long batchPublishPeriod) {
            Intrinsics.checkNotNullParameter((Object)tenantID, (String)"tenantID");
            return new CacheKey(tenantID, batchingEnabled, batchPublishPeriod);
        }

        public static /* synthetic */ CacheKey copy$default(CacheKey cacheKey, String string, boolean bl, long l, int n, Object object) {
            if ((n & 1) != 0) {
                string = cacheKey.tenantID;
            }
            if ((n & 2) != 0) {
                bl = cacheKey.batchingEnabled;
            }
            if ((n & 4) != 0) {
                l = cacheKey.batchPublishPeriod;
            }
            return cacheKey.copy(string, bl, l);
        }

        @NotNull
        public String toString() {
            return "CacheKey(tenantID=" + this.tenantID + ", batchingEnabled=" + this.batchingEnabled + ", batchPublishPeriod=" + this.batchPublishPeriod + ")";
        }

        public int hashCode() {
            int result = this.tenantID.hashCode();
            result = result * 31 + Boolean.hashCode(this.batchingEnabled);
            result = result * 31 + Long.hashCode(this.batchPublishPeriod);
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheKey)) {
                return false;
            }
            CacheKey cacheKey = (CacheKey)other;
            if (!Intrinsics.areEqual((Object)this.tenantID, (Object)cacheKey.tenantID)) {
                return false;
            }
            if (this.batchingEnabled != cacheKey.batchingEnabled) {
                return false;
            }
            return this.batchPublishPeriod == cacheKey.batchPublishPeriod;
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PrivateDestPublisher$Companion;", "", "()V", "CACHE_EXPIRE_DURATION", "Ljava/time/Duration;", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

