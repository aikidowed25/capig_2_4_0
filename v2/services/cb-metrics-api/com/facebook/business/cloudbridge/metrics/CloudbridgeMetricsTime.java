/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.micrometer.core.instrument.Clock
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metrics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.micrometer.core.instrument.Clock;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTime;", "", "value", "", "(J)V", "getValue", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
public final class CloudbridgeMetricsTime {
    @NotNull
    public static final Companion Companion = new Companion(null);
    private final long value;

    public CloudbridgeMetricsTime(@JsonProperty(value="VALUE") long value) {
        this.value = value;
    }

    public final long getValue() {
        return this.value;
    }

    public final long component1() {
        return this.value;
    }

    @NotNull
    public final CloudbridgeMetricsTime copy(@JsonProperty(value="VALUE") long value) {
        return new CloudbridgeMetricsTime(value);
    }

    public static /* synthetic */ CloudbridgeMetricsTime copy$default(CloudbridgeMetricsTime cloudbridgeMetricsTime, long l, int n, Object object) {
        if ((n & 1) != 0) {
            l = cloudbridgeMetricsTime.value;
        }
        return cloudbridgeMetricsTime.copy(l);
    }

    @NotNull
    public String toString() {
        return "CloudbridgeMetricsTime(value=" + this.value + ")";
    }

    public int hashCode() {
        return Long.hashCode(this.value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudbridgeMetricsTime)) {
            return false;
        }
        CloudbridgeMetricsTime cloudbridgeMetricsTime = (CloudbridgeMetricsTime)other;
        return this.value == cloudbridgeMetricsTime.value;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005J\u0012\u0010\u0006\u001a\u00020\u0007*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0004\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTime$Companion;", "", "()V", "cbMetricsTime", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTime;", "Lio/micrometer/core/instrument/Clock;", "timeSince", "Ljava/time/Duration;", "time", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final CloudbridgeMetricsTime cbMetricsTime(@NotNull Clock $this$cbMetricsTime) {
            Intrinsics.checkNotNullParameter((Object)$this$cbMetricsTime, (String)"<this>");
            return new CloudbridgeMetricsTime($this$cbMetricsTime.monotonicTime());
        }

        @NotNull
        public final Duration timeSince(@NotNull Clock $this$timeSince, @NotNull CloudbridgeMetricsTime time) {
            Intrinsics.checkNotNullParameter((Object)$this$timeSince, (String)"<this>");
            Intrinsics.checkNotNullParameter((Object)time, (String)"time");
            Duration duration = Duration.ofNanos($this$timeSince.monotonicTime() - time.getValue());
            Intrinsics.checkNotNullExpressionValue((Object)duration, (String)"ofNanos(...)");
            return duration;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

