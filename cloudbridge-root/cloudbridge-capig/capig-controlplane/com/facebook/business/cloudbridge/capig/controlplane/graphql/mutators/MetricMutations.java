/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.telemetry.FunnelEvent
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventError
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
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
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.MetricMutations;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.telemetry.FunnelEvent;
import com.facebook.business.cloudbridge.telemetry.FunnelEventError;
import com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010H\u0002J\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00140\u0013R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/MetricMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "cloudbridgeFlags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "getFunnelEventFromInput", "Lcom/facebook/business/cloudbridge/telemetry/FunnelEvent;", "env", "Lgraphql/schema/DataFetchingEnvironment;", "inputAsMap", "", "", "logMetric", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nMetricMutations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetricMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/MetricMutations\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,77:1\n1#2:78\n1187#3,2:79\n1261#3,4:81\n*S KotlinDebug\n*F\n+ 1 MetricMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/MetricMutations\n*L\n72#1:79,2\n72#1:81,4\n*E\n"})
public final class MetricMutations {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final CloudbridgeFlags cloudbridgeFlags;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public MetricMutations(@NotNull CloudBridgeScopes scopes, @NotNull CloudbridgeMetrics metrics2, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull CloudbridgeFlags cloudbridgeFlags) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)metrics2, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)cloudbridgeFlags, (String)"cloudbridgeFlags");
        this.scopes = scopes;
        this.metrics = metrics2;
        this.telemetryLogger = telemetryLogger;
        this.cloudbridgeFlags = cloudbridgeFlags;
    }

    @NotNull
    public final DataFetcher<CompletionStage<Object>> logMetric() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Object>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ MetricMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var5_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = MetricMutations.access$getCloudbridgeFlags$p(this.this$0).get("logging", (Continuation)this);
                        ** if (v0 != var5_2) goto lbl13
lbl12:
                        // 1 sources

                        return var5_2;
lbl13:
                        // 1 sources

                        ** GOTO lbl20
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl20:
                        // 2 sources

                        isFunnelLoggingDisabled = Intrinsics.areEqual((Object)((CloudbridgeFlagSet)v0).getBool("ui_funnel_logging_disabled"), (Object)Boxing.boxBoolean((boolean)true));
                        v1 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)v1);
                        funnelEvent = MetricMutations.access$getFunnelEventFromInput(this.this$0, env, (Map)v1);
                        if (!isFunnelLoggingDisabled) ** GOTO lbl27
                        CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)MetricMutations.access$getMetrics$p(this.this$0), (String)funnelEvent.getEventName(), (boolean)false, (int)2, null).getMeters().usageCounter().increment();
                        ** GOTO lbl38
lbl27:
                        // 1 sources

                        this.L$0 = null;
                        this.label = 2;
                        v2 = MetricMutations.access$getTelemetryLogger$p(this.this$0).logFunnelEvent(funnelEvent, (Continuation)this);
                        ** if (v2 != var5_2) goto lbl32
lbl31:
                        // 1 sources

                        return var5_2;
