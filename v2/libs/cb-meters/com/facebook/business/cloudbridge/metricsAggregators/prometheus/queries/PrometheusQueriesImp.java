/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.TimeoutKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.prometheus.queries;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientCacheWrapper;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.queries.PrometheusQueries;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 )2\u00020\u0001:\u0002)*B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\rJ:\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0012J,\u0010\u0013\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0014J:\u0010\u0015\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0012J:\u0010\u0016\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0012J:\u0010\u0018\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0012JH\u0010\u001a\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u001bJ:\u0010\u001c\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0012J\"\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010 J0\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001f0\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0#2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010 J\u0018\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\nH\u0096@\u00a2\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/queries/PrometheusQueriesImp;", "Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/queries/PrometheusQueries;", "client", "Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/client/PrometheusClientCacheWrapper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/client/PrometheusClientCacheWrapper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "fetchCloudbridgeMetrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "timeWindow", "", "queryTime", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCountsByPixelsAndCategories", "categories", "", "pixelIDs", "(Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDataUsage", "(Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDomainDataByPixelsAndCategories", "fetchEventCountByCategories", "sources", "fetchEventCountByCategoriesAndType", "events", "fetchEventCountByCategoriesPixelAndType", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventDataByPixelsAndCategories", "fetchHeadlessAPIByRegex", "", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchIngressHitByRegex", "targets", "", "([Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRawLatestTimestampData", "removeEvents", "", "pixelID", "Companion", "QueryFilter", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
public final class PrometheusQueriesImp
implements PrometheusQueries {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PrometheusClientCacheWrapper client;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    private static final long PROM_QUERY_TIMEOUT_MS = 100000L;
    @NotNull
    private static final String PROM_LOOK_BACK = "15m";
    @NotNull
    private static final String PROM_OFFSET = "10m";
    @NotNull
    private static final String AMP_STEP = "1m";
    @NotNull
    private static final String GKE_STEP = "3m";

    public PrometheusQueriesImp(@NotNull PrometheusClientCacheWrapper client, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)client, (String)"client");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.client = client;
        this.clusterMetadata = clusterMetadata;
    }

    @Override
    @Nullable
    public Object fetchCountsByPixelsAndCategories(@NotNull Set<String> categories, @NotNull Set<String> pixelIDs, @NotNull String timeWindow, @NotNull String queryTime, @NotNull Continuation<? super RangeVectorResponse> $completion) {
        QueryFilter filter = new QueryFilter().applyFilters(categories, pixelIDs, SetsKt.emptySet(), SetsKt.emptySet());
        String query = this.clusterMetadata.getClusterType() == ClusterType.AWS_APPRUNNER ? "sum by (category, pixel) (increase(last_over_time(counter_total{" + filter + "}[15m])[" + timeWindow + ":1m] @ " + queryTime + "))" : "sum by (category, pixel) (increase(counter_total{" + filter + "}[" + timeWindow + "] @ " + queryTime + ") or (last_over_time(counter_total{" + filter + "}[15m] @ " + queryTime + ") unless counter_total{" + filter + "} offset 10m @ " + queryTime + "))";
        return this.client.queryRangeVector(query, $completion);
    }

    @Override
    @Nullable
    public Object fetchDataUsage(@NotNull Set<String> categories, @NotNull String timeWindow, @NotNull String queryTime, @NotNull Continuation<? super RangeVectorResponse> $completion) {
        QueryFilter filter = new QueryFilter().applyFilters(categories, SetsKt.emptySet(), SetsKt.emptySet(), SetsKt.emptySet());
        String query = "sum by (category, pixel) (increase(counter_total{" + filter + "}[" + timeWindow + "] @ " + queryTime + ") or (last_over_time(counter_total{" + filter + "}[15m] @ " + queryTime + ") unless counter_total{" + filter + "} offset 10m @ " + queryTime + "))";
        return this.client.queryRangeVector(query, $completion);
    }

    @Override
    @Nullable
    public Object fetchRawLatestTimestampData(@NotNull String queryTime, @NotNull Continuation<? super RangeVectorResponse> $completion) {
        QueryFilter filter = new QueryFilter().applyFilters(SetsKt.emptySet(), SetsKt.emptySet(), SetsKt.emptySet(), SetsKt.emptySet());
        String query = "last_over_time(lastFired{" + filter + "}[15m] @ " + queryTime + ")";
        return this.client.queryRangeVector(query, $completion);
    }

    @Override
    @Nullable
    public Object fetchIngressHitByRegex(@NotNull String[] targets, @NotNull String timeWindow, @NotNull Continuation<? super Map<String, EventCounter>> $completion) {
        return TimeoutKt.withTimeout((long)100000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends EventCounter>>, Object>(this, targets, timeWindow, null){
            int label;
            final /* synthetic */ PrometheusQueriesImp this$0;
            final /* synthetic */ String[] $targets;
            final /* synthetic */ String $timeWindow;
            {
                this.this$0 = $receiver;
                this.$targets = $targets;
                this.$timeWindow = $timeWindow;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var23_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        filter = this.this$0.new QueryFilter().applyFilters(SetsKt.emptySet(), SetsKt.emptySet(), SetsKt.emptySet(), ArraysKt.toSet((Object[])this.$targets));
                        query = "increase(ingress_hit_total{" + filter + "}[" + this.$timeWindow + "])";
                        this.label = 1;
                        v0 = PrometheusQueriesImp.access$getClient$p(this.this$0).queryRangeVector(query, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                        if (v0 == var23_2) {
                            return var23_2;
                        }
                        ** GOTO lbl15
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl15:
                        // 2 sources

                        $this$mapValues$iv = ((RangeVectorResponse)v0).getMetricMap();
                        $i$f$mapValues = false;
                        var6_7 = $this$mapValues$iv;
                        destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                        $i$f$mapValuesTo = false;
                        $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                        $i$f$associateByTo = false;
                        for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                            var13_14 = (Map.Entry)element$iv$iv$iv;
                            var14_15 = destination$iv$iv;
                            $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                            var16_17 = (Map.Entry)element$iv$iv$iv;
                            var21_21 = it$iv$iv.getKey();
                            var20_20 = var14_15;
                            $i$a$-mapValues-PrometheusQueriesImp$fetchIngressHitByRegex$2$1 = false;
                            v = ((Number)var16_17.getValue()).longValue();
                            var22_22 = new EventCounter(v, 0L, 2, null);
                            var20_20.put(var21_21, var22_22);
                        }
                        return destination$iv$iv;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, EventCounter>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Override
    @Nullable
    public Object fetchHeadlessAPIByRegex(@NotNull String timeWindow, @NotNull Continuation<? super Map<String, EventCounter>> $completion) {
        return TimeoutKt.withTimeout((long)100000L, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends EventCounter>>, Object>(this, timeWindow, null){
            int label;
            final /* synthetic */ PrometheusQueriesImp this$0;
            final /* synthetic */ String $timeWindow;
            {
                this.this$0 = $receiver;
                this.$timeWindow = $timeWindow;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var23_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        filter = this.this$0.new QueryFilter().applyFilters(SetsKt.emptySet(), SetsKt.emptySet(), SetsKt.emptySet(), SetsKt.emptySet());
                        query = "increase(headless_api_calls_total{" + filter + "}[" + this.$timeWindow + "])";
                        this.label = 1;
                        v0 = PrometheusQueriesImp.access$getClient$p(this.this$0).queryRangeVector(query, (Continuation<? super RangeVectorResponse>)((Continuation)this));
                        if (v0 == var23_2) {
                            return var23_2;
                        }
                        ** GOTO lbl15
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl15:
                        // 2 sources

                        $this$mapValues$iv = ((RangeVectorResponse)v0).getPathMetricMap();
                        $i$f$mapValues = false;
                        var6_7 = $this$mapValues$iv;
                        destination$iv$iv = new LinkedHashMap<K, V>(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
                        $i$f$mapValuesTo = false;
                        $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
                        $i$f$associateByTo = false;
                        for (T element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                            var13_14 = (Map.Entry)element$iv$iv$iv;
                            var14_15 = destination$iv$iv;
                            $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv = false;
                            var16_17 = (Map.Entry)element$iv$iv$iv;
                            var21_21 = it$iv$iv.getKey();
                            var20_20 = var14_15;
                            $i$a$-mapValues-PrometheusQueriesImp$fetchHeadlessAPIByRegex$2$1 = false;
                            v = ((Number)var16_17.getValue()).longValue();
                            var22_22 = new EventCounter(v, 0L, 2, null);
                            var20_20.put(var21_21, var22_22);
                        }
                        return destination$iv$iv;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, EventCounter>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Override
    @Nullable
    public Object fetchEventDataByPixelsAndCategories(@NotNull Set<String> categories, @NotNull Set<String> pixelIDs, @NotNull String timeWindow, @NotNull String queryTime, @NotNull Continuation<? super RangeVectorResponse> $completion) {
        QueryFilter filter = new QueryFilter().applyFilters(categories, pixelIDs, SetsKt.emptySet(), SetsKt.emptySet());
        String query = this.clusterMetadata.getClusterType() == ClusterType.AWS_APPRUNNER ? "increase(last_over_time(counter_total{" + filter + "}[15m])[" + timeWindow + ":1m] @ " + queryTime + ")" : "increase(counter_total{" + filter + "}[" + timeWindow + "] @ " + queryTime + ") or (last_over_time(counter_total{" + filter + "}[15m] @ " + queryTime + ") unless counter_total{" + filter + "} offset 10m @ " + queryTime + ")";
        return this.client.queryRangeVector(query, $completion);
    }

    @Override
    @Nullable
    public Object fetchDomainDataByPixelsAndCategories(@NotNull Set<String> categories, @NotNull Set<String> pixelIDs, @NotNull String timeWindow, @NotNull String queryTime, @NotNull Continuation<? super RangeVectorResponse> $completion) {
        QueryFilter filter = new QueryFilter().applyFilters(categories, pixelIDs, SetsKt.emptySet(), SetsKt.emptySet());
        String query = this.clusterMetadata.getClusterType() == ClusterType.AWS_APPRUNNER ? "increase(last_over_time(domainCounter_total{" + filter + "}[15m])[" + timeWindow + ":1m] @ " + queryTime + ")" : "increase(domainCounter_total{" + filter + "}[" + timeWindow + "] @ " + queryTime + ") or (last_over_time(domainCounter_total{" + filter + "}[15m] @ " + queryTime + ") unless domainCounter_total{" + filter + "} offset 10m @ " + queryTime + ")";
        return this.client.queryRangeVector(query, $completion);
    }

    @Override
    @Nullable
    public Object fetchEventCountByCategories(@NotNull Set<String> categories, @NotNull Set<String> sources, @NotNull String timeWindow, @NotNull String queryTime, @NotNull Continuation<? super RangeVectorResponse> $completion) {
        QueryFilter filter = new QueryFilter().applyFilters(categories, sources, SetsKt.emptySet(), SetsKt.emptySet());
        String query = this.clusterMetadata.getClusterType() == ClusterType.AWS_APPRUNNER ? "sum by (category) (increase(last_over_time(counter_total{" + filter + "}[15m])[" + timeWindow + ":1m] @ " + queryTime + "))" : "sum by (category) ((increase(counter_total{" + filter + "}[" + timeWindow + "] @ " + queryTime + ") or (last_over_time(counter_total{" + filter + "}[15m] @ " + queryTime + ") unless counter_total{" + filter + "} offset 10m @ " + queryTime + ")))";
        return this.client.queryRangeVector(query, $completion);
    }

    @Override
    @Nullable
    public Object fetchEventCountByCategoriesAndType(@NotNull Set<String> categories, @NotNull Set<String> events, @NotNull String timeWindow, @NotNull String queryTime, @NotNull Continuation<? super RangeVectorResponse> $completion) {
        QueryFilter filter = new QueryFilter().applyFilters(categories, SetsKt.emptySet(), events, SetsKt.emptySet());
        String query = this.clusterMetadata.getClusterType() == ClusterType.AWS_APPRUNNER ? "sum by (category, event) (increase(last_over_time(counter_total{" + filter + "}[15m])[" + timeWindow + ":1m] @ " + queryTime + "))" : "sum by (category, event) ((increase(counter_total{" + filter + "}[" + timeWindow + "] @ " + queryTime + ") or (last_over_time(counter_total{" + filter + "}[15m] @ " + queryTime + ") unless counter_total{" + filter + "} offset 10m @ " + queryTime + ")))";
        return this.client.queryRangeVector(query, $completion);
    }

    @Override
    @Nullable
    public Object fetchEventCountByCategoriesPixelAndType(@NotNull Set<String> categories, @NotNull Set<String> pixelIDs, @NotNull Set<String> events, @NotNull String timeWindow, @NotNull String queryTime, @NotNull Continuation<? super RangeVectorResponse> $completion) {
        QueryFilter filter = new QueryFilter().applyFilters(categories, pixelIDs, events, SetsKt.emptySet());
        String query = this.clusterMetadata.getClusterType() == ClusterType.AWS_APPRUNNER ? "sum by (category, event, pixel) (increase(last_over_time(counter_total{" + filter + "}[15m])[" + timeWindow + ":1m] @ " + queryTime + "))" : "sum by (category, event, pixel) ((increase(counter_total{" + filter + "}[" + timeWindow + "] @ " + queryTime + ") or (last_over_time(counter_total{" + filter + "}[15m] @ " + queryTime + ") unless counter_total{" + filter + "} offset 10m @ " + queryTime + ")))";
        return this.client.queryRangeVector(query, $completion);
    }

    @Override
    @Nullable
    public Object fetchCloudbridgeMetrics(@NotNull String timeWindow, long queryTime, @NotNull Continuation<? super RangeVectorResponse> $completion) {
        QueryFilter filter = new QueryFilter().applyCBMetricsFilters();
        String query = this.clusterMetadata.getClusterType() == ClusterType.GCP_GKE ? "sum by (meter_name, name, context) (increase(last_over_time(label_join({__name__=\"timer_seconds_count\", cluster=\"" + this.clusterMetadata.getClusterName() + "\"}, \"meter_name\", \"\", \"__name__\")[15m:3m])[" + timeWindow + ":3m] @ " + queryTime + ") or increase(last_over_time(label_join({__name__=\"timer_seconds_sum\", cluster=\"" + this.clusterMetadata.getClusterName() + "\"}, \"meter_name\", \"\", \"__name__\")[15m:3m])[" + timeWindow + ":3m] @ " + queryTime + ") or increase(last_over_time(label_join({__name__=\"error_total\", cluster=\"" + this.clusterMetadata.getClusterName() + "\"}, \"meter_name\", \"\", \"__name__\")[15m:3m])[" + timeWindow + ":3m] @ " + queryTime + ") or increase(last_over_time(label_join({__name__=\"used_total\", cluster=\"" + this.clusterMetadata.getClusterName() + "\"}, \"meter_name\", \"\", \"__name__\")[15m:3m])[" + timeWindow + ":3m] @ " + queryTime + "))" : "sum by (meter_name, name, context) (increase(last_over_time(label_join({" + filter + "}, \"meter_name\", \"\", \"__name__\")[15m:1m])[" + timeWindow + ":1m] @ " + queryTime + "))";
        return this.client.queryRangeVector(query, $completion);
    }

    @Override
    @Nullable
    public Object removeEvents(@Nullable String pixelID, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.client.removeEvents(pixelID, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ PrometheusClientCacheWrapper access$getClient$p(PrometheusQueriesImp $this) {
        return $this.client;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/queries/PrometheusQueriesImp$Companion;", "", "()V", "AMP_STEP", "", "GKE_STEP", "PROM_LOOK_BACK", "PROM_OFFSET", "PROM_QUERY_TIMEOUT_MS", "", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010\t\u001a\u00060\u0000R\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\n\u0010\f\u001a\u00060\u0000R\u00020\nJB\u0010\r\u001a\u00060\u0000R\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000fJ\b\u0010\u0013\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/queries/PrometheusQueriesImp$QueryFilter;", "", "(Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/queries/PrometheusQueriesImp;)V", "filter", "", "getFilter", "()Ljava/lang/String;", "setFilter", "(Ljava/lang/String;)V", "addFilter", "Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/queries/PrometheusQueriesImp;", "newFilter", "applyCBMetricsFilters", "applyFilters", "categories", "", "pixelIDs", "events", "targets", "toString", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
    public final class QueryFilter {
        @NotNull
        private String filter = "";

        @NotNull
        public final String getFilter() {
            return this.filter;
        }

        public final void setFilter(@NotNull String string) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
            this.filter = string;
        }

        private final QueryFilter addFilter(String newFilter) {
            this.filter = this.filter + (StringsKt.isBlank((CharSequence)this.filter) ? "" : ", ") + newFilter;
            return this;
        }

        @NotNull
        public final QueryFilter applyCBMetricsFilters() {
            this.addFilter("__name__=~\"timer_seconds_(count|sum)|error_total|used_total\"");
            return this;
        }

        @NotNull
        public final QueryFilter applyFilters(@NotNull Set<String> categories, @NotNull Set<String> pixelIDs, @NotNull Set<String> events, @NotNull Set<String> targets) {
            Intrinsics.checkNotNullParameter(categories, (String)"categories");
            Intrinsics.checkNotNullParameter(pixelIDs, (String)"pixelIDs");
            Intrinsics.checkNotNullParameter(events, (String)"events");
            Intrinsics.checkNotNullParameter(targets, (String)"targets");
            if (!((Collection)pixelIDs).isEmpty()) {
                String pixelIDsJointString = CollectionsKt.joinToString$default((Iterable)pixelIDs, (CharSequence)"|", null, null, (int)0, null, null, (int)62, null);
                this.addFilter("pixel=~\"" + pixelIDsJointString + "\"");
            }
            if (!((Collection)categories).isEmpty()) {
                String categoriesJointString = CollectionsKt.joinToString$default((Iterable)categories, (CharSequence)"|", null, null, (int)0, null, null, (int)62, null);
                this.addFilter("category=~\"" + categoriesJointString + "\"");
            }
            if (!((Collection)targets).isEmpty()) {
                String targetsJointString = CollectionsKt.joinToString$default((Iterable)targets, (CharSequence)"|", null, null, (int)0, null, null, (int)62, null);
                this.addFilter("target=~\"" + targetsJointString + "\"");
            }
            if (!((Collection)events).isEmpty()) {
                String eventsJointString = CollectionsKt.joinToString$default((Iterable)events, (CharSequence)"|", null, null, (int)0, null, null, (int)62, null);
                this.addFilter("event=~\"" + eventsJointString + "\"");
            }
            if (PrometheusQueriesImp.this.clusterMetadata.getClusterType() == ClusterType.GCP_GKE) {
                this.addFilter("cluster=\"" + PrometheusQueriesImp.this.clusterMetadata.getClusterName() + "\"");
            }
            return this;
        }

        @NotNull
        public String toString() {
            return this.filter;
        }
    }
}

