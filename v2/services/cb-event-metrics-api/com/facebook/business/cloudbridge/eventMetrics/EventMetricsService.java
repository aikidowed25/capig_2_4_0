/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainMetricsConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventNameCounterMetricsConfig
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.eventMetrics;

import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainMetricsConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventNameCounterMetricsConfig;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0011\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\n\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0007J0\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000fH\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\tH\u00a6@\u00a2\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\u00020\f2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000fH\u00a6@\u00a2\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\u0013J\u001e\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0002\u0010 \u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsService;", "", "getEventCounterForDataId", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventNameCounterMetricsConfig;", "dataId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEventDomainForTenantId", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainMetricsConfig;", "tenantId", "saveAllEventMetrics", "", "domains", "eventCounters", "", "", "(Ljava/util/List;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEventDomainMetrics", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEventDomainMetricsForDataId", "domainMetrics", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainMetricsConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEventDomainMetricsFromList", "domainList", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEventMetricsCounterMetricsFromMap", "eventMetricsCounterMap", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveEventNameCounterMetrics", "saveEventNameCounterMetricsForDataId", "eventNameCounterMetrics", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventNameCounterMetricsConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.cb-event-metrics-api.jar-java17"})
public interface EventMetricsService {
    @Nullable
    public Object saveEventDomainMetrics(@NotNull Continuation<? super Unit> var1);

    @Nullable
    public Object saveEventDomainMetricsFromList(@NotNull List<String> var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object saveEventDomainMetricsForDataId(@NotNull String var1, @NotNull String var2, @NotNull DomainMetricsConfig var3, @NotNull Continuation<? super Unit> var4);

    @Nullable
    public Object getEventDomainForTenantId(@NotNull String var1, @NotNull Continuation<? super List<DomainMetricsConfig>> var2);

    @Nullable
    public Object saveEventNameCounterMetrics(@NotNull Continuation<? super Unit> var1);

    @Nullable
    public Object saveEventMetricsCounterMetricsFromMap(@NotNull Map<String, Integer> var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object saveAllEventMetrics(@NotNull List<String> var1, @NotNull Map<String, Integer> var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object saveEventNameCounterMetricsForDataId(@NotNull String var1, @NotNull EventNameCounterMetricsConfig var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object getEventCounterForDataId(@NotNull String var1, @NotNull Continuation<? super List<EventNameCounterMetricsConfig>> var2);
}