lbl32:
                        // 1 sources

                        ** GOTO lbl38
                    }
                    case 2: {
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v2 = $result;
lbl38:
                            // 3 sources

                            return Boxing.boxBoolean((boolean)true);
                        }
                        catch (Exception e) {
                            MetricMutations.access$getLogger$cp().error((Throwable)e, (Function0)new Function0<Object>(e){
                                final /* synthetic */ Exception $e;
                                {
                                    this.$e = $e;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Failed to log tracking metrics event counter. Error message: " + this.$e.getMessage();
                                }
                            });
                            return Unit.INSTANCE;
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<Object> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * WARNING - void declaration
     */
    private final FunnelEvent getFunnelEventFromInput(DataFetchingEnvironment env, Map<String, ? extends Object> inputAsMap) {
        Map map;
        FunnelEventPipelineData funnelEventPipelineData;
        FunnelEventPipelineData funnelEventPipelineData2;
        FunnelEventError funnelEventError;
        FunnelEventError funnelEventError2;
        Map it;
        String string;
        String string2;
        String string3;
        Map errorInput = (Map)inputAsMap.get("error");
        Map pipelineDataInput = (Map)inputAsMap.get("pipelineData");
        List additionalDataInput = (List)inputAsMap.get("additionalData");
        Object object = inputAsMap.get("eventName");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
        String string4 = (String)object;
        String string5 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
        String string6 = string5;
        Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"id(...)");
        Object object2 = inputAsMap.get("accountId");
        Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.String");
        String string7 = (String)object2;
        Map map2 = errorInput;
        if (map2 != null) {
            Map map3 = map2;
            string3 = string7;
            string2 = string6;
            string = string4;
            boolean bl = false;
            funnelEventError2 = new FunnelEventError(it);
            string4 = string;
            string6 = string2;
            string7 = string3;
            funnelEventError = funnelEventError2;
        } else {
            funnelEventError = null;
        }
        Map map4 = pipelineDataInput;
        if (map4 != null) {
            it = map4;
            funnelEventError2 = funnelEventError;
            string3 = string7;
            string2 = string6;
            string = string4;
            boolean bl = false;
            funnelEventPipelineData2 = new FunnelEventPipelineData(it);
            string4 = string;
            string6 = string2;
            string7 = string3;
            funnelEventError = funnelEventError2;
            funnelEventPipelineData = funnelEventPipelineData2;
        } else {
            funnelEventPipelineData = null;
        }
        List list = additionalDataInput;
        if (list != null) {
            void $this$associateTo$iv$iv;
            void $this$associate$iv;
            Iterable iterable = list;
            funnelEventPipelineData2 = funnelEventPipelineData;
            funnelEventError2 = funnelEventError;
            string3 = string7;
            string2 = string6;
            string = string4;
            boolean $i$f$associate = false;
            int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
            void var10_15 = $this$associate$iv;
            Map destination$iv$iv = new LinkedHashMap(capacity$iv);
            boolean $i$f$associateTo = false;
            for (Object element$iv$iv : $this$associateTo$iv$iv) {
                Map map5 = destination$iv$iv;
                Map it2 = (Map)element$iv$iv;
                boolean bl = false;
                Object v = it2.get("key");
                Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                Pair pair = TuplesKt.to((Object)((String)v), it2.get("value"));
                map5.put(pair.getFirst(), pair.getSecond());
            }
            Map map6 = destination$iv$iv;
            string4 = string;
            string6 = string2;
            string7 = string3;
            funnelEventError = funnelEventError2;
            funnelEventPipelineData = funnelEventPipelineData2;
            map = map6;
        } else {
            map = null;
        }
        Map map7 = map;
        FunnelEventPipelineData funnelEventPipelineData3 = funnelEventPipelineData;
        FunnelEventError funnelEventError3 = funnelEventError;
        String string8 = string7;
        String string9 = string6;
        String string10 = string4;
        FunnelEvent funnelEvent = new FunnelEvent(string10, string9, string8, funnelEventError3, funnelEventPipelineData3, map7);
        return funnelEvent;
    }

    public static final /* synthetic */ CloudbridgeFlags access$getCloudbridgeFlags$p(MetricMutations $this) {
        return $this.cloudbridgeFlags;
    }

    public static final /* synthetic */ FunnelEvent access$getFunnelEventFromInput(MetricMutations $this, DataFetchingEnvironment env, Map inputAsMap) {
        return $this.getFunnelEventFromInput(env, inputAsMap);
    }

    public static final /* synthetic */ CloudbridgeMetrics access$getMetrics$p(MetricMutations $this) {
        return $this.metrics;
    }

    public static final /* synthetic */ InfraTelemetryPublisher access$getTelemetryLogger$p(MetricMutations $this) {
        return $this.telemetryLogger;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/MetricMutations$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

