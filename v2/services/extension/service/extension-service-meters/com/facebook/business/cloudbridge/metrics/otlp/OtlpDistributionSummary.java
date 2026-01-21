/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Meter$Id
 *  io.micrometer.core.instrument.cumulative.CumulativeDistributionSummary
 *  io.micrometer.core.instrument.distribution.CountAtBucket
 *  io.micrometer.core.instrument.distribution.DistributionStatisticConfig
 *  io.micrometer.core.instrument.distribution.Histogram
 *  io.micrometer.core.instrument.distribution.HistogramSnapshot
 *  io.micrometer.core.instrument.distribution.TimeWindowFixedBoundaryHistogram
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metrics.otlp;

import com.facebook.business.cloudbridge.metrics.otlp.StartTimeAwareMeter;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.cumulative.CumulativeDistributionSummary;
import io.micrometer.core.instrument.distribution.CountAtBucket;
import io.micrometer.core.instrument.distribution.DistributionStatisticConfig;
import io.micrometer.core.instrument.distribution.Histogram;
import io.micrometer.core.instrument.distribution.HistogramSnapshot;
import io.micrometer.core.instrument.distribution.TimeWindowFixedBoundaryHistogram;
import java.io.PrintStream;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001aB%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0017\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012H\u0002\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\nH\u0014J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/metrics/otlp/OtlpDistributionSummary;", "Lio/micrometer/core/instrument/cumulative/CumulativeDistributionSummary;", "Lcom/facebook/business/cloudbridge/metrics/otlp/StartTimeAwareMeter;", "id", "Lio/micrometer/core/instrument/Meter$Id;", "clock", "Lio/micrometer/core/instrument/Clock;", "distributionStatisticConfig", "Lio/micrometer/core/instrument/distribution/DistributionStatisticConfig;", "scale", "", "(Lio/micrometer/core/instrument/Meter$Id;Lio/micrometer/core/instrument/Clock;Lio/micrometer/core/instrument/distribution/DistributionStatisticConfig;D)V", "monotonicBucketCountHistogram", "Lio/micrometer/core/instrument/distribution/Histogram;", "startTimeNanos", "", "getStartTimeNanos", "histogramCounts", "", "Lio/micrometer/core/instrument/distribution/CountAtBucket;", "()[Lio/micrometer/core/instrument/distribution/CountAtBucket;", "recordNonNegative", "", "amount", "takeSnapshot", "Lio/micrometer/core/instrument/distribution/HistogramSnapshot;", "Companion", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public final class OtlpDistributionSummary
extends CumulativeDistributionSummary
implements StartTimeAwareMeter {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final long startTimeNanos;
    @Nullable
    private final Histogram monotonicBucketCountHistogram;
    @NotNull
    private static final CountAtBucket[] EMPTY_HISTOGRAM = new CountAtBucket[0];

    public OtlpDistributionSummary(@NotNull Meter.Id id, @NotNull Clock clock, @NotNull DistributionStatisticConfig distributionStatisticConfig, double scale) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        Intrinsics.checkNotNullParameter((Object)distributionStatisticConfig, (String)"distributionStatisticConfig");
        super(id, clock, DistributionStatisticConfig.builder().percentilesHistogram(Boolean.valueOf(false)).serviceLevelObjectives(new double[0]).build().merge(distributionStatisticConfig), scale, false);
        this.startTimeNanos = TimeUnit.MILLISECONDS.toNanos(clock.wallTime());
        this.monotonicBucketCountHistogram = distributionStatisticConfig.isPublishingHistogram() ? (Histogram)new TimeWindowFixedBoundaryHistogram(clock, DistributionStatisticConfig.builder().expiry(Duration.ofDays(1825L)).bufferLength(Integer.valueOf(1)).build().merge(distributionStatisticConfig), true, false) : null;
    }

    protected void recordNonNegative(double amount) {
        block0: {
            super.recordNonNegative(amount);
            Histogram histogram = this.monotonicBucketCountHistogram;
            if (histogram == null) break block0;
            histogram.recordDouble(amount);
        }
    }

    @NotNull
    public HistogramSnapshot takeSnapshot() {
        HistogramSnapshot snapshot = super.takeSnapshot();
        if (this.monotonicBucketCountHistogram == null) {
            Intrinsics.checkNotNull((Object)snapshot);
            return snapshot;
        }
        return new HistogramSnapshot(snapshot.count(), snapshot.total(), snapshot.max(), snapshot.percentileValues(), this.histogramCounts(), (arg_0, arg_1) -> OtlpDistributionSummary.takeSnapshot$lambda$0(snapshot, arg_0, arg_1));
    }

    private final CountAtBucket[] histogramCounts() {
        return this.monotonicBucketCountHistogram == null ? EMPTY_HISTOGRAM : this.monotonicBucketCountHistogram.takeSnapshot(0L, 0.0, 0.0).histogramCounts();
    }

    @Override
    public long getStartTimeNanos() {
        return this.startTimeNanos;
    }

    private static final void takeSnapshot$lambda$0(HistogramSnapshot $snapshot, PrintStream out, Double scale) {
        if (out != null) {
            Double d = scale;
            Intrinsics.checkNotNull((Object)d);
            $snapshot.outputSummary(out, d.doubleValue());
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0018\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/metrics/otlp/OtlpDistributionSummary$Companion;", "", "()V", "EMPTY_HISTOGRAM", "", "Lio/micrometer/core/instrument/distribution/CountAtBucket;", "[Lio/micrometer/core/instrument/distribution/CountAtBucket;", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

