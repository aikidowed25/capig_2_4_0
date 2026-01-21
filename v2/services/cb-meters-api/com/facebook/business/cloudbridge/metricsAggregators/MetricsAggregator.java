/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators;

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
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00ae\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\tJV\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00030\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\u000fJ,\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u00a6@\u00a2\u0006\u0002\u0010\u0017J,\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u00a6@\u00a2\u0006\u0002\u0010\u0017J,\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u00a6@\u00a2\u0006\u0002\u0010\u0017J.\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u00a6@\u00a2\u0006\u0002\u0010\u001eJ\"\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0004H\u00a6@\u00a2\u0006\u0002\u0010\"J8\u0010#\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020$2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$H&J2\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010*J0\u0010+\u001a\u00020,2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010-J>\u0010.\u001a\u00020,2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u00100J<\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020,0\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010-J\u001c\u00102\u001a\u00020,2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u00a6@\u00a2\u0006\u0002\u00103J\u0018\u00104\u001a\u0002052\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u00106J\u0016\u00107\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u00108J,\u00109\u001a\u00020:2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010;J:\u0010<\u001a\u00020=2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u00100J,\u0010?\u001a\u00020@2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010-J,\u0010A\u001a\u00020B2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u00a6@\u00a2\u0006\u0002\u0010\u0017J,\u0010C\u001a\u00020D2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010-JR\u0010E\u001a\u00020F2\u0018\u0010G\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00160\u00032\u0018\u0010H\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00160\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010IJ\u001a\u0010J\u001a\u00020K2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u0004H\u00a6@\u00a2\u0006\u0002\u0010M\u00a8\u0006N"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "", "fetchCloudbridgeMetrics", "", "", "timeWindowMins", "", "queryTimestamp", "", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCountsByPixelsAndCategories", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "pixelIDs", "", "categories", "(Ljava/util/Set;Ljava/util/Set;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDataDestUsage", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/PipelineUsageData$DataDestUsageData;", "data", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/MetricsResponse;", "timeStampData", "dataDestIDs", "", "(Lcom/facebook/business/cloudbridge/metricsAggregators/data/MetricsResponse;Lcom/facebook/business/cloudbridge/metricsAggregators/data/MetricsResponse;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDataSetUsage", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/DataSetUsageSnapshot;", "fetchDataSourceUsage", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/PipelineUsageData$DataSourceUsageData;", "dataSourceIDs", "fetchDataUsage", "(IJLjava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEndpointMetrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EndpointMetricsSnapshot;", "type", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventCount", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "timestamps", "fetchEventDataFromKey", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventDataSnapshot;", "id", "key", "(Ljava/lang/String;Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventMetrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSnapshot;", "(Ljava/util/List;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventMetricsForUI", "tenantIDs", "(Ljava/util/List;Ljava/util/List;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventMetricsPerPixel", "fetchEventMetricsPlaceholder", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchHeadlessAPIMetrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/HeadlessAPISnapshot;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRawLatestTimestampDataExternal", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchTelemetryDomainSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryDomainSnapshot;", "(Ljava/util/Set;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchTelemetryEventBreakdownSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventBreakdownSnapshot;", "events", "fetchTelemetryEventCountSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventCountSnapshot;", "fetchTelemetryEventSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryEventSnapshot;", "fetchTelemetryPublishErrorCodeSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryPublishErrorCodeSnapshot;", "fetchTelemetrySourceAndDestinationSnapshot", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/TelemetryAhpSourceAndDestinationSnapshot;", "sourcesList", "destinationList", "(Ljava/util/Map;Ljava/util/Map;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeEvents", "", "pixelID", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public interface MetricsAggregator {
    @Nullable
    public Object removeEvents(@Nullable String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object fetchCountsByPixelsAndCategories(@NotNull Set<String> var1, @NotNull Set<String> var2, int var3, long var4, @NotNull Continuation<? super Map<String, ? extends Map<String, EventCounter>>> var6);

    @Nullable
    public Object fetchDataUsage(int var1, long var2, @NotNull Set<String> var4, @NotNull Continuation<? super MetricsResponse> var5);

    @Nullable
    public Object fetchTelemetryDomainSnapshot(@NotNull Set<String> var1, int var2, long var3, @NotNull Continuation<? super TelemetryDomainSnapshot> var5);

    @Nullable
    public Object fetchRawLatestTimestampDataExternal(long var1, @NotNull Continuation<? super MetricsResponse> var3);

    @Nullable
    public Object fetchEventMetrics(@NotNull List<String> var1, int var2, long var3, @NotNull Continuation<? super EventMetricsSnapshot> var5);

    @Nullable
    public Object fetchEventMetricsForUI(@NotNull List<String> var1, @NotNull List<String> var2, int var3, long var4, @NotNull Continuation<? super EventMetricsSnapshot> var6);

    @Nullable
    public Object fetchEventMetricsPlaceholder(@NotNull List<String> var1, @NotNull Continuation<? super EventMetricsSnapshot> var2);

    @Nullable
    public Object fetchDataSetUsage(@NotNull MetricsResponse var1, @NotNull MetricsResponse var2, @NotNull List<String> var3, @NotNull Continuation<? super DataSetUsageSnapshot> var4);

    @Nullable
    public Object fetchDataDestUsage(@NotNull MetricsResponse var1, @NotNull MetricsResponse var2, @NotNull List<String> var3, @NotNull Continuation<? super PipelineUsageData.DataDestUsageData> var4);

    @Nullable
    public Object fetchDataSourceUsage(@NotNull MetricsResponse var1, @NotNull MetricsResponse var2, @NotNull List<String> var3, @NotNull Continuation<? super PipelineUsageData.DataSourceUsageData> var4);

    @Nullable
    public Object fetchTelemetryEventSnapshot(@NotNull MetricsResponse var1, @NotNull MetricsResponse var2, @NotNull List<String> var3, @NotNull Continuation<? super TelemetryEventSnapshot> var4);

    @Nullable
    public Object fetchTelemetryEventCountSnapshot(@NotNull List<String> var1, int var2, long var3, @NotNull Continuation<? super TelemetryEventCountSnapshot> var5);

    @Nullable
    public Object fetchTelemetryEventBreakdownSnapshot(@NotNull List<String> var1, @NotNull List<String> var2, int var3, long var4, @NotNull Continuation<? super TelemetryEventBreakdownSnapshot> var6);

    @Nullable
    public Object fetchTelemetryPublishErrorCodeSnapshot(@NotNull List<String> var1, int var2, long var3, @NotNull Continuation<? super TelemetryPublishErrorCodeSnapshot> var5);

    @Nullable
    public Object fetchTelemetrySourceAndDestinationSnapshot(@NotNull Map<String, ? extends List<String>> var1, @NotNull Map<String, ? extends List<String>> var2, int var3, long var4, @NotNull Continuation<? super TelemetryAhpSourceAndDestinationSnapshot> var6);

    @Nullable
    public Object fetchEndpointMetrics(int var1, @Nullable String var2, @NotNull Continuation<? super EndpointMetricsSnapshot> var3);

    @Nullable
    public Object fetchHeadlessAPIMetrics(int var1, @NotNull Continuation<? super HeadlessAPISnapshot> var2);

    @Nullable
    public Object fetchEventMetricsPerPixel(@NotNull List<String> var1, int var2, long var3, @NotNull Continuation<? super Map<String, EventMetricsSnapshot>> var5);

    @Nullable
    public Object fetchEventDataFromKey(@NotNull String var1, @NotNull String var2, int var3, long var4, @NotNull Continuation<? super EventDataSnapshot> var6);

    @Nullable
    public Object fetchCloudbridgeMetrics(int var1, long var2, @NotNull Continuation<? super Map<String, String>> var4);

    @NotNull
    public EventCounter fetchEventCount(@NotNull RangeVectorResponse var1, @NotNull Set<String> var2, @NotNull Set<String> var3, @Nullable RangeVectorResponse var4);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object removeEvents$default(MetricsAggregator metricsAggregator, String string, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeEvents");
            }
            if ((n & 1) != 0) {
                string = null;
            }
            return metricsAggregator.removeEvents(string, (Continuation<? super Unit>)continuation);
        }

        public static /* synthetic */ Object fetchCountsByPixelsAndCategories$default(MetricsAggregator metricsAggregator, Set set, Set set2, int n, long l, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchCountsByPixelsAndCategories");
            }
            if ((n2 & 4) != 0) {
                n = 1440;
            }
            if ((n2 & 8) != 0) {
                l = Instant.now().getEpochSecond();
            }
            return metricsAggregator.fetchCountsByPixelsAndCategories(set, set2, n, l, (Continuation<? super Map<String, ? extends Map<String, EventCounter>>>)continuation);
        }

        public static /* synthetic */ Object fetchDataUsage$default(MetricsAggregator metricsAggregator, int n, long l, Set set, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchDataUsage");
            }
            if ((n2 & 4) != 0) {
                Object[] objectArray = new String[]{"received", "sent", "capi_response_error"};
                set = SetsKt.setOf((Object[])objectArray);
            }
            return metricsAggregator.fetchDataUsage(n, l, set, (Continuation<? super MetricsResponse>)continuation);
        }

        public static /* synthetic */ Object fetchEventMetrics$default(MetricsAggregator metricsAggregator, List list, int n, long l, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchEventMetrics");
            }
            if ((n2 & 2) != 0) {
                n = 1440;
            }
            if ((n2 & 4) != 0) {
                l = Instant.now().getEpochSecond();
            }
            return metricsAggregator.fetchEventMetrics(list, n, l, (Continuation<? super EventMetricsSnapshot>)continuation);
        }

        public static /* synthetic */ Object fetchEventMetricsForUI$default(MetricsAggregator metricsAggregator, List list, List list2, int n, long l, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchEventMetricsForUI");
            }
            if ((n2 & 4) != 0) {
                n = 1440;
            }
            if ((n2 & 8) != 0) {
                l = Instant.now().getEpochSecond();
            }
            return metricsAggregator.fetchEventMetricsForUI(list, list2, n, l, (Continuation<? super EventMetricsSnapshot>)continuation);
        }

        public static /* synthetic */ Object fetchEndpointMetrics$default(MetricsAggregator metricsAggregator, int n, String string, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchEndpointMetrics");
            }
            if ((n2 & 1) != 0) {
                n = 1440;
            }
            return metricsAggregator.fetchEndpointMetrics(n, string, (Continuation<? super EndpointMetricsSnapshot>)continuation);
        }

        public static /* synthetic */ Object fetchHeadlessAPIMetrics$default(MetricsAggregator metricsAggregator, int n, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchHeadlessAPIMetrics");
            }
            if ((n2 & 1) != 0) {
                n = 1440;
            }
            return metricsAggregator.fetchHeadlessAPIMetrics(n, (Continuation<? super HeadlessAPISnapshot>)continuation);
        }

        public static /* synthetic */ Object fetchEventMetricsPerPixel$default(MetricsAggregator metricsAggregator, List list, int n, long l, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchEventMetricsPerPixel");
            }
            if ((n2 & 2) != 0) {
                n = 1440;
            }
            if ((n2 & 4) != 0) {
                l = Instant.now().getEpochSecond();
            }
            return metricsAggregator.fetchEventMetricsPerPixel(list, n, l, (Continuation<? super Map<String, EventMetricsSnapshot>>)continuation);
        }

        public static /* synthetic */ Object fetchEventDataFromKey$default(MetricsAggregator metricsAggregator, String string, String string2, int n, long l, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchEventDataFromKey");
            }
            if ((n2 & 4) != 0) {
                n = 1440;
            }
            if ((n2 & 8) != 0) {
                l = Instant.now().getEpochSecond();
            }
            return metricsAggregator.fetchEventDataFromKey(string, string2, n, l, (Continuation<? super EventDataSnapshot>)continuation);
        }

        public static /* synthetic */ Object fetchCloudbridgeMetrics$default(MetricsAggregator metricsAggregator, int n, long l, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchCloudbridgeMetrics");
            }
            if ((n2 & 1) != 0) {
                n = 15;
            }
            if ((n2 & 2) != 0) {
                l = Instant.now().getEpochSecond();
            }
            return metricsAggregator.fetchCloudbridgeMetrics(n, l, (Continuation<? super Map<String, String>>)continuation);
        }

        public static /* synthetic */ EventCounter fetchEventCount$default(MetricsAggregator metricsAggregator, RangeVectorResponse rangeVectorResponse, Set set, Set set2, RangeVectorResponse rangeVectorResponse2, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchEventCount");
            }
            if ((n & 8) != 0) {
                rangeVectorResponse2 = null;
            }
            return metricsAggregator.fetchEventCount(rangeVectorResponse, set, set2, rangeVectorResponse2);
        }
    }
}

