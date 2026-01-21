/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metricsAggregators.prometheus.queries;

import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ:\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u000fJ:\u0010\u0010\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ:\u0010\u0011\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ:\u0010\u0013\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJH\u0010\u0015\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0016J:\u0010\u0017\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ\"\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u001bJ0\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u001e2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u001bJ\u0018\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u001b\u00a8\u0006$"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/queries/PrometheusQueries;", "", "fetchCloudbridgeMetrics", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "timeWindow", "", "queryTime", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchCountsByPixelsAndCategories", "categories", "", "pixelIDs", "(Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDataUsage", "(Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDomainDataByPixelsAndCategories", "fetchEventCountByCategories", "sources", "fetchEventCountByCategoriesAndType", "events", "fetchEventCountByCategoriesPixelAndType", "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchEventDataByPixelsAndCategories", "fetchHeadlessAPIByRegex", "", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchIngressHitByRegex", "targets", "", "([Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRawLatestTimestampData", "removeEvents", "", "pixelID", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
public interface PrometheusQueries {
    @Nullable
    public Object fetchCountsByPixelsAndCategories(@NotNull Set<String> var1, @NotNull Set<String> var2, @NotNull String var3, @NotNull String var4, @NotNull Continuation<? super RangeVectorResponse> var5);

    @Nullable
    public Object fetchDataUsage(@NotNull Set<String> var1, @NotNull String var2, @NotNull String var3, @NotNull Continuation<? super RangeVectorResponse> var4);

    @Nullable
    public Object fetchRawLatestTimestampData(@NotNull String var1, @NotNull Continuation<? super RangeVectorResponse> var2);

    @Nullable
    public Object fetchIngressHitByRegex(@NotNull String[] var1, @NotNull String var2, @NotNull Continuation<? super Map<String, EventCounter>> var3);

    @Nullable
    public Object fetchHeadlessAPIByRegex(@NotNull String var1, @NotNull Continuation<? super Map<String, EventCounter>> var2);

    @Nullable
    public Object fetchEventDataByPixelsAndCategories(@NotNull Set<String> var1, @NotNull Set<String> var2, @NotNull String var3, @NotNull String var4, @NotNull Continuation<? super RangeVectorResponse> var5);

    @Nullable
    public Object fetchDomainDataByPixelsAndCategories(@NotNull Set<String> var1, @NotNull Set<String> var2, @NotNull String var3, @NotNull String var4, @NotNull Continuation<? super RangeVectorResponse> var5);

    @Nullable
    public Object fetchEventCountByCategories(@NotNull Set<String> var1, @NotNull Set<String> var2, @NotNull String var3, @NotNull String var4, @NotNull Continuation<? super RangeVectorResponse> var5);

    @Nullable
    public Object fetchEventCountByCategoriesAndType(@NotNull Set<String> var1, @NotNull Set<String> var2, @NotNull String var3, @NotNull String var4, @NotNull Continuation<? super RangeVectorResponse> var5);

    @Nullable
    public Object fetchEventCountByCategoriesPixelAndType(@NotNull Set<String> var1, @NotNull Set<String> var2, @NotNull Set<String> var3, @NotNull String var4, @NotNull String var5, @NotNull Continuation<? super RangeVectorResponse> var6);

    @Nullable
    public Object fetchCloudbridgeMetrics(@NotNull String var1, long var2, @NotNull Continuation<? super RangeVectorResponse> var4);

    @Nullable
    public Object removeEvents(@Nullable String var1, @NotNull Continuation<? super Unit> var2);
}

