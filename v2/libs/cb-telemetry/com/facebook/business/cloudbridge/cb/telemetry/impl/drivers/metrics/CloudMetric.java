/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics.MetricDimension;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.metrics.Platform;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/CloudMetric;", "", "dimension", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/MetricDimension;", "identity", "", "supportedPlatforms", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/metrics/Platform;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public interface CloudMetric {
    @NotNull
    public String identity();

    @NotNull
    public Set<Platform> supportedPlatforms();

    @NotNull
    public MetricDimension dimension();
}

