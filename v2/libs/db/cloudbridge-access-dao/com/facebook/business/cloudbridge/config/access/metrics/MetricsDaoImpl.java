/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.MetricsConfigAccessPatterns
 *  com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainMetricsConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventNameCounterMetricsConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.metrics;

import com.facebook.business.cloudbridge.config.access.MetricsConfigAccessPatterns;
import com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainMetricsConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventNameCounterMetricsConfig;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\r\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\nJ&\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/config/access/metrics/MetricsDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/metrics/MetricsDbDao;", "metricsConfigAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/MetricsConfigAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/MetricsConfigAccessPatterns;)V", "getDomainMetricsForTenant", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainMetricsConfig;", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEventNameCounter", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventNameCounterMetricsConfig;", "dataId", "insertEventNameCounterMetrics", "", "epochSeconds", "", "eventNameCounterConfig", "(Ljava/lang/String;JLcom/facebook/business/cloudbridge/storage/config/dataobjects/EventNameCounterMetricsConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDomainMetrics", "domainConfig", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DomainMetricsConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class MetricsDaoImpl
implements MetricsDbDao {
    @NotNull
    private final MetricsConfigAccessPatterns metricsConfigAccessPatterns;

    @Inject
    public MetricsDaoImpl(@NotNull MetricsConfigAccessPatterns metricsConfigAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)metricsConfigAccessPatterns, (String)"metricsConfigAccessPatterns");
        this.metricsConfigAccessPatterns = metricsConfigAccessPatterns;
    }

    @Nullable
    public Object getDomainMetricsForTenant(@NotNull String tenantId, @NotNull Continuation<? super List<DomainMetricsConfig>> $completion) {
        return this.metricsConfigAccessPatterns.getDomainMetricsByTenantId(tenantId, false);
    }

    @Nullable
    public Object getEventNameCounter(@NotNull String dataId, @NotNull Continuation<? super List<EventNameCounterMetricsConfig>> $completion) {
        return this.metricsConfigAccessPatterns.getEventNameCounterMetrics(dataId, false);
    }

    @Nullable
    public Object updateDomainMetrics(@NotNull String dataId, @NotNull String tenantId, @NotNull DomainMetricsConfig domainConfig, @NotNull Continuation<? super Unit> $completion) {
        this.metricsConfigAccessPatterns.putDomainMetrics(dataId, tenantId, domainConfig);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object insertEventNameCounterMetrics(@NotNull String dataId, long epochSeconds, @NotNull EventNameCounterMetricsConfig eventNameCounterConfig, @NotNull Continuation<? super Unit> $completion) {
        this.metricsConfigAccessPatterns.putEventNameCounterMetrics(dataId, epochSeconds, eventNameCounterConfig);
        return Unit.INSTANCE;
    }
}

