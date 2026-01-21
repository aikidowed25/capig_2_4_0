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
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineDestinationEventFilterConfigs
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.github.benmanes.caffeine.cache.RemovalCause
 *  io.micrometer.core.instrument.Timer$Sample
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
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
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.DataSinkHandler;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineDestinationEventFilterConfigs;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.RemovalCause;
import com.meta.business.cloudbridge.service.pipeline.MultiDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory;
import io.micrometer.core.instrument.Timer;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u0000 \"2\u00020\u0001:\u0002!\"B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0004J\u001c\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@\u00a2\u0006\u0002\u0010 R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R.\u0010\u000f\u001a\"\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u0011\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00130\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/MultiDestPublisher;", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/DataSinkHandler;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "cbMetrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "factory", "Lcom/meta/business/cloudbridge/service/pipeline/PipelineServicePublisherFactory;", "batchingEnabled", "", "batchPublishPeriod", "", "maxBatchSize", "", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/meta/business/cloudbridge/service/pipeline/PipelineServicePublisherFactory;ZJI)V", "cache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "Lcom/meta/business/cloudbridge/service/pipeline/MultiDestPublisher$CacheKey;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/channels/SendChannel;", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "eventBatchedTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "applyDestinationEventFilters", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "data", "destinationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DestinationConfig;", "publish", "", "events", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CacheKey", "Companion", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nMultiDestPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/MultiDestPublisher\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,142:1\n59#2,2:143\n61#2:148\n62#2,2:172\n66#2:175\n55#3,3:145\n59#3:174\n1#4:149\n1485#5:150\n1510#5,3:151\n1513#5,3:161\n1557#5:164\n1628#5,3:165\n1557#5:168\n1628#5,3:169\n1510#5,6:176\n1557#5:182\n1628#5,3:183\n1557#5:186\n1628#5,3:187\n827#5:190\n855#5,2:191\n381#6,7:154\n*S KotlinDebug\n*F\n+ 1 MultiDestPublisher.kt\ncom/meta/business/cloudbridge/service/pipeline/MultiDestPublisher\n*L\n96#1:143,2\n96#1:148\n96#1:172,2\n96#1:175\n96#1:145,3\n96#1:174\n96#1:149\n98#1:150\n98#1:151,3\n98#1:161,3\n100#1:164\n100#1:165,3\n113#1:168\n113#1:169,3\n98#1:176,6\n100#1:182\n100#1:183,3\n113#1:186\n113#1:187,3\n134#1:190\n134#1:191,2\n98#1:154,7\n*E\n"})
public abstract class MultiDestPublisher
implements DataSinkHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final PipelineServicePublisherFactory factory;
    private final boolean batchingEnabled;
    private final long batchPublishPeriod;
    private final int maxBatchSize;
    @NotNull
    private final CloudbridgeMetricsTracker eventBatchedTracker;
    @NotNull
    private final AsyncLoadingCache<CacheKey, SendChannel<List<ProcessableEvent>>> cache;
    @NotNull
    private static final Duration CACHE_EXPIRE_DURATION;

    public MultiDestPublisher(@NotNull CloudBridgeScopes scopes, @NotNull CloudbridgeMetrics cbMetrics, @NotNull PipelineServicePublisherFactory factory, boolean batchingEnabled, long batchPublishPeriod, int maxBatchSize) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)cbMetrics, (String)"cbMetrics");
        Intrinsics.checkNotNullParameter((Object)factory, (String)"factory");
        this.scopes = scopes;
        this.factory = factory;
        this.batchingEnabled = batchingEnabled;
        this.batchPublishPeriod = batchPublishPeriod;
        this.maxBatchSize = maxBatchSize;
        this.eventBatchedTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)cbMetrics, (String)("pipeline_dest_event_batched_" + this.getClass().getSimpleName()), (boolean)false, (int)2, null);
        Caffeine caffeine = Caffeine.newBuilder().expireAfterWrite(CACHE_EXPIRE_DURATION).removalListener((arg_0, arg_1, arg_2) -> MultiDestPublisher.cache$lambda$0(cache.1.INSTANCE, arg_0, arg_1, arg_2));
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"removalListener(...)");
        this.cache = BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this, cbMetrics){
            final /* synthetic */ MultiDestPublisher this$0;
            final /* synthetic */ CloudbridgeMetrics $cbMetrics;
            {
                this.this$0 = $receiver;
                this.$cbMetrics = $cbMetrics;
            }

            public final Object load(CacheKey key, Continuation<? super SendChannel<? super List<ProcessableEvent>>> $completion) {
                CloudBridgeScopes cloudBridgeScopes = MultiDestPublisher.access$getScopes$p(this.this$0);
                String string = this.this$0.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
                return ChannelProcessorKt.channelProcessor((CoroutineScope)cloudBridgeScopes.newScope(string), (Function1)((Function1)new Function1<Flow<? extends List<? extends ProcessableEvent>>, Flow<?>>(key, this.this$0, this.$cbMetrics){
                    final /* synthetic */ CacheKey $key;
                    final /* synthetic */ MultiDestPublisher this$0;
                    final /* synthetic */ CloudbridgeMetrics $cbMetrics;
                    {
                        this.$key = $key;
                        this.this$0 = $receiver;
                        this.$cbMetrics = $cbMetrics;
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
                        }), (int)1, null), (long)DurationKt.toDuration((long)this.$key.getBatchPublishPeriod(), (DurationUnit)DurationUnit.MILLISECONDS), (int)MultiDestPublisher.access$getMaxBatchSize$p(this.this$0)) : flow;
                        return FlowKt.onEach(batched2, (Function2)((Function2)new Function2<List<? extends ProcessableEvent>, Continuation<? super Unit>, Object>(this.this$0, this.$key, this.$cbMetrics, null){
                            int label;
                            /* synthetic */ Object L$0;
                            final /* synthetic */ MultiDestPublisher this$0;
                            final /* synthetic */ CacheKey $key;
                            final /* synthetic */ CloudbridgeMetrics $cbMetrics;
                            {
                                this.this$0 = $receiver;
                                this.$key = $key;
                                this.$cbMetrics = $cbMetrics;
                                super(2, $completion);
                            }

                            public final Object invokeSuspend(Object object) {
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)object);
                                        List batch = (List)this.L$0;
                                        CloudBridgeScopes cloudBridgeScopes = MultiDestPublisher.access$getScopes$p(this.this$0);
                                        String string = this.this$0.getClass().getSimpleName();
                                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
                                        BuildersKt.launch$default((CoroutineScope)cloudBridgeScopes.newScope(string), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, this.$key, (List<ProcessableEvent>)batch, this.$cbMetrics, null){
                                            Object L$0;
                                            int label;
                                            final /* synthetic */ MultiDestPublisher this$0;
                                            final /* synthetic */ CacheKey $key;
                                            final /* synthetic */ List<ProcessableEvent> $batch;
                                            final /* synthetic */ CloudbridgeMetrics $cbMetrics;
                                            {
                                                this.this$0 = $receiver;
                                                this.$key = $key;
                                                this.$batch = $batch;
                                                this.$cbMetrics = $cbMetrics;
                                                super(2, $completion);
                                            }

                                            /*
                                             * Unable to fully structure code
                                             * Could not resolve type clashes
                                             */
                                            public final Object invokeSuspend(Object var1_1) {
                                                var21_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                switch (this.label) {
                                                    case 0: {
                                                        ResultKt.throwOnFailure((Object)var1_1);
                                                        this.label = 1;
                                                        v0 = MultiDestPublisher.access$getFactory$p(this.this$0).getPublisher(this.$key.getTenantID(), this.$key.getSinkID(), (Continuation<? super EventsPublisher>)((Continuation)this));
                                                        if (v0 == var21_2) {
                                                            return var21_2;
                                                        }
                                                        ** GOTO lbl13
                                                    }
                                                    case 1: {
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        v0 = $result;
lbl13:
                                                        // 2 sources

                                                        publisher = (EventsPublisher)v0;
                                                        this.L$0 = publisher;
                                                        this.label = 2;
                                                        v1 = publisher.publish(this.$batch, (Continuation<? super Unit>)((Continuation)this));
                                                        if (v1 == var21_2) {
                                                            return var21_2;
                                                        }
                                                        ** GOTO lbl24
                                                    }
                                                    case 2: {
                                                        publisher = (EventsPublisher)this.L$0;
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        v1 = $result;
lbl24:
                                                        // 2 sources

                                                        $this$groupBy$iv = this.$batch;
                                                        $i$f$groupBy = false;
                                                        var6_7 = $this$groupBy$iv;
                                                        destination$iv$iv = new LinkedHashMap<K, V>();
                                                        $i$f$groupByTo = false;
                                                        var9_12 = $this$groupByTo$iv$iv.iterator();
                                                        while (var9_12.hasNext()) {
                                                            element$iv$iv = var9_12.next();
                                                            it = (ProcessableEvent)element$iv$iv;
                                                            $i$a$-groupBy-MultiDestPublisher$cache$2$1$1$1$dataSourceTypeToEventCount$1 = false;
                                                            Intrinsics.checkNotNullExpressionValue((Object)it.getSourceType().toString().toLowerCase(Locale.ROOT), (String)"toLowerCase(...)");
                                                            $this$getOrPut$iv$iv$iv = destination$iv$iv;
                                                            $i$f$getOrPut = false;
                                                            value$iv$iv$iv /* !! */  = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
                                                            if (value$iv$iv$iv /* !! */  == null) {
                                                                $i$a$-getOrPut-CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv = false;
                                                                answer$iv$iv$iv = new ArrayList<E>();
                                                                $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
                                                                v2 /* !! */  = answer$iv$iv$iv;
                                                            } else {
                                                                v2 /* !! */  = value$iv$iv$iv /* !! */ ;
                                                            }
                                                            list$iv$iv = (List)v2 /* !! */ ;
                                                            list$iv$iv.add(element$iv$iv);
                                                        }
                                                        $this$mapValues$iv = destination$iv$iv;
                                                        $i$f$mapValues = false;
                                                        $this$groupByTo$iv$iv = $this$mapValues$iv;
                                                        destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                                                        $i$f$mapValuesTo = false;
                                                        $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                                                        $i$f$associateByTo = false;
                                                        for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                                                            key$iv$iv = (Map.Entry)element$iv$iv$iv;
                                                            var14_23 = destination$iv$iv;
                                                            $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                                                            value$iv$iv$iv /* !! */  = (Map.Entry)element$iv$iv$iv;
                                                            var19_30 = it$iv$iv.getKey();
                                                            var18_29 = var14_23;
                                                            $i$a$-mapValues-MultiDestPublisher$cache$2$1$1$1$dataSourceTypeToEventCount$2 = false;
                                                            var20_31 = Boxing.boxInt((int)((List)it.getValue()).size());
                                                            var18_29.put(var19_30, var20_31);
                                                        }
                                                        dataSourceTypeToEventCount = destination$iv$iv;
                                                        v3 = publisher.getDestinationType().toString().toLowerCase(Locale.ROOT);
                                                        Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"toLowerCase(...)");
                                                        destinationType = v3;
                                                        $i$f$mapValues = dataSourceTypeToEventCount;
                                                        var6_7 = this.$cbMetrics;
                                                        $i$f$forEach = false;
                                                        var8_11 = $this$forEach$iv.entrySet().iterator();
                                                        while (var8_11.hasNext()) {
                                                            it = element$iv = var8_11.next();
                                                            $i$a$-forEach-MultiDestPublisher$cache$2$1$1$1$1 = false;
                                                            trackerName = it.getKey() + "_to_" + destinationType + "_published_count";
                                                            CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)var6_7, (String)trackerName, (boolean)false, (int)2, null).getMeters().usageCounter().increment((double)((Number)it.getValue()).intValue());
                                                        }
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

    public /* synthetic */ MultiDestPublisher(CloudBridgeScopes cloudBridgeScopes, CloudbridgeMetrics cloudbridgeMetrics, PipelineServicePublisherFactory pipelineServicePublisherFactory, boolean bl, long l, int n, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 8) != 0) {
            bl = true;
        }
        if ((n2 & 0x10) != 0) {
            l = 1000L;
        }
        if ((n2 & 0x20) != 0) {
            n = 1000;
        }
        this(cloudBridgeScopes, cloudbridgeMetrics, pipelineServicePublisherFactory, bl, l, n);
    }

    @Override
    @Nullable
    public Object publish(@NotNull List<ProcessableEvent> events, @NotNull Continuation<? super Unit> $completion) {
        return MultiDestPublisher.publish$suspendImpl(this, events, $completion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ Object publish$suspendImpl(MultiDestPublisher var0, List<ProcessableEvent> var1_1, Continuation<? super Unit> $completion) {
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
                final /* synthetic */ MultiDestPublisher this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return MultiDestPublisher.publish$suspendImpl(this.this$0, null, (Continuation<? super Unit>)((Continuation)this));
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
                $i$a$-track-MultiDestPublisher$publish$2 = false;
                $this$groupBy$iv = events;
                $i$f$groupBy = false;
                var17_32 = $this$groupBy$iv;
                destination$iv$iv = new LinkedHashMap<K, V>();
                $i$f$groupByTo = false;
                for (T element$iv$iv : $this$groupByTo$iv$iv) {
                    it = (ProcessableEvent)element$iv$iv;
                    $i$a$-groupBy-MultiDestPublisher$publish$2$1 = false;
                    key$iv$iv = TuplesKt.to((Object)it.getTenantId(), (Object)it.getDestinationId());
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
                    var29_60 = destination$iv$iv;
                    $i$a$-map-MultiDestPublisher$publish$2$2 = false;
                    pair = (Pair)list$iv$iv.getKey();
                    events = (List)list$iv$iv.getValue();
                    tenantId = (String)pair.getFirst();
                    destID = (String)pair.getSecond();
                    var29_60.add(new Pair((Object)new CacheKey(tenantId, destID, $this.batchingEnabled, $this.batchPublishPeriod), (Object)events));
                }
                $this$map$iv = (List)destination$iv$iv;
                $i$f$map = false;
                $this$mapTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    list$iv$iv = (Pair)item$iv$iv;
                    var29_60 = destination$iv$iv;
                    $i$a$-map-MultiDestPublisher$publish$2$3 = false;
                    key = (CacheKey)list$iv$iv.component1();
                    events = (List)list$iv$iv.component2();
                    var29_60.add(BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($this, key, (List<ProcessableEvent>)events, null){
                        int label;
                        final /* synthetic */ MultiDestPublisher this$0;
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
                                    v0 = MultiDestPublisher.access$getCache$p(this.this$0).get((Object)this.$key);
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
                ** if (v3 != var34_5) goto lbl98
lbl97:
                // 1 sources

                return var34_5;
lbl98:
                // 1 sources

                ** GOTO lbl115
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-MultiDestPublisher$publish$2 = false;
                published = (CloudbridgeMetricsTracker)$continuation.L$4;
                sample$iv$iv = (Timer.Sample)$continuation.L$3;
                this_$iv$iv = (MetersTimer)$continuation.L$2;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$1;
                events = (List)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl115:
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
                    var31_63 /* !! */  = var10_17 /* !! */ ;
                    ** GOTO lbl210
                }
                catch (Throwable var31_64) {
                    throw var31_64;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        published = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-MultiDestPublisher$publish$2 = false;
        $this$groupBy$iv = events;
        $i$f$groupBy = false;
        $this$mapTo$iv$iv = $this$groupBy$iv;
        destination$iv$iv = new LinkedHashMap<K, V>();
        $i$f$groupByTo = false;
        for (T element$iv$iv : $this$groupByTo$iv$iv) {
            it = (ProcessableEvent)element$iv$iv;
            $i$a$-groupBy-MultiDestPublisher$publish$2$1 = false;
            key$iv$iv = TuplesKt.to((Object)it.getTenantId(), (Object)it.getDestinationId());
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
            var29_61 = destination$iv$iv;
            $i$a$-map-MultiDestPublisher$publish$2$2 = false;
            pair = (Pair)var22_43.getKey();
            events = (List)var22_43.getValue();
            tenantId = (String)pair.getFirst();
            destID = (String)pair.getSecond();
            var29_61.add(new Pair((Object)new CacheKey(tenantId, destID, $this.batchingEnabled, $this.batchPublishPeriod), (Object)events));
        }
        $this$map$iv = (List)destination$iv$iv;
        $i$f$map = false;
        $this$mapTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        for (T item$iv$iv : $this$mapTo$iv$iv) {
            var22_43 = (Pair)item$iv$iv;
            var29_61 = destination$iv$iv;
            $i$a$-map-MultiDestPublisher$publish$2$3 = false;
            key = (CacheKey)var22_43.component1();
            events = (List)var22_43.component2();
            var29_61.add(BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)3, null));
        }
        $continuation.L$0 = events;
        $continuation.L$1 = published;
        $continuation.label = 2;
        v5 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)$continuation);
        if (v5 == var34_5) {
            return var34_5;
        }
        ** GOTO lbl207
        {
            case 2: {
                $i$f$track = false;
                $i$a$-track-MultiDestPublisher$publish$2 = false;
                published = (CloudbridgeMetricsTracker)$continuation.L$1;
                events = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl207:
                // 2 sources

                UsageTracker.invoke-impl((CloudbridgeMetricsTracker)published, (double)events.size());
lbl210:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    protected final PipelineDataRequestVO applyDestinationEventFilters(@NotNull PipelineDataRequestVO data, @NotNull DestinationConfig destinationConfig) {
        void $this$filterNotTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        Intrinsics.checkNotNullParameter((Object)destinationConfig, (String)"destinationConfig");
        PipelineDestinationEventFilterConfigs pipelineDestinationEventFilterConfigs = (PipelineDestinationEventFilterConfigs)ConversionKt.readConfig((Map)destinationConfig.getCustomConfigs(), (String)PipelineDestinationEventFilterConfigs.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(PipelineDestinationEventFilterConfigs.class));
        List list = pipelineDestinationEventFilterConfigs != null ? pipelineDestinationEventFilterConfigs.getPipelineDestinationBlockedEvents() : null;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List blockedEvents = list;
        Iterable $this$filterNot$iv = data.getEventList();
        boolean $i$f$filterNot = false;
        Iterable iterable = $this$filterNot$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterNotTo = false;
        for (Object element$iv$iv : $this$filterNotTo$iv$iv) {
            ServerSideEvent it = (ServerSideEvent)element$iv$iv;
            boolean bl = false;
            if (CollectionsKt.contains((Iterable)blockedEvents, (Object)it.getEventName()) || it.getIsWeb2appValue() && !Intrinsics.areEqual((Object)destinationConfig.getType(), (Object)DataDestinationType.META_CONVERSIONS_API.toString())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List filteredEvents = (List)destination$iv$iv;
        return PipelineDataRequestVO.copy$default((PipelineDataRequestVO)data, null, null, null, null, null, (List)filteredEvents, null, (long)0L, null, null, null, null, (int)4063, null);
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

    public static final /* synthetic */ AsyncLoadingCache access$getCache$p(MultiDestPublisher $this) {
        return $this.cache;
    }

    public static final /* synthetic */ CloudBridgeScopes access$getScopes$p(MultiDestPublisher $this) {
        return $this.scopes;
    }

    public static final /* synthetic */ int access$getMaxBatchSize$p(MultiDestPublisher $this) {
        return $this.maxBatchSize;
    }

    public static final /* synthetic */ PipelineServicePublisherFactory access$getFactory$p(MultiDestPublisher $this) {
        return $this.factory;
    }

    static {
        Duration duration = Duration.ofHours(2L);
        Intrinsics.checkNotNullExpressionValue((Object)duration, (String)"ofHours(...)");
        CACHE_EXPIRE_DURATION = duration;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\bH\u00c6\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f\u00a8\u0006\u001b"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/MultiDestPublisher$CacheKey;", "", "tenantID", "", "sinkID", "batchingEnabled", "", "batchPublishPeriod", "", "(Ljava/lang/String;Ljava/lang/String;ZJ)V", "getBatchPublishPeriod", "()J", "getBatchingEnabled", "()Z", "getSinkID", "()Ljava/lang/String;", "getTenantID", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
    private static final class CacheKey {
        @NotNull
        private final String tenantID;
        @NotNull
        private final String sinkID;
        private final boolean batchingEnabled;
        private final long batchPublishPeriod;

        public CacheKey(@NotNull String tenantID, @NotNull String sinkID, boolean batchingEnabled, long batchPublishPeriod) {
            Intrinsics.checkNotNullParameter((Object)tenantID, (String)"tenantID");
            Intrinsics.checkNotNullParameter((Object)sinkID, (String)"sinkID");
            this.tenantID = tenantID;
            this.sinkID = sinkID;
            this.batchingEnabled = batchingEnabled;
            this.batchPublishPeriod = batchPublishPeriod;
        }

        @NotNull
        public final String getTenantID() {
            return this.tenantID;
        }

        @NotNull
        public final String getSinkID() {
            return this.sinkID;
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

        @NotNull
        public final String component2() {
            return this.sinkID;
        }

        public final boolean component3() {
            return this.batchingEnabled;
        }

        public final long component4() {
            return this.batchPublishPeriod;
        }

        @NotNull
        public final CacheKey copy(@NotNull String tenantID, @NotNull String sinkID, boolean batchingEnabled, long batchPublishPeriod) {
            Intrinsics.checkNotNullParameter((Object)tenantID, (String)"tenantID");
            Intrinsics.checkNotNullParameter((Object)sinkID, (String)"sinkID");
            return new CacheKey(tenantID, sinkID, batchingEnabled, batchPublishPeriod);
        }

        public static /* synthetic */ CacheKey copy$default(CacheKey cacheKey, String string, String string2, boolean bl, long l, int n, Object object) {
            if ((n & 1) != 0) {
                string = cacheKey.tenantID;
            }
            if ((n & 2) != 0) {
                string2 = cacheKey.sinkID;
            }
            if ((n & 4) != 0) {
                bl = cacheKey.batchingEnabled;
            }
            if ((n & 8) != 0) {
                l = cacheKey.batchPublishPeriod;
            }
            return cacheKey.copy(string, string2, bl, l);
        }

        @NotNull
        public String toString() {
            return "CacheKey(tenantID=" + this.tenantID + ", sinkID=" + this.sinkID + ", batchingEnabled=" + this.batchingEnabled + ", batchPublishPeriod=" + this.batchPublishPeriod + ")";
        }

        public int hashCode() {
            int result = this.tenantID.hashCode();
            result = result * 31 + this.sinkID.hashCode();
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
            if (!Intrinsics.areEqual((Object)this.sinkID, (Object)cacheKey.sinkID)) {
                return false;
            }
            if (this.batchingEnabled != cacheKey.batchingEnabled) {
                return false;
            }
            return this.batchPublishPeriod == cacheKey.batchPublishPeriod;
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/MultiDestPublisher$Companion;", "", "()V", "CACHE_EXPIRE_DURATION", "Ljava/time/Duration;", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

