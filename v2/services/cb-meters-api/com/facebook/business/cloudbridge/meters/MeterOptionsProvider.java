/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  io.vertx.micrometer.MicrometerMetricsOptions
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.meters;

import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import io.vertx.micrometer.MicrometerMetricsOptions;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/meters/MeterOptionsProvider;", "", "getMeterMetricsOptions", "Lio/vertx/micrometer/MicrometerMetricsOptions;", "meterConfig", "Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;", "signals.cloudbridge.v2.services.cb-meters-api.jar-java17"})
public interface MeterOptionsProvider {
    @NotNull
    public MicrometerMetricsOptions getMeterMetricsOptions(@NotNull MeterConfig var1);
}

