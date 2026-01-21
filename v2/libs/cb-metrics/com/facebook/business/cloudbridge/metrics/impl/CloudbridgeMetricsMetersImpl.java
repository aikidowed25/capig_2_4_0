/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsMeters
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Counter
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsMeters;
import com.facebook.business.cloudbridge.metrics.impl.CachingCloudbridgeMetricsMeters;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricInfo;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Counter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsMetersImpl;", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsMeters;", "metricInfo", "Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricInfo;", "cache", "Lcom/facebook/business/cloudbridge/metrics/impl/CachingCloudbridgeMetricsMeters;", "(Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricInfo;Lcom/facebook/business/cloudbridge/metrics/impl/CachingCloudbridgeMetricsMeters;)V", "clock", "Lio/micrometer/core/instrument/Clock;", "errorCounter", "Lio/micrometer/core/instrument/Counter;", "timer", "Lcom/facebook/business/capig/extension/service/meters/MetersTimer;", "usageCounter", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
public final class CloudbridgeMetricsMetersImpl
implements CloudbridgeMetricsMeters {
    @NotNull
    private final CloudbridgeMetricInfo metricInfo;
    @NotNull
    private final CachingCloudbridgeMetricsMeters cache;

    public CloudbridgeMetricsMetersImpl(@NotNull CloudbridgeMetricInfo metricInfo, @NotNull CachingCloudbridgeMetricsMeters cache) {
        Intrinsics.checkNotNullParameter((Object)metricInfo, (String)"metricInfo");
        Intrinsics.checkNotNullParameter((Object)cache, (String)"cache");
        this.metricInfo = metricInfo;
        this.cache = cache;
    }

    @NotNull
    public MetersTimer timer() {
        return this.cache.timer("timer", this.metricInfo);
    }

    @NotNull
    public Clock clock() {
        return this.cache.clock();
    }

    @NotNull
    public Counter errorCounter() {
        return this.cache.counter("error", this.metricInfo);
    }

    @NotNull
    public Counter usageCounter() {
        return this.cache.counter("used", this.metricInfo);
    }
}

