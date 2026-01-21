/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Counter
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Counter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0005H&\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsMeters;", "", "clock", "Lio/micrometer/core/instrument/Clock;", "errorCounter", "Lio/micrometer/core/instrument/Counter;", "timer", "Lcom/facebook/business/capig/extension/service/meters/MetersTimer;", "usageCounter", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
public interface CloudbridgeMetricsMeters {
    @NotNull
    public MetersTimer timer();

    @NotNull
    public Clock clock();

    @NotNull
    public Counter errorCounter();

    @NotNull
    public Counter usageCounter();
}

