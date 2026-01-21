/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.meters.MeterOptionsProvider
 *  io.micrometer.core.instrument.MeterRegistry
 *  io.micrometer.core.instrument.simple.SimpleMeterRegistry
 *  io.vertx.micrometer.MicrometerMetricsOptions
 *  io.vertx.micrometer.backends.BackendRegistries
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.meters.simple;

import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.meters.MeterOptionsProvider;
import com.facebook.business.cloudbridge.meters.MeterUtils;
import com.facebook.business.cloudbridge.meters.simple.SimpleMetricsOptions;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import io.vertx.micrometer.MicrometerMetricsOptions;
import io.vertx.micrometer.backends.BackendRegistries;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/meters/simple/SimpleMetricsOptions;", "Lcom/facebook/business/cloudbridge/meters/MeterOptionsProvider;", "()V", "logger", "Lmu/KLogger;", "getMeterMetricsOptions", "Lio/vertx/micrometer/MicrometerMetricsOptions;", "meterConfig", "Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
public final class SimpleMetricsOptions
implements MeterOptionsProvider {
    @NotNull
    private final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    @Inject
    public SimpleMetricsOptions() {
    }

    @NotNull
    public MicrometerMetricsOptions getMeterMetricsOptions(@NotNull MeterConfig meterConfig) {
        Intrinsics.checkNotNullParameter((Object)meterConfig, (String)"meterConfig");
        MicrometerMetricsOptions metricsOptions = MeterUtils.INSTANCE.getDefaultMetricsOptions();
        this.logger.info((Function0)getMeterMetricsOptions.1.INSTANCE);
        SimpleMeterRegistry registry2 = new SimpleMeterRegistry();
        BackendRegistries.setupBackend((MicrometerMetricsOptions)metricsOptions, (MeterRegistry)((MeterRegistry)registry2));
        return metricsOptions;
    }
}

