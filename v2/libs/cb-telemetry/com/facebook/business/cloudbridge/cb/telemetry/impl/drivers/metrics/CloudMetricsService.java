/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics.CloudMetric;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics.MetricDatum;
import java.time.Duration;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/CloudMetricsService;", "", "getMetricData", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/MetricDatum;", "metric", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/CloudMetric;", "duration", "Ljava/time/Duration;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public interface CloudMetricsService {
    @NotNull
    public MetricDatum getMetricData(@NotNull CloudMetric var1, @NotNull Duration var2);
}

