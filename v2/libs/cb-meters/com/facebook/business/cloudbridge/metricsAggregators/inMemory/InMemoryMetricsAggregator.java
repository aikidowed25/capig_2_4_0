/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.data.DataSetUsageSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EndpointMetricsSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.HeadlessAPISnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.MetricsResponse
 *  com.facebook.business.cloudbridge.metricsAggregators.data.PipelineUsageData$DataDestUsageData
 *  com.facebook.business.cloudbridge.metricsAggregators.data.PipelineUsageData$DataSourceUsageData
 *  com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse
 *  com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse$Data
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryAhpSourceAndDestinationSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryDomainSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventBreakdownSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventCountSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryPublishErrorCodeSnapshot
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
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.inMemory;

import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.DataSetUsageSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.EndpointMetricsSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.HeadlessAPISnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.MetricsResponse;
import com.facebook.business.cloudbridge.metricsAggregators.data.PipelineUsageData;
import com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryAhpSourceAndDestinationSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryDomainSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventBreakdownSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventCountSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryEventSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.TelemetryPublishErrorCodeSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.inMemory.InMemoryMetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.utils.MetricsUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00bc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J*\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000eJR\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\b0\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u0014J,\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ,\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ,\u0010\u001f\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ,\u0010\"\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0096@\u00a2\u0006\u0002\u0010#J \u0010$\u001a\u00020%2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\tH\u0096@\u00a2\u0006\u0002\u0010'J6\u0010(\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020)2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\b\u0010*\u001a\u0004\u0018\u00010)H\u0016J.\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010/J,\u00100\u001a\u0002012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u00102J:\u00103\u001a\u0002012\f\u00104\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u00105J8\u00106\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u0002010\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u00102J\u001c\u00107\u001a\u0002012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u001bH\u0096@\u00a2\u0006\u0002\u00108J\u0016\u00109\u001a\u00020:2\u0006\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010;J\u0016\u0010<\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010=J,\u0010>\u001a\u00020?2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010@J:\u0010A\u001a\u00020B2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u00105J,\u0010D\u001a\u00020E2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u00102J,\u0010F\u001a\u00020G2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u001bH\u0096@\u00a2\u0006\u0002\u0010\u001cJ,\u0010H\u001a\u00020I2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u00102JR\u0010J\u001a\u00020K2\u0018\u0010L\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001b0\b2\u0018\u0010M\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001b0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010NJ\u0018\u0010O\u001a\u00020P2\b\u0010Q\u001a\u0004\u0018\u00010\tH\u0096@\u00a2\u0006\u0002\u0010RR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006S"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/inMemory/InMemoryMetricsAggregator;", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "counter", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "(Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;)V", "metricsUtil", "Lcom/facebook/business/cloudbridge/metricsAggregators/utils/MetricsUtils;", "fetchCloudbridgeMetrics", "", "", "timeWindowMins", "", "queryTimestamp", "", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCountsByPixelsAndCategories", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "pixelIDs", "", "categories", "(Ljava/util/Set;Ljava/util/Set;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDataDestUsage", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/PipelineUsageData$DataDestUsageData;", "data", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/MetricsResponse;", "timeStampData", "dataDestIDs", "", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/MetricsResponse;Lcom/facebook/business/cloudbridge/metricsAggregators/data/MetricsResponse;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDataSetUsage", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/DataSetUsageSnapshot;", "fetchDataSourceUsage", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/PipelineUsageData$DataSourceUsageData;", "dataSourceIDs", "fetchDataUsage", "(IJLjava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEndpointMetrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EndpointMetricsSnapshot;", "type", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventCount", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "timestamps", "fetchEventDataFromKey", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventDataSnapshot;", "id", "key", "(Ljava/lang/String;Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventMetrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSnapshot;", "(Ljava/util/List;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventMetricsForUI", "tenantIDs", "(Ljava/util/List;Ljava/util/List;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventMetricsPerPixel", "fetchEventMetricsPlaceholder", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchHeadlessAPIMetrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/HeadlessAPISnapshot;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRawLatestTimestampDataExternal", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchTelemetryDomainSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryDomainSnapshot;", "(Ljava/util/Set;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchTelemetryEventBreakdownSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventBreakdownSnapshot;", "events", "fetchTelemetryEventCountSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventCountSnapshot;", "fetchTelemetryEventSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventSnapshot;", "fetchTelemetryPublishErrorCodeSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryPublishErrorCodeSnapshot;", "fetchTelemetrySourceAndDestinationSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryAhpSourceAndDestinationSnapshot;", "sourcesList", "destinationList", "(Ljava/util/Map;Ljava/util/Map;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeEvents", "", "pixelID", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
@SourceDebugExtension(value={"SMAP\nInMemoryMetricsAggregator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMemoryMetricsAggregator.kt\ncom/facebook/business/cloudbridge/metricsAggregators/inMemory/InMemoryMetricsAggregator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n1279#2,2:282\n1293#2,2:284\n1279#2,2:286\n1293#2,4:288\n1296#2:292\n1863#2,2:293\n*S KotlinDebug\n*F\n+ 1 InMemoryMetricsAggregator.kt\ncom/facebook/business/cloudbridge/metricsAggregators/inMemory/InMemoryMetricsAggregator\n*L\n46#1:282,2\n46#1:284,2\n47#1:286,2\n47#1:288,4\n46#1:292\n247#1:293,2\n*E\n"})
public final class InMemoryMetricsAggregator
implements MetricsAggregator {
    @NotNull
    private final Counters counter;
    @NotNull
    private final MetricsUtils metricsUtil;

    public InMemoryMetricsAggregator(@NotNull Counters counter) {
        Intrinsics.checkNotNullParameter((Object)counter, (String)"counter");
        this.counter = counter;
        this.metricsUtil = new MetricsUtils(this.counter);
    }

    @Nullable
    public Object removeEvents(@Nullable String pixelID, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object fetchCountsByPixelsAndCategories(@NotNull Set<String> pixelIDs, @NotNull Set<String> categories, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super Map<String, ? extends Map<String, EventCounter>>> $completion) {
        Map<String, Map<String, Long>> eventMap = this.metricsUtil.fetchDataCountsPerPixelPerCategory(CollectionsKt.toList((Iterable)pixelIDs), CollectionsKt.toList((Iterable)categories), timeWindowMins, queryTimestamp);
        Iterable $this$associateWith$iv = pixelIDs;
        boolean $i$f$associateWith = false;
        LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
        Iterable $this$associateWithTo$iv$iv = $this$associateWith$iv;
        boolean $i$f$associateWithTo = false;
        for (Object element$iv$iv : $this$associateWithTo$iv$iv) {
            String string = (String)element$iv$iv;
            Object t = element$iv$iv;
            Map map = result$iv;
            boolean bl = false;
            Iterable $this$associateWith$iv2 = categories;
            boolean $i$f$associateWith2 = false;
            LinkedHashMap result$iv2 = new LinkedHashMap(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv2, (int)10)), (int)16));
            Iterable $this$associateWithTo$iv$iv2 = $this$associateWith$iv2;
            boolean $i$f$associateWithTo2 = false;
            for (Object element$iv$iv2 : $this$associateWithTo$iv$iv2) {
                void category;
                void pixelID;
                String string2 = (String)element$iv$iv2;
                Object t2 = element$iv$iv2;
                Map map2 = result$iv2;
                boolean bl2 = false;
                EventCounter eventCounter = new EventCounter(((Number)eventMap.getOrDefault(pixelID, MapsKt.emptyMap()).getOrDefault(category, Boxing.boxLong((long)0L))).longValue(), 0L, 2, null);
                map2.put(t2, eventCounter);
            }
            Map map3 = result$iv2;
            map.put(t, map3);
        }
        return result$iv;
    }

    @Nullable
    public Object fetchDataUsage(int timeWindowMins, long queryTimestamp, @NotNull Set<String> categories, @NotNull Continuation<? super MetricsResponse> $completion) {
        return new MetricsResponse(new RangeVectorResponse(new RangeVectorResponse.Data(CollectionsKt.emptyList(), "vector"), "success"));
    }

    @Nullable
    public Object fetchRawLatestTimestampDataExternal(long queryTimestamp, @NotNull Continuation<? super MetricsResponse> $completion) {
        return new MetricsResponse(new RangeVectorResponse(new RangeVectorResponse.Data(CollectionsKt.emptyList(), "vector"), "success"));
    }

    @Nullable
    public Object fetchEventMetrics(@NotNull List<String> pixelIDs, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super EventMetricsSnapshot> $completion) {
        return this.metricsUtil.fetchEventMetricsPlaceholder(pixelIDs);
    }

    @Nullable
    public Object fetchEventMetricsForUI(@NotNull List<String> tenantIDs, @NotNull List<String> pixelIDs, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super EventMetricsSnapshot> $completion) {
        return this.fetchEventMetrics(pixelIDs, timeWindowMins, queryTimestamp, $completion);
    }

    @Nullable
    public Object fetchEventMetricsPlaceholder(@NotNull List<String> pixelIDs, @NotNull Continuation<? super EventMetricsSnapshot> $completion) {
        return this.metricsUtil.fetchEventMetricsPlaceholder(pixelIDs);
    }

    @Nullable
    public Object fetchDataSetUsage(@NotNull MetricsResponse data, @NotNull MetricsResponse timeStampData, @NotNull List<String> pixelIDs, @NotNull Continuation<? super DataSetUsageSnapshot> $completion) {
        Map<String, Map<String, EventCounter>> breakdownByCategory = this.metricsUtil.fetchBreakDownDataByCategory(pixelIDs);
        EventCounter eventsReceived = this.metricsUtil.getEventCounterFromBreakDownForKey(breakdownByCategory, "received");
        EventCounter eventsSent = this.metricsUtil.getEventCounterFromBreakDownForKey(breakdownByCategory, "sent");
        EventCounter capiPublishError = this.metricsUtil.getEventCounterFromBreakDownForKey(breakdownByCategory, "capi_response_error");
        return new DataSetUsageSnapshot(eventsReceived, eventsSent, capiPublishError);
    }

    @Nullable
    public Object fetchDataDestUsage(@NotNull MetricsResponse data, @NotNull MetricsResponse timeStampData, @NotNull List<String> dataDestIDs, @NotNull Continuation<? super PipelineUsageData.DataDestUsageData> $completion) {
        Map<String, Map<String, EventCounter>> breakdownByCategory = this.metricsUtil.fetchBreakDownDataByCategory(dataDestIDs);
        return new PipelineUsageData.DataDestUsageData(this.metricsUtil.getEventCounterFromBreakDownForKey(breakdownByCategory, "sent"));
    }

    @Nullable
    public Object fetchDataSourceUsage(@NotNull MetricsResponse data, @NotNull MetricsResponse timeStampData, @NotNull List<String> dataSourceIDs, @NotNull Continuation<? super PipelineUsageData.DataSourceUsageData> $completion) {
        Map<String, Map<String, EventCounter>> breakdownByCategory = this.metricsUtil.fetchBreakDownDataByCategory(dataSourceIDs);
        return new PipelineUsageData.DataSourceUsageData(this.metricsUtil.getEventCounterFromBreakDownForKey(breakdownByCategory, "received"));
    }

    @Nullable
    public Object fetchTelemetryEventSnapshot(@NotNull MetricsResponse data, @NotNull MetricsResponse timeStampData, @NotNull List<String> pixelIDs, @NotNull Continuation<? super TelemetryEventSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TelemetryEventSnapshot>, Object>(this, pixelIDs, null){
            int label;
            final /* synthetic */ InMemoryMetricsAggregator this$0;
            final /* synthetic */ List<String> $pixelIDs;
            {
                this.this$0 = $receiver;
                this.$pixelIDs = $pixelIDs;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        Map<String, Map<String, EventCounter>> breakdownByCategory = InMemoryMetricsAggregator.access$getMetricsUtil$p(this.this$0).fetchBreakDownDataByCategory(this.$pixelIDs);
                        EventCounter eventsReceived = InMemoryMetricsAggregator.access$getMetricsUtil$p(this.this$0).getEventCounterFromBreakDownForKey(breakdownByCategory, "received");
                        EventCounter eventsSent = InMemoryMetricsAggregator.access$getMetricsUtil$p(this.this$0).getEventCounterFromBreakDownForKey(breakdownByCategory, "sent");
                        return new TelemetryEventSnapshot(eventsReceived, eventsSent, null, null, null, null, null, MapsKt.emptyMap(), null, null, null, null, 3964, null);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super TelemetryEventSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchTelemetryEventCountSnapshot(@NotNull List<String> categories, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super TelemetryEventCountSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TelemetryEventCountSnapshot>, Object>(null){
            int label;

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        return new TelemetryEventCountSnapshot(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super TelemetryEventCountSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchTelemetryDomainSnapshot(@NotNull Set<String> pixelIDs, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super TelemetryDomainSnapshot> $completion) {
        List pixelIDList = CollectionsKt.toList((Iterable)pixelIDs);
        EventMetricsSnapshot domainsBreakdown = this.metricsUtil.fetchEventMetricsPlaceholder(pixelIDList);
        Map receivedDomainsBreakdown = domainsBreakdown.getDomainsReceivedBreakdown();
        Map sentDomainsBreakdown = domainsBreakdown.getDomainsSentBreakdown();
        return new TelemetryDomainSnapshot(receivedDomainsBreakdown, sentDomainsBreakdown);
    }

    @Nullable
    public Object fetchTelemetryPublishErrorCodeSnapshot(@NotNull List<String> categories, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super TelemetryPublishErrorCodeSnapshot> $completion) {
        return new TelemetryPublishErrorCodeSnapshot(null, 1, null);
    }

    @Nullable
    public Object fetchTelemetrySourceAndDestinationSnapshot(@NotNull Map<String, ? extends List<String>> sourcesList, @NotNull Map<String, ? extends List<String>> destinationList, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super TelemetryAhpSourceAndDestinationSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TelemetryAhpSourceAndDestinationSnapshot>, Object>(null){
            int label;

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        return new TelemetryAhpSourceAndDestinationSnapshot(0L, 0L, 0L, 0L, 0L, 0L, 0L, false, 255, null);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super TelemetryAhpSourceAndDestinationSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchTelemetryEventBreakdownSnapshot(@NotNull List<String> categories, @NotNull List<String> events, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super TelemetryEventBreakdownSnapshot> $completion) {
        return CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TelemetryEventBreakdownSnapshot>, Object>(null){
            int label;

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        return new TelemetryEventBreakdownSnapshot(null, null, 3, null);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super TelemetryEventBreakdownSnapshot> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    @Nullable
    public Object fetchEndpointMetrics(int timeWindowMins, @Nullable String type, @NotNull Continuation<? super EndpointMetricsSnapshot> $completion) {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"capi_endpoint", (Object)new EventCounter(0L, 0L, 3, null)), TuplesKt.to((Object)"events_endpoint", (Object)new EventCounter(0L, 0L, 3, null)), TuplesKt.to((Object)"img_endpoint", (Object)new EventCounter(0L, 0L, 3, null)), TuplesKt.to((Object)"capi_endpoint_batch_upload", (Object)new EventCounter(0L, 0L, 3, null)), TuplesKt.to((Object)"browser_sdk_endpoint", (Object)new EventCounter(0L, 0L, 3, null))};
        Map endpointHitMap = MapsKt.mapOf((Pair[])pairArray);
        return new EndpointMetricsSnapshot(endpointHitMap);
    }

    @Nullable
    public Object fetchHeadlessAPIMetrics(int timeWindowMins, @NotNull Continuation<? super HeadlessAPISnapshot> $completion) {
        Map headlessAPIMap = MapsKt.emptyMap();
        return new HeadlessAPISnapshot(headlessAPIMap);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object fetchEventMetricsPerPixel(@NotNull List<String> var1_1, int var2_2, long var3_3, @NotNull Continuation<? super Map<String, EventMetricsSnapshot>> $completion) {
        if (!($completion instanceof fetchEventMetricsPerPixel.1)) ** GOTO lbl-1000
        var17_5 = $completion;
        if ((var17_5.label & -2147483648) != 0) {
            var17_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int I$0;
                long J$0;
                /* synthetic */ Object result;
                final /* synthetic */ InMemoryMetricsAggregator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchEventMetricsPerPixel(null, 0, 0L, (Continuation<? super Map<String, EventMetricsSnapshot>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                eventMetricsPerPixel = new LinkedHashMap<K, V>();
                $this$forEach$iv = (Iterable)pixelIDs;
                $i$f$forEach = false;
                var9_11 = $this$forEach$iv.iterator();
lbl16:
                // 2 sources

                while (var9_11.hasNext()) {
                    element$iv = var9_11.next();
                    it = (String)element$iv;
                    $i$a$-forEach-InMemoryMetricsAggregator$fetchEventMetricsPerPixel$2 = false;
                    var13_15 = it;
                    var14_16 = eventMetricsPerPixel;
                    $continuation.L$0 = this;
                    $continuation.L$1 = eventMetricsPerPixel;
                    $continuation.L$2 = var9_11;
                    $continuation.L$3 = var13_15;
                    $continuation.L$4 = var14_16;
                    $continuation.I$0 = timeWindowMins;
                    $continuation.J$0 = queryTimestamp;
                    $continuation.label = 1;
                    v0 = this.fetchEventMetrics(CollectionsKt.listOf((Object)it), timeWindowMins, queryTimestamp, (Continuation<? super EventMetricsSnapshot>)$continuation);
                    if (v0 == var18_7) {
                        return var18_7;
                    }
                    ** GOTO lbl47
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-InMemoryMetricsAggregator$fetchEventMetricsPerPixel$2 = false;
                queryTimestamp = $continuation.J$0;
                timeWindowMins = $continuation.I$0;
                var14_16 = (Map)$continuation.L$4;
                var13_15 = (String)$continuation.L$3;
                var9_11 = (Iterator)$continuation.L$2;
                eventMetricsPerPixel = (Map)$continuation.L$1;
                this = (InMemoryMetricsAggregator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl47:
                // 2 sources

                var15_17 = v0;
                var14_16.put(var13_15, var15_17);
                ** GOTO lbl16
            }
        }
        return eventMetricsPerPixel;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object fetchEventDataFromKey(@NotNull String id, @NotNull String key, int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super EventDataSnapshot> $completion) {
        Map<String, Map<String, EventCounter>> breakDownData = this.metricsUtil.fetchBreakDownDataByCategory(CollectionsKt.listOf((Object)id));
        EventCounter eventCounter = this.metricsUtil.getEventCounterFromBreakDownForKey(breakDownData, key);
        Map map = breakDownData.get(key);
        if (map == null) {
            map = MapsKt.emptyMap();
        }
        return new EventDataSnapshot(eventCounter, map);
    }

    @Nullable
    public Object fetchCloudbridgeMetrics(int timeWindowMins, long queryTimestamp, @NotNull Continuation<? super Map<String, String>> $completion) {
        return MapsKt.emptyMap();
    }

    @NotNull
    public EventCounter fetchEventCount(@NotNull RangeVectorResponse data, @NotNull Set<String> categories, @NotNull Set<String> pixelIDs, @Nullable RangeVectorResponse timestamps) {
        Intrinsics.checkNotNullParameter((Object)data, (String)"data");
        Intrinsics.checkNotNullParameter(categories, (String)"categories");
        Intrinsics.checkNotNullParameter(pixelIDs, (String)"pixelIDs");
        return this.metricsUtil.fetchEventCount(data, categories, pixelIDs, timestamps);
    }

    public static final /* synthetic */ MetricsUtils access$getMetricsUtil$p(InMemoryMetricsAggregator $this) {
        return $this.metricsUtil;
    }
}

