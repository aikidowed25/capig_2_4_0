/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Meter$Id
 *  io.micrometer.core.instrument.distribution.DistributionStatisticConfig
 *  io.micrometer.core.instrument.internal.CumulativeHistogramLongTaskTimer
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.otlp;

import com.facebook.business.cloudbridge.metrics.otlp.StartTimeAwareMeter;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.distribution.DistributionStatisticConfig;
import io.micrometer.core.instrument.internal.CumulativeHistogramLongTaskTimer;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\b\u0010\u000e\u001a\u00020\rH\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/metrics/otlp/OtlpLongTaskTimer;", "Lio/micrometer/core/instrument/internal/CumulativeHistogramLongTaskTimer;", "Lcom/facebook/business/cloudbridge/metrics/otlp/StartTimeAwareMeter;", "id", "Lio/micrometer/core/instrument/Meter$Id;", "clock", "Lio/micrometer/core/instrument/Clock;", "baseTimeUnit", "Ljava/util/concurrent/TimeUnit;", "distributionStatisticConfig", "Lio/micrometer/core/instrument/distribution/DistributionStatisticConfig;", "(Lio/micrometer/core/instrument/Meter$Id;Lio/micrometer/core/instrument/Clock;Ljava/util/concurrent/TimeUnit;Lio/micrometer/core/instrument/distribution/DistributionStatisticConfig;)V", "startTimeNanos", "", "getStartTimeNanos", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public final class OtlpLongTaskTimer
extends CumulativeHistogramLongTaskTimer
implements StartTimeAwareMeter {
    private final long startTimeNanos;

    public OtlpLongTaskTimer(@NotNull Meter.Id id, @NotNull Clock clock, @NotNull TimeUnit baseTimeUnit, @NotNull DistributionStatisticConfig distributionStatisticConfig) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        Intrinsics.checkNotNullParameter((Object)((Object)baseTimeUnit), (String)"baseTimeUnit");
        Intrinsics.checkNotNullParameter((Object)distributionStatisticConfig, (String)"distributionStatisticConfig");
        super(id, clock, baseTimeUnit, distributionStatisticConfig);
        this.startTimeNanos = TimeUnit.MILLISECONDS.toNanos(clock.wallTime());
    }

    @Override
    public long getStartTimeNanos() {
        return this.startTimeNanos;
    }
}

