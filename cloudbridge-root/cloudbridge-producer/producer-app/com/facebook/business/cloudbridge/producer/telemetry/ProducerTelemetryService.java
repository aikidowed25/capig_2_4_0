/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.InlineMetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EndpointMetricsSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.producer.telemetry;

import com.facebook.business.cloudbridge.cb.telemetry.InlineMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.commons.activeTelemetry.TelemetryMessage;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EndpointMetricsSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.producer.telemetry.ProducerTelemetryService;
import io.vertx.core.json.JsonObject;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0082@\u00a2\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0086@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/producer/telemetry/ProducerTelemetryService;", "", "metricProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "SYSTEM_VERSION", "", "getInlineMetricsProviders", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMessage", "Lcom/facebook/business/cloudbridge/commons/activeTelemetry/TelemetryMessage;", "Lio/vertx/core/json/JsonObject;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
public final class ProducerTelemetryService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final MetricsProviderList metricProviderList;
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final String SYSTEM_VERSION;
    @NotNull
    public static final String SYSTEM = "PRODUCER";
    @NotNull
    public static final String PAYLOAD_VERSION = "producer-payload-v1";
    public static final int FETCH_LAST_MINS = 15;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public ProducerTelemetryService(@Named(value="producer telemetry metrics provider list") @NotNull MetricsProviderList metricProviderList, @NotNull MetricsAggregator metricsAggregator, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)metricProviderList, (String)"metricProviderList");
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.metricProviderList = metricProviderList;
        this.metricsAggregator = metricsAggregator;
        this.SYSTEM_VERSION = "producer-" + clusterMetadata.getAppVersion();
    }

    @Nullable
    public final Object getMessage(@NotNull Continuation<? super TelemetryMessage<JsonObject>> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TelemetryMessage<JsonObject>>, Object>(this, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ ProducerTelemetryService this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        this.L$0 = $this$coroutineScope;
                        this.label = 1;
                        v0 = ProducerTelemetryService.access$getInlineMetricsProviders(this.this$0, (Continuation)this);
                        if (v0 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        producerInlineMetricsProviders = (List)v0;
                        this.L$0 = $this$coroutineScope;
                        this.label = 2;
                        v1 = ProducerTelemetryService.access$getMetricProviderList$p(this.this$0).getProviders(producerInlineMetricsProviders, (Continuation)this);
                        if (v1 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl27
                    }
                    case 2: {
                        $this$coroutineScope = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl27:
                        // 2 sources

                        $this$map$iv = (Iterable)v1;
                        $i$f$map = false;
                        var7_8 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var12_17 = (MetricsProvider)item$iv$iv;
                            var14_19 = destination$iv$iv;
                            $i$a$-map-ProducerTelemetryService$getMessage$2$metricsList$1 = false;
                            var14_19.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super JsonObject>, Object>((MetricsProvider)provider, null){
                                int label;
                                final /* synthetic */ MetricsProvider $provider;
                                {
                                    this.$provider = $provider;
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
                                            Object object3 = this.$provider.getMetrics((Continuation)this);
                                            Object object4 = object3;
                                            if (object3 != object2) return (JsonObject)object4;
                                            return object2;
                                        }
                                        case 1: {
                                            Object object4;
                                            try {
                                                void $result;
                                                ResultKt.throwOnFailure((Object)$result);
                                                object4 = $result;
                                                return (JsonObject)object4;
                                            }
                                            catch (Exception e) {
                                                ProducerTelemetryService.access$getLogger$cp().error((Throwable)e, (Function0)getMessage.metricsList.1.1.INSTANCE);
                                                return new JsonObject();
                                            }
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                public final Object invoke(CoroutineScope p1, Continuation<? super JsonObject> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (int)3, null));
                        }
                        metricsList = (List)destination$iv$iv;
                        payload = new JsonObject();
                        this.L$0 = payload;
                        this.label = 3;
                        v2 = AwaitKt.awaitAll((Collection)metricsList, (Continuation)((Continuation)this));
                        if (v2 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl52
                    }
                    case 3: {
                        payload = (JsonObject)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl52:
                        // 2 sources

                        $this$forEach$iv = (Iterable)v2;
                        $i$f$forEach = false;
                        for (T element$iv : $this$forEach$iv) {
                            metric = (JsonObject)element$iv;
                            $i$a$-forEach-ProducerTelemetryService$getMessage$2$1 = false;
                            payload.mergeIn(metric);
                        }
                        var6_7 = ProducerTelemetryService.access$getSYSTEM_VERSION$p(this.this$0);
                        var7_10 = String.valueOf(Instant.now().getEpochSecond());
                        var8_11 = CollectionsKt.emptyList();
                        return new TelemetryMessage("PRODUCER", var6_7, var7_10, "producer-payload-v1", var8_11, (Object)payload);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super TelemetryMessage<JsonObject>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    private final Object getInlineMetricsProviders(Continuation<? super List<? extends MetricsProvider>> $completion) {
        InlineMetricsProvider endpointMetricsProvider2 = new InlineMetricsProvider("endpoint_metric_map_provider", (Function1)new Function1<Continuation<? super JsonObject>, Object>(this, null){
            int label;
            final /* synthetic */ ProducerTelemetryService this$0;
            {
                this.this$0 = $receiver;
                super(1, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = ProducerTelemetryService.access$getMetricsAggregator$p(this.this$0).fetchEndpointMetrics(15, "producer", (Continuation)this);
                        ** if (v0 != var5_2) goto lbl11
lbl10:
                        // 1 sources

                        return var5_2;
lbl11:
                        // 1 sources

                        ** GOTO lbl17
                    }
                    case 1: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl17:
                            // 2 sources

                            var3_3 = (EndpointMetricsSnapshot)v0;
                        }
                        catch (Exception e) {
                            ProducerTelemetryService.access$getLogger$cp().error((Throwable)e, (Function0)getInlineMetricsProviders.endpointMetricsProvider.endpointMetrics.1.INSTANCE);
                            var3_3 = new EndpointMetricsSnapshot(MapsKt.emptyMap());
                        }
                        endpointMetrics = var3_3;
                        v1 = (EventCounter)endpointMetrics.getEndpointHitMap().get("events_endpoint");
                        eventsEndpointHit = v1 != null ? v1.getCount() : 0L;
                        return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)"events_endpoint_hit", (Object)Boxing.boxLong((long)eventsEndpointHit))));
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(Continuation<? super JsonObject> p1) {
                return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
            }
        });
        return CollectionsKt.listOf((Object)endpointMetricsProvider2);
    }

    public static final /* synthetic */ Object access$getInlineMetricsProviders(ProducerTelemetryService $this, Continuation $completion) {
        return $this.getInlineMetricsProviders((Continuation<? super List<? extends MetricsProvider>>)$completion);
    }

    public static final /* synthetic */ MetricsProviderList access$getMetricProviderList$p(ProducerTelemetryService $this) {
        return $this.metricProviderList;
    }

    public static final /* synthetic */ String access$getSYSTEM_VERSION$p(ProducerTelemetryService $this) {
        return $this.SYSTEM_VERSION;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ MetricsAggregator access$getMetricsAggregator$p(ProducerTelemetryService $this) {
        return $this.metricsAggregator;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/producer/telemetry/ProducerTelemetryService$Companion;", "", "()V", "FETCH_LAST_MINS", "", "PAYLOAD_VERSION", "", "SYSTEM", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

