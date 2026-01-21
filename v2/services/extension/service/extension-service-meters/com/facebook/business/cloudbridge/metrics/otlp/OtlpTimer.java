/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Meter$Id
 *  io.micrometer.core.instrument.cumulative.CumulativeTimer
 *  io.micrometer.core.instrument.distribution.CountAtBucket
 *  io.micrometer.core.instrument.distribution.DistributionStatisticConfig
 *  io.micrometer.core.instrument.distribution.Histogram
 *  io.micrometer.core.instrument.distribution.HistogramSnapshot
 *  io.micrometer.core.instrument.distribution.TimeWindowFixedBoundaryHistogram
 *  io.micrometer.core.instrument.distribution.pause.PauseDetector
 *  io.micrometer.core.instrument.util.TimeUtils
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metrics.otlp;

import com.facebook.business.cloudbridge.metrics.otlp.StartTimeAwareMeter;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.cumulative.CumulativeTimer;
import io.micrometer.core.instrument.distribution.CountAtBucket;
import io.micrometer.core.instrument.distribution.DistributionStatisticConfig;
import io.micrometer.core.instrument.distribution.Histogram;
import io.micrometer.core.instrument.distribution.HistogramSnapshot;
import io.micrometer.core.instrument.distribution.TimeWindowFixedBoundaryHistogram;
import io.micrometer.core.instrument.distribution.pause.PauseDetector;
import io.micrometer.core.instrument.util.TimeUtils;
import java.io.PrintStream;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\fH\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/metrics/otlp/OtlpTimer;", "Lio/micrometer/core/instrument/cumulative/CumulativeTimer;", "Lcom/facebook/business/cloudbridge/metrics/otlp/StartTimeAwareMeter;", "id", "Lio/micrometer/core/instrument/Meter$Id;", "clock", "Lio/micrometer/core/instrument/Clock;", "distributionStatisticConfig", "Lio/micrometer/core/instrument/distribution/DistributionStatisticConfig;", "pauseDetector", "Lio/micrometer/core/instrument/distribution/pause/PauseDetector;", "baseTimeUnit", "Ljava/util/concurrent/TimeUnit;", "(Lio/micrometer/core/instrument/Meter$Id;Lio/micrometer/core/instrument/Clock;Lio/micrometer/core/instrument/distribution/DistributionStatisticConfig;Lio/micrometer/core/instrument/distribution/pause/PauseDetector;Ljava/util/concurrent/TimeUnit;)V", "monotonicCountBucketHistogram", "Lio/micrometer/core/instrument/distribution/Histogram;", "startTimeNanos", "", "getStartTimeNanos", "recordNonNegative", "", "amount", "unit", "takeSnapshot", "Lio/micrometer/core/instrument/distribution/HistogramSnapshot;", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public final class OtlpTimer
extends CumulativeTimer
implements StartTimeAwareMeter {
    private final long startTimeNanos;
    @Nullable
    private final Histogram monotonicCountBucketHistogram;

    public OtlpTimer(@NotNull Meter.Id id, @NotNull Clock clock, @NotNull DistributionStatisticConfig distributionStatisticConfig, @NotNull PauseDetector pauseDetector, @NotNull TimeUnit baseTimeUnit) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        Intrinsics.checkNotNullParameter((Object)distributionStatisticConfig, (String)"distributionStatisticConfig");
        Intrinsics.checkNotNullParameter((Object)pauseDetector, (String)"pauseDetector");
        Intrinsics.checkNotNullParameter((Object)((Object)baseTimeUnit), (String)"baseTimeUnit");
        super(id, clock, DistributionStatisticConfig.builder().percentilesHistogram(Boolean.valueOf(false)).serviceLevelObjectives(new double[0]).build().merge(distributionStatisticConfig), pauseDetector, baseTimeUnit, false);
        this.startTimeNanos = TimeUnit.MILLISECONDS.toNanos(clock.wallTime());
        this.monotonicCountBucketHistogram = distributionStatisticConfig.isPublishingHistogram() ? (Histogram)new TimeWindowFixedBoundaryHistogram(clock, DistributionStatisticConfig.builder().expiry(Duration.ofDays(1825L)).bufferLength(Integer.valueOf(1)).build().merge(distributionStatisticConfig), true, false) : null;
    }

    protected void recordNonNegative(long amount, @NotNull TimeUnit unit) {
        block0: {
            Intrinsics.checkNotNullParameter((Object)((Object)unit), (String)"unit");
            super.recordNonNegative(amount, unit);
            Histogram histogram = this.monotonicCountBucketHistogram;
            if (histogram == null) break block0;
            histogram.recordLong((long)TimeUtils.convert((double)amount, (TimeUnit)unit, (TimeUnit)TimeUnit.NANOSECONDS));
        }
    }

    @NotNull
    public HistogramSnapshot takeSnapshot() {
        HistogramSnapshot snapshot = super.takeSnapshot();
        if (this.monotonicCountBucketHistogram == null) {
            Intrinsics.checkNotNull((Object)snapshot);
            return snapshot;
        }
        CountAtBucket[] histogramCounts = this.monotonicCountBucketHistogram.takeSnapshot(0L, 0.0, 0.0).histogramCounts();
        return new HistogramSnapshot(snapshot.count(), snapshot.total(), snapshot.max(), snapshot.percentileValues(), histogramCounts, (arg_0, arg_1) -> OtlpTimer.takeSnapshot$lambda$0(snapshot, arg_0, arg_1));
    }

    @Override
    public long getStartTimeNanos() {
        return this.startTimeNanos;
    }

    private static final void takeSnapshot$lambda$0(HistogramSnapshot $snapshot, PrintStream out, Double scale) {
        PrintStream printStream = out;
        Intrinsics.checkNotNull((Object)printStream);
        Double d = scale;
        Intrinsics.checkNotNull((Object)d);
        $snapshot.outputSummary(printStream, d.doubleValue());
    }
}

